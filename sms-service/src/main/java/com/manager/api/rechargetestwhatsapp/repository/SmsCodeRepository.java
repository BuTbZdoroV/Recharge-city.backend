package com.manager.api.rechargetestwhatsapp.repository;

import com.manager.api.rechargetestwhatsapp.model.entity.SmsCodeInfo;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SmsCodeRepository extends MongoRepository<SmsCodeInfo, Long> {
    SmsCodeInfo findBy(String phoneNumber);
}
