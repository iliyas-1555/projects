package com.nt.controller.test;

import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nt.controller.UserRegisterController;
import com.nt.entity.UserRegister;
import com.nt.model.UserRequestDto;
import com.nt.service.UserRegisterService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(UserRegisterController.class)
public class UserRegisterControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserRegisterService userRegisterService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testUserRegistration() throws Exception {

        // Input data
        UserRequestDto userRequest = new UserRequestDto();
        userRequest.setEmail("illu@gmail.com");
        userRequest.setFirstName("amar");
        userRequest.setLastName("deep");
        userRequest.setPassword("pass@123");

        // Mock service response
        UserRegister mockResponse = new UserRegister();
        mockResponse.setId(1L);
        mockResponse.setEmail("shaik@gmail.com");

        // Mock behavior
        when(userRegisterService.insertUserRegister(any(UserRequestDto.class))).thenReturn(mockResponse);

        // Perform POST request and validate response
        mockMvc.perform(post("/userregisters")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userRequest)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
               
    }
    
    @Test
    public void getAllUserTest() throws JsonProcessingException,Exception{
    	
    	UserRegister list1 = new UserRegister();
    	list1.setFirstName("mansoor");
    	list1.setLastName("molla");
    	list1.setEmail("man@gamil.com");
    	
    	UserRegister list2 = new UserRegister();
    	list2.setLastName("shaik");
    	list2.setEmail("abc@gmail.com");
    	
    	List<UserRegister> asList = Arrays.asList(list1,list2);
    	
    	when(userRegisterService.getAll()).thenReturn(asList);
    	
    	mockMvc.perform(get("/getallusers")
    			
    			.accept(MediaType.APPLICATION_JSON))
    			.andExpect(status().isOk())
    			.andExpect(content().contentType(MediaType.APPLICATION_JSON))
    			.andExpect(content().json(new ObjectMapper().writeValueAsString(asList)));
    			
    	
    }
    
    @Test
    public void testUserLogin() throws Exception {
    	
    	UserRequestDto userRequest = new UserRequestDto();
    	
    	userRequest.setFirstName("ab");
    	userRequest.setLastName("kk");
    	userRequest.setEmail("lik@gmail.com");
    	userRequest.setPassword("ss@34");
    	
    	UserRegister mockResponse = new UserRegister();
    	
    	mockResponse.setId(9L);
    	mockResponse.setEmail("sdf@gmail.com");
    	
    	when(userRegisterService.checkUserDetails(userRequest)).thenReturn(mockResponse);
    	
    	mockMvc.perform(post("/userLogin")
    			.contentType(MediaType.APPLICATION_JSON)
    			.accept(MediaType.APPLICATION_JSON)
    			.content(new ObjectMapper().writeValueAsString(userRequest)))
    	        .andExpect(status().isOk())
    	        .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }
}

