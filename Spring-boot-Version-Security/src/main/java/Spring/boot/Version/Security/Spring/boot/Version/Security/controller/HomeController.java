package Spring.boot.Version.Security.Spring.boot.Version.Security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/home")
    public String Home(){
        return "Welcome Home";
    }
//    @GetMapping("/dashboard")
//    public String Dashboard(){
//        return "Login Successful";
//    }
}
