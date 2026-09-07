package uptime_monitor.apl.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import uptime_monitor.apl.Entity.UserCred;
import uptime_monitor.apl.repository.UserCredRepo;

import java.util.Optional;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class AuthController {
    @Autowired
    private UserCredRepo userCredRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;




@PostMapping("/signup")
    public String signUp(@RequestParam String name,@RequestParam String password , @RequestParam String email){

if(userCredRepo.findByEmail(email).isPresent()){
    return "Email is already registered";
}

String hashCodePassword = passwordEncoder.encode(password);
UserCred userCred = new UserCred(name,email,hashCodePassword);
userCredRepo.save(userCred);

return "SignUp successfully";
}

@PostMapping("/login")
    public String login(@RequestParam String email,@RequestParam String password){


    Optional<UserCred> userOptional = userCredRepo.findByEmail(email);
     if(userOptional.isPresent()){
         UserCred user = userOptional.get();
         if(passwordEncoder.matches(password, user.getPassword()))
         {
             return "Login Successfully";

         }else
         {
             return "Invalid Password!";
         }

     }
    return "User not Found!";

}





}
