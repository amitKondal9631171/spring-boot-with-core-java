package com.learning.controller.relations;


import com.learning.entity.oneToone.Profile;
import com.learning.entity.oneToone.User;
import com.learning.service.impl.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/relations")
public class OneToOneUserController {


    private final UserService userService;


    public OneToOneUserController(UserService userService) {
        this.userService = userService;
    }

    // CREATE User with Profile (OneToOne)
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User savedUser = userService.createUser(
                user.getName(),
                user.getProfile()
        );
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    // GET User with Profile
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return userService.getUser(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE Profile of User
    @PutMapping("/{id}/profile")
    public ResponseEntity<User> updateProfile(
            @PathVariable Long id,
            @RequestBody Profile profile) {

        User updatedUser = userService.updateProfile(id, profile);
        return ResponseEntity.ok(updatedUser);
    }

    // DELETE User (Profile deleted via cascade)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

}
