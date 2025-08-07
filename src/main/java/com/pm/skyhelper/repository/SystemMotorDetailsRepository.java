package com.pm.skyhelper.repository;

import com.pm.skyhelper.model.SystemMotorDetails;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SystemMotorDetailsRepository extends MongoRepository<SystemMotorDetails, String> {
}
