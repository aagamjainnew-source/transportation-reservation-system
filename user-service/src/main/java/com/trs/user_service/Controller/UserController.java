
package com.trs.user_service.Controller;
import com.trs.user_service.DTO.CreateUserRequest;
import com.trs.user_service.DTO.UserResponse;
import com.trs.user_service.Model.User;
import com.trs.user_service.Repository.UserRepository;
import com.trs.user_service.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @PostMapping("/users")
    public ResponseEntity<UserResponse> createUser
            (@Valid @RequestBody CreateUserRequest createUserRequest){
       UserResponse userResponse= userService.createUser(createUserRequest);
       return ResponseEntity.ok(userResponse);

        }

    @GetMapping("/users/{userId}")
    public ResponseEntity<UserResponse> getuser (@PathVariable Long userId){
       UserResponse userResponse = userService.getUserById(userId);
        return ResponseEntity.ok(userResponse);
    }

    @GetMapping("/allusers")
    public ResponseEntity<List<UserResponse>> getAllUsers (){
       List<UserResponse> userResponses= userService.getAllUser();
        return ResponseEntity.ok(userResponses);
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long id,
            @RequestBody CreateUserRequest request) {

        UserResponse userResponse = userService.updateUser(id, request);

        return ResponseEntity.ok(userResponse);
    }
}


