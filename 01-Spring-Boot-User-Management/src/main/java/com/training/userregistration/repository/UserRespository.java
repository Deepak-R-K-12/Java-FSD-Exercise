
package com.training.userregistration.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.training.userregistration.model.User;

public interface UserRespository extends MongoRepository<User, String> {

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, String id);
}
