package com.pm.skyhelper.repository;

import com.pm.skyhelper.model.Motor;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MotorRepository extends MongoRepository<Motor, String> {
}
