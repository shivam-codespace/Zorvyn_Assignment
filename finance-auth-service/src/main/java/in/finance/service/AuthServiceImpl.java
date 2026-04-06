package in.finance.service;
 

import in.finance.entities.User;
import in.finance.repository.UserRepository;
import in.finance.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private JwtUtil jwtUtil;
    
    public String register(User user) {
        repository.save(user);
        return "User Registered";
    }

    public String login(String username, String password) {

        User user = repository.findByUsername(username)
                .orElseThrow();

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtUtil.generateToken(username);
    }
}