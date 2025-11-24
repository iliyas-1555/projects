package com.nt.service.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Base64;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.nt.entity.UserRegister;
import com.nt.model.UserRequestDto;
import com.nt.repository.UserRegisterRepo;
import com.nt.service.UserRegisterService;

@SpringBootTest
public class UserRegisterServiceTest {

	@MockBean
	private UserRegisterRepo userRegisterRepo;
	
	@Autowired
	private UserRegisterService userRegisterService;
	
	@Test
	public void insertUserRegisterTest() {
		
		// Step 1: Create Input Data (like from Postman or frontend)
		
		UserRequestDto input = new UserRequestDto();
		input.setFirstName("ll");
		input.setLastName("kk");
		input.setEmail("kkll@gamil.com");
		input.setPassword("pasqy@134");
		
		// Step 2: Create Fake DB Output (as if user saved in DB)
		
		UserRegister saveUser = new UserRegister();
		
		saveUser.setId(3L);
		saveUser.setLastName("jj");
		saveUser.setEmail("ss");
		
		saveUser.setPassword(Base64.getEncoder().encodeToString("qol@16".getBytes()));
		
		
		when(userRegisterRepo.save(any(UserRegister.class))).thenReturn(saveUser);
		
		UserRegister result = userRegisterService.insertUserRegister(input);
		
		assertNotNull(result);
		assertEquals("ll", result.getFirstName());
		assertEquals("kkll@gamil.com", result.getEmail());
		
		verify(userRegisterRepo,times(1)).save(any(UserRegister.class));
		
	}

	
}
