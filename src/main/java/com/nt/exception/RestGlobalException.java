
 
 
 package com.nt.exception;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.nt.model.ErrorResponseMessage;
import com.nt.utility.Constants;

@ControllerAdvice
public class RestGlobalException {
	
	
	@ExceptionHandler(CustmerIDNotFoundException.class)
	public ResponseEntity<Object> custmerHandleException(CustmerIDNotFoundException ex) {
		List<String> details = new ArrayList<>();
		details.add("Error : Customer Id not found");
		details.add("Detailed Message:" + ex.getLocalizedMessage());
		details.add("Timestamp:" + System.currentTimeMillis());
		ErrorResponseMessage error = new ErrorResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILURE, "NOT-FOUND",details);
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);

	}
	@ExceptionHandler(BooksIdNotFoundException.class)
	public ResponseEntity<Object> booksHandleException(BooksIdNotFoundException ex) {
		List<String> details = new ArrayList<>();
		details.add("Error : Books Id not found");
		details.add("Detailed Message:" + ex.getLocalizedMessage());
		details.add("Timestamp:" + System.currentTimeMillis());
		ErrorResponseMessage error = new ErrorResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILURE, "NOT-FOUND",details);
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
		
	}

}