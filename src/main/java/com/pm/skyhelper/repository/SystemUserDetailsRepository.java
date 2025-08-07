package com.pm.skyhelper.repository;

import com.pm.skyhelper.model.SystemUserDetails;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SystemUserDetailsRepository extends MongoRepository<SystemUserDetails, String> {
}
