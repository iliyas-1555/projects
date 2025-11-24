package com.nt.serviceImpl;

import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.Collections;   


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nt.entity.FilesEntity;
import com.nt.entity.UserRegister;
import com.nt.entity.mongodb.UserRegisterMongo;
import com.nt.model.UserRequest;
import com.nt.model.UserRequestDto;
import com.nt.repository.FileRepo;
import com.nt.repository.UserRegisterRepo;
import com.nt.repository.mongo.UserRegisterMongoRepo;
import com.nt.service.UserRegisterService;

//import io.jsonwebtoken.lang.Collections;

@Service
public class UserRegisterServiceimpl implements UserRegisterService,UserDetailsService {
	
	

	@Autowired
	private UserRegisterRepo userRegisterRepo;
   
	@Autowired
	private FileRepo filesrepo;
	
	@Autowired
	private UserRegisterMongoRepo userRegisterMongRepo;
	
	@Override
	public UserRegister insertUserRegister(UserRequestDto userRequestDto) {
		UserRegister user = new UserRegister();
		
	
		
		try {
			user.setFirstName(userRequestDto.getFirstName());
			user.setLastName(userRequestDto.getLastName());
			user.setEmail(userRequestDto.getEmail());
			user.setPassword(Base64.getEncoder().encodeToString(userRequestDto.getPassword().getBytes()));
			user.setContactId(userRequestDto.getContactId());
			userRegisterRepo.save(user);
			
			UserRegisterMongo userMongo = new UserRegisterMongo();
			
			userMongo.setFirstName(userRequestDto.getFirstName());
			userMongo.setLastName(userRequestDto.getLastName());
			userMongo.setEmail(userRequestDto.getEmail());
			userMongo.setPassword(Base64.getEncoder().encodeToString(userRequestDto.getPassword().getBytes()));
			userMongo.setContactId(userRequestDto.getContactId());
			
			userRegisterMongRepo.save(userMongo);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return user;
	}
	@Override
	public UserRegister checkUserDetails(UserRequestDto userRequestDto) {
		UserRegister findbyEmail = userRegisterRepo.findByEmail(userRequestDto.getEmail());
		
		if(findbyEmail!=null) {
			String decode = new String(Base64.getDecoder().decode(findbyEmail.getPassword()));
			if(decode.equals(userRequestDto.getPassword())) {
				return findbyEmail;
			}
		}
		return findbyEmail;
	}
//	return Optional.ofNullable(userRegisterRepo.findByEmail(userRequestDto.getEmail()))
//    .filter(user -> new String(Base64.getDecoder().decode(user.getPassword()))
//    .equals(userRequestDto.getPassword()))
//    .orElse(null);
	
	
	@Override
	public UserRequest getUserRegisterDetails(Long id) {
		 Optional<UserRegister> byId = userRegisterRepo.findById(id);
		UserRegister userRegister = byId.get();
		return new UserRequest(userRegister.getFirstName(), userRegister.getLastName());
	}
	
	@Override
	public UserRegister uploaMultiUserRegister(UserRequestDto userDto, MultipartFile[] files) {
		UserRegister userRegister = new UserRegister();
		try {
			userRegister.setFirstName(userDto.getFirstName());
			userRegister.setLastName(userDto.getLastName());
			userRegister.setEmail(userDto.getEmail());
			userRegister.setPassword(Base64.getEncoder().encodeToString(userDto.getPassword().getBytes()));
			userRegister.setContactId(userDto.getContactId());
			 userRegister = userRegisterRepo.save(userRegister);
			
			if(files !=null && files.length > 0) {
				for (MultipartFile multipartFile : files) {
					FilesEntity fss = new FilesEntity();
					fss.setFileName(multipartFile.getOriginalFilename());
					fss.setFiltype(multipartFile.getContentType());
					fss.setData(multipartFile.getBytes());
					filesrepo.save(fss);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return userRegister;
	}
	@Override
	@Cacheable("users")
	public List<UserRegister> getAll() {
		List<UserRegister> list = userRegisterRepo.findAll();
		System.err.println("the users values genereted by DataBase Table............");
		return list;
	}
	
	@Override
	public UserRegister userLoginCreate(UserRequestDto userRequestDto) {

	    // Step 1: Email check
	    UserRegister byEmail = userRegisterRepo.findByEmail(userRequestDto.getEmail());

	    // Step 2: If user exists, then verify password
	    if (byEmail != null) {

	        BCryptPasswordEncoder pwdEncoder = new BCryptPasswordEncoder();

	        //  Correctly check raw password vs encoded password from DB
	        boolean isPasswordMatch = pwdEncoder.matches(
	                userRequestDto.getPassword(),
	                byEmail.getPassword()
	        );

	        if (isPasswordMatch) {
	            //  Password correct → return user
	            return byEmail;
	        } else {
	            //  Password incorrect
	            return null;
	        }
	    }

	    //  User not found
	    return null;
	}


	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

		UserRegister user = userRegisterRepo.findByEmail(email);

		if (user == null) {
			throw new UsernameNotFoundException("user not found");
		}

		return new User(user.getEmail(), user.getPassword(), Collections.emptyList());
	}
	





}
