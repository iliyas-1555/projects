package com.nt.serviceImpl;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nt.entity.EmployeeExcel;
import com.nt.repository.EmployeeExcelRepo;
import com.nt.service.UploadExcelService;
import com.nt.utility.Helper;

@Service
public class UploadExcelFileServiceImpl implements UploadExcelService {

	@Autowired
	EmployeeExcelRepo empRepo;
	
	@Override
	public void uploadExcelFileIntoDB(MultipartFile file) throws IOException {
		
		List<EmployeeExcel> excelStoreIntoDB= Helper.execelStoreIntoDB(file.getInputStream());
		
		empRepo.saveAll(excelStoreIntoDB);
		
	}

}
