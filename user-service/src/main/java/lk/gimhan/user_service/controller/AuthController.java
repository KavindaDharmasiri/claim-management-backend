package lk.gimhan.user_service.controller;

import lk.gimhan.common_lib.dto.AuthResponseDTO;
import lk.gimhan.common_lib.dto.LoginRequestDTO;
import lk.gimhan.common_lib.dto.UserDTO;
import lk.gimhan.common_lib.entity.User;
import lk.gimhan.user_service.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        return ResponseEntity.ok(userService.register(user));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginRequestDTO request) {
        AuthResponseDTO response = userService.authenticate(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<User> getUser(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getUser(userId));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

}
