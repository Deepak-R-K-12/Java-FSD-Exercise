package com.training.userregistration.service;

//import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.training.userregistration.dto.RegisterRequest;
import com.training.userregistration.dto.UpdateUserRequest;
import com.training.userregistration.dto.UserResponse;
import com.training.userregistration.exception.DuplicateEmailException;
import com.training.userregistration.exception.ResourceNotFoundException;
import com.training.userregistration.model.User;
import com.training.userregistration.repository.UserRespository;

@Service
public class UserService {

    // Temporary in-memory storage. Data is lost when the application stops.
    //private final List<User> users = new ArrayList<>();

    private final PasswordEncoder passwordEncoder;
    

    private final  UserRespository userRespository;

    public UserService(PasswordEncoder passwordEncoder,UserRespository userRespository) {
        this.passwordEncoder = passwordEncoder;
        this.userRespository= userRespository;
    }

    public UserResponse register(RegisterRequest request) {
        String email = normalizeEmail(request.getEmail());

        //boolean emailExists = users.stream()
           //     .anyMatch(user -> user.getEmail().equalsIgnoreCase(email));

        boolean emailExists=userRespository.existsByEmailIgnoreCase(email);
        if (emailExists) {
            throw new DuplicateEmailException("An account with this email already exists");
        }

        User user = new User(
                request.getFirstName().trim(),
                request.getLastName().trim(),
                email,
                passwordEncoder.encode(request.getPassword()),
                request.getMobileNumber()
        );

        //users.add(user);

        return toResponse(userRespository.save(user));
    }

    public List<UserResponse> getAllUsers() {
       // return users.stream()
          //      .map(this::toResponse)
         //       .toList();

        return userRespository.findAll().stream()
                                .map(this::toResponse)
                                .toList();

    }

    public UserResponse getUserById(String id) {
        return toResponse(findUser(id));
    
    }

    public UserResponse updateUser(String id, UpdateUserRequest request) {
        User user = findUser(id);
        String email = normalizeEmail(request.getEmail());

     //   boolean emailUsedByAnotherUser = users.stream()
              //  .anyMatch(existing -> existing.getEmail().equalsIgnoreCase(email)
                //        && !existing.getId().equals(id));

         //boolean emailUsedByAnotherUser =userRespository.existsByEmailIgnoreCase(email);       
        boolean emailUsedByAnotherUser =
        userRespository.existsByEmailIgnoreCaseAndIdNot(email, id);

        if (emailUsedByAnotherUser) {
            throw new DuplicateEmailException("That email is already used by another user");
        }

        user.setFirstName(request.getFirstName().trim());
        user.setLastName(request.getLastName().trim());
        user.setEmail(email);
        user.setMobileNumber(request.getMobileNumber());

        return toResponse(userRespository.save(user));
    }

    public void deleteUser(String id) {
        User user = findUser(id);
        //users.remove(user);
        userRespository.delete(user);
    }

    private User findUser(String id) {
       // return users.stream()
              //  .filter(user -> user.getId().equals(id))
             //   .findFirst()
            // .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

            return userRespository.findById(id).orElseThrow(()->new ResourceNotFoundException("user not found"));
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

    private UserResponse toResponse(User user) {
        // Password is intentionally excluded from all API responses.
        return new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getMobileNumber()
        );
    }
}
