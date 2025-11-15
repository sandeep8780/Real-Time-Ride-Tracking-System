package com.ride.auth;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @PostMapping("/register")
    public String register(@RequestBody UserDto dto) {
        // placeholder - create user logic here
        return "registered:" + UUID.randomUUID();
    }
    @PostMapping("/login")
    public String login(@RequestBody LoginDto dto) {
        // placeholder - return JWT token in real app
        return "token-placeholder";
    }
}
class UserDto { public String name; public String phone; public String password; }
class LoginDto { public String phone; public String password; }
