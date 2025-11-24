package com.nt.controller;


import java.net.HttpURLConnection;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nt.entity.UserRegister;
import com.nt.model.ResponseMessage;
import com.nt.model.UserRequest;
import com.nt.model.UserRequestDto;
import com.nt.service.UserRegisterService;
import com.nt.utility.Constants;
import com.nt.utility.JwtUtilService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name ="UserRegisterController",description ="UserRegister Register and Login")
@RestController
@RequestMapping("/api")
public class UserRegisterController {
	
	private static final Logger logger = LoggerFactory.getLogger(UserRegisterController.class);
	
	@Autowired
	private UserRegisterService userRegisterService;
	@Autowired
	private JwtUtilService jwtutilService;
	
	@Operation(summary = "Create User Register",description = " e commerce online books store register the users")
	 @ApiResponses({
	  @ApiResponse(responseCode = "201",description = "User rsgister successfully"),
	  @ApiResponse(responseCode = "400",description ="user register failure"),
	  @ApiResponse(responseCode = "500",description = "Internal server error")
	 })
	
	@PostMapping("/userregisters")
	public ResponseEntity<ResponseMessage> createUserRegister(@RequestBody UserRequestDto  userRequestDto) {
		
		logger.info("Registration Controller layer calling or started");
		
		try {
			if(userRequestDto.getEmail()==null || userRequestDto.getEmail().isEmpty() || userRequestDto.getPassword()==null || userRequestDto.getPassword().isEmpty()) {
				logger.debug("Recived userRegData: {} ",userRequestDto);
				logger.warn("missing email and password registraition request");
				logger.error("User Registration email or password missing : Bad reg data");
				
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "email and password cannot empty" ));
			}
			
			UserRegister userRegister = userRegisterService.insertUserRegister(userRequestDto); 
			if(userRegister!=null) {
				
				logger.info("Message return eco-system = \"BOOKSTORE_ONLINE_REGISTRATION_CREATION_SUCCESS\".");
				
			//	return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "online bookstore save successfully", userRegister));
				return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "online bookstore save successfully" ,userRegister));
			}else {
				logger.info("Message return eco-system = \"BOOKSTORE_ONLINE_REGISTRATION_CREATION_FAILED\".");
				logger.warn("User Registration service return null : registration failed");
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST,Constants.FAILED,"User Register Failed",userRegister));
			}
			  
		} catch (Exception e) {
			logger.error("New user cration process failed in Bookstore-DB . Exception:" +e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
	
	}
	
	@Operation(summary = " User Register Login", description = "e commerece online books store  register the users")
	@ApiResponses({
		@ApiResponse(responseCode = "200",description = "User Login successfully" ),
		@ApiResponse(responseCode = "400", description = "user Login failed"),
		@ApiResponse(responseCode = "500", description = "Internal server error")
	})
	@PostMapping("/userLogin")
	public ResponseEntity<ResponseMessage> checkLogin(@RequestBody UserRequestDto userRequestDto){
		try {
		 if(userRequestDto.getEmail()==null || userRequestDto.getEmail().isEmpty() || userRequestDto.getPassword()==null || userRequestDto.getPassword().isEmpty()) {
			 return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "email and password cannot be empty"));
		 }	
//		   UserRegister checkUserDetails = userRegisterService.checkUserDetails(userRequestDto);
		   UserRegister checkUserDetails = userRegisterService.userLoginCreate(userRequestDto);
		   if(checkUserDetails !=null) {
			   
			   String token = jwtutilService.generateToken(userRequestDto.getEmail());
			  
			   return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "Login sucessfully",token));
		   }else {
			   return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "Invalid credentials....!"));
		   }
		 
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,"Interna server error" ));
		}
	}
	@Operation(summary = "Getting User Details ById",description = " e commerce online books store register the users")
	 @ApiResponses({
	  @ApiResponse(responseCode = "201",description = "Getting user details successfull"),
	  @ApiResponse(responseCode = "400",description = "getting id details failure"),
	  @ApiResponse(responseCode = "500",description = "Internal server error")
	 })
	@GetMapping("/userDetails/{id}")
	 public UserRequest	 getMethodName(@PathVariable Long id) {
		 UserRequest registerDetails = userRegisterService.getUserRegisterDetails(id);
		 return registerDetails;
	 	
	 }
	
	@Operation(summary = "UserDetails with multipule files uploads",description = " e commerce online books store register the users")
	 @ApiResponses({
	  @ApiResponse(responseCode = "201",description = "UserDetails and filese upload succesfull"),
	  @ApiResponse(responseCode = "400",description ="UserDetails and filese upload failure"),
	  @ApiResponse(responseCode = "500",description = "Internal server error")
	 })
	
	@PostMapping("/userregisteruploadmultifiles")
	public ResponseEntity<ResponseMessage> UserRegisterandUploadfiles(@RequestParam String jsondata, @RequestParam MultipartFile[] files){
		
		try {
			UserRequestDto userDto = new ObjectMapper().readValue(jsondata, UserRequestDto.class);
			UserRegister userRegister = userRegisterService.uploaMultiUserRegister(userDto,files);
			if(userRegister !=null) {
			 	return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "User and files are uploaded suceessfully",userRegister));
			 	
			}else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "user and files uploaded failed"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal servor error"));
		}
	}
	
	@Operation(summary = "Getting all user Details",description = " e commerce online books store register the users")
	 @ApiResponses({
	  @ApiResponse(responseCode = "201",description = "Getting allusers successfully"),
	  @ApiResponse(responseCode = "400",description ="Getting allusers failure"),
	  @ApiResponse(responseCode = "500",description = "Internal server error")
	 })
	@GetMapping("/getallusers")
	public List<UserRegister> getAllUserDetails(){
		List<UserRegister> allusers = userRegisterService.getAll();
		return allusers;
	}

}

