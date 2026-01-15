package Spring.boot.Version.Security.Spring.boot.Version.Security.sevice;


import Spring.boot.Version.Security.Spring.boot.Version.Security.entity.User;
import Spring.boot.Version.Security.Spring.boot.Version.Security.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService (UserRepository userRepository, BCryptPasswordEncoder passwordEncoder){
        this.userRepository=userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User createUser(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public List<User> getAllUser(){
        return userRepository.findAll();
    }

    public User getUserById(Long id){
        return userRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("User not Found."));
    }

    public User updateUser(Long id,User user){
        User exitingUser = userRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("User not Found."));
        exitingUser.setUserName(user.getUserName());
        exitingUser.setEmail(user.getEmail());
        exitingUser.setPhone(user.getPhone());
        exitingUser.setPassword(passwordEncoder.encode(user.getPassword()));
        exitingUser.setRole(user.getRole());
        return userRepository.save(exitingUser);

    }

    public void deleteUser(Long id){
        if (!userRepository.existsById(id)){
            throw new RuntimeException("User not Found with id" + id);
        }
        userRepository.deleteById(id);
    }
}
