package com.nt.repository.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.nt.entity.mongodb.UserRegisterMongo;

@Repository
public interface UserRegisterMongoRepo extends MongoRepository<UserRegisterMongo, String> {

}
