package Spring.boot.Version.Security.Spring.boot.Version.Security.controller;


import Spring.boot.Version.Security.Spring.boot.Version.Security.entity.User;
import Spring.boot.Version.Security.Spring.boot.Version.Security.sevice.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@PreAuthorize("hasRole('ADMIN')")
@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
    }
//    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public User createUser(@RequestBody User user){
        return userService.createUser(user);
    }

//    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id){
        return userService.getUserById(id);
    }
    @GetMapping
    public List<User> getALlUser(){
        return userService.getAllUser();
    }
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,@RequestBody User user){
        return userService.updateUser(id,user);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id){
        userService.getUserById(id);
        return  "User Deleted.";
    }

}
