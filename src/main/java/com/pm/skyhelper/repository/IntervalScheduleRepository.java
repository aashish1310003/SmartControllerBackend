package com.pm.skyhelper.repository;

import com.pm.skyhelper.model.IntervalSchedule;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface IntervalScheduleRepository extends MongoRepository<IntervalSchedule, String> {
}
