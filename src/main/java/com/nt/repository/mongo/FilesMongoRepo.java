package com.nt.repository.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.nt.entity.mongodb.FilesMongo;

public interface FilesMongoRepo extends MongoRepository<FilesMongo, String>{

}
