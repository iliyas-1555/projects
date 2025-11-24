package com.nt.serviceImpl;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nt.entity.FilesEntity;
import com.nt.entity.mongodb.FilesMongo;
import com.nt.repository.FileRepo;
import com.nt.repository.mongo.FilesMongoRepo;
import com.nt.service.FilesMngService;
@Service
public class FileMngServiceImpl implements FilesMngService {

	@Autowired
	FileRepo fileRepo;
	
	@Autowired
	FilesMongoRepo repo;
	
	@Override
	public String storeFile(MultipartFile file) throws IOException {
		
		FilesEntity entity = new FilesEntity();
		
		entity.setFileName(file.getOriginalFilename());
		entity.setFiltype(file.getContentType());
		entity.setData(file.getBytes());
		fileRepo.save(entity);
		
		FilesMongo mongo = new FilesMongo();
		
		mongo.setFileName(file.getOriginalFilename());
		mongo.setFiltype(file.getContentType());
		mongo.setData(file.getBytes());
		repo.save(mongo);
		
		return " file inserted successfully.....! "+ file.getOriginalFilename();
	}

}
