package com.nt.controller;

import java.net.HttpURLConnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.nt.model.ResponseMessage;
import com.nt.service.UploadExcelService;
import com.nt.utility.Constants;
import com.nt.utility.Helper;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class ExcelFileUploadController {

	@Autowired
	UploadExcelService uploadExcelFileService;
	
	@PostMapping("/uploadExcel")
	public ResponseEntity<ResponseMessage> uploadExcelFileData (@RequestParam MultipartFile file) throws Exception {
		
		if(Helper.checkExcel(file)) {
			uploadExcelFileService.uploadExcelFileIntoDB(file);
			
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "Upload ExecelFileData Successfull"));
		}else {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILURE, "Upload ExecelFileData Failed"));
		}
		
		
	}
	
}
