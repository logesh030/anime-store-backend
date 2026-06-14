package anime_store.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import anime_store.dto.AuthRequest;
import anime_store.entity.User;
import anime_store.repository.UserRepository;
import anime_store.security.JwtUtil;
import anime_store.security.JwtUtil;

<<<<<<< HEAD
=======
@CrossOrigin(origins="*")
>>>>>>> 64c0ffbac3db41208ea56fe60c8af90c7848863e
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
<<<<<<< HEAD
=======
    private JwtUtil jwtUtil;
    @Autowired
>>>>>>> 64c0ffbac3db41208ea56fe60c8af90c7848863e
    private UserRepository userRepository;

    private BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest request) {

        User user = new User();

        user.setUsername(request.getUsername());

        user.setPassword(
                encoder.encode(request.getPassword()));

        userRepository.save(user);

        return "User Registered Successfully";
    }
    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request)
    {
    	
    	 System.out.println("LOGIN API HIT");
    	 
    	User user= userRepository.findByUsername(request.getUsername());
    	
    	
    	if(user == null)
    		
    	{
    		return"User Not Found";
    	}
    	
    	if(encoder.matches(request.getPassword(), user.getPassword()))
    	{
<<<<<<< HEAD
    		JwtUtil jwtUtil = new JwtUtil();
    		return jwtUtil.generateToken(user.getUsername());
    	}
    	return "Invalid Password";
    }
=======
    		return jwtUtil.generateToken(user.getUsername());
    		}
    	return "Invalid Password";
    }
    
    @GetMapping("/test")
    public String test() {

        System.out.println("userRepository = " + userRepository);

        return "OK";
    }
>>>>>>> 64c0ffbac3db41208ea56fe60c8af90c7848863e
}