package lk.gimhan.user_service.service;

import lk.gimhan.common_lib.Util.Role;
import lk.gimhan.common_lib.dto.AuthResponseDTO;
import lk.gimhan.common_lib.dto.LoginRequestDTO;
import lk.gimhan.common_lib.dto.UserDTO;
import lk.gimhan.common_lib.entity.User;
import lk.gimhan.user_service.config.JwtUtil;
import lk.gimhan.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@Service

public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    @Autowired
    private AuthenticationManager authManager;
    @Autowired
    private JwtUtil jwtTokenUtil;

    public UserService(UserRepository userRepository, PasswordEncoder encoder) {
        this.userRepository = userRepository;
        this.encoder = encoder;
    }

    public User register(User user) {
        try {
            // Ensure it's treated as a new entity (Hibernate will INSERT, not UPDATE)
            user.setId(null); // ❗ Prevents Hibernate from thinking this is an update

            user.setPassword(encoder.encode(user.getPassword()));

            System.out.println(user.toString());
            return userRepository.save(user);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    public AuthResponseDTO authenticate(LoginRequestDTO request) {
        Authentication authentication = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        User user = userRepository.findByUsername(request.getUsername()).orElseThrow();
        String token = jwtTokenUtil.generateToken(user.getUsername(), Role.valueOf(user.getRole()));
        AuthResponseDTO response = new AuthResponseDTO();
        response.setToken(token);
        response.setRole(user.getRole());
        response.setUsername(user.getUsername());
        response.setUserId(user.getId());

        return response;
    }

    public User getUser(Long userId) {
        try{
            return userRepository.findById(userId).orElseThrow();
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public List getAllUsers() {
        try {
            return userRepository.findAllByRole("USER").stream()
                    .map(user -> new UserDTO(user.getId(), user.getUsername(),"", 0L, user.getRole()))
                    .collect(Collectors.toList());

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
