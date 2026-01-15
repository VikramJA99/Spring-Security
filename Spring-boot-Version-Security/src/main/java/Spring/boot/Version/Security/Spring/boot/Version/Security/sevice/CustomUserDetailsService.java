package Spring.boot.Version.Security.Spring.boot.Version.Security.sevice;

import Spring.boot.Version.Security.Spring.boot.Version.Security.entity.User;
import Spring.boot.Version.Security.Spring.boot.Version.Security.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new RuntimeException("User not Fount." + username));
//
//        return org.springframework.security.core.userdetails
//                .User(user.getUserName(),
//                        user.getPassword(),
//                        Collections.singletonList(new SimpleGrantedAuthority("User")));
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUserName())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();
    }

}
