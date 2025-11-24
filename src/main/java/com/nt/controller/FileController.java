package com.nt.controller;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.nt.entity.FilesEntity;
import com.nt.repository.FileRepo;
import com.nt.service.FilesMngService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "FileController",description = "Storing files into database")
public class FileController {

	@Autowired
	private FilesMngService fileService;
	
	@Operation(summary = "Add new file", description = "insert a new file into the database") 
		@ApiResponses({
			@ApiResponse(responseCode = "201",description = "file created successfully"),
			@ApiResponse(responseCode = "400",description = "Invalid File Data"),
			@ApiResponse(responseCode = "500",description = "Internal server error")
		})
	
	@PostMapping("/uploadFile")
	public ResponseEntity<String> uploadFile(@RequestParam MultipartFile file) throws IOException{
		
		String response = fileService.storeFile(file);
		return ResponseEntity.ok(response);
		
	}
	
	@PostMapping("/uploadmultifiles")
	public ResponseEntity<List<Object>> uploadMultiFiles(@RequestParam MultipartFile[] files){
		List<Object> list = Arrays.stream(files).map(s ->{
			try {
			return uploadFile(s);
			}catch (Exception e) {
				return "files upload failed"+ s.getOriginalFilename()+e.getLocalizedMessage();
			}
		}).collect(Collectors.toList());
		return ResponseEntity.ok(list);
	}
}
