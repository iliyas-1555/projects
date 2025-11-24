package com.nt.service;

import org.springframework.web.multipart.MultipartFile;

public interface UploadExcelService {

	public void uploadExcelFileIntoDB(MultipartFile file) throws Exception;
}
