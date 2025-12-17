package LapTrinhWeb.Thymeleaf.service;

import LapTrinhWeb.Thymeleaf.model.User;
import LapTrinhWeb.Thymeleaf.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAll() { return userRepository.findAll(); }
    public User findById(Long id) { return userRepository.findById(id).orElse(null); }
    public Optional<User> findByEmail(String email) { return userRepository.findByEmail(email); }
    public User save(User u) { return userRepository.save(u); }
    public void delete(Long id) { userRepository.deleteById(id); }

    public User registerUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }
}

