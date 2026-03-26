package br.com.fiap.myday.controller;

import br.com.fiap.myday.security.JwtUtil;
import br.com.fiap.myday.entity.User;
import br.com.fiap.myday.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepo repo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwt;

    @PostMapping("/register")
    public void register(@RequestBody User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        repo.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        User db = repo.findByEmail(user.getEmail()).orElseThrow();

        if (!encoder.matches(user.getPassword(), db.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwt.generateToken(user.getEmail());
    }
}
