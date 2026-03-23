package crud_app.User;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
public class UserController{
    private final UserService userService;
    private final UserRepository userRepository;

    public UserController(UserService userService, UserRepository userRepository){
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @GetMapping("/")
    public String index(HttpSession session, Model model){
        // 1. Check if we already have a user in this session
        Long userId = (Long) session.getAttribute("currentUserId");

        model.addAttribute("users", userRepository.findAll());

        return "index";
    }


    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id){
        return userService.getUserById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping("/create")
    public ResponseEntity<User> createUser(@RequestBody User user){
        User savedUser = userService.addNewUser(user);
    
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedUser);
    }
    
    @GetMapping("/random")
    public String random(Model model ){
        System.out.println("Random endpoint hit");
        List<User> users = userRepository.findAll();
        model.addAttribute("users", userRepository.findAll());
        return "fragments/user-card :: user-list";
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> random(@PathVariable Long id){
        // Check if user exists before attempting delete
        System.out.println("DELETE ENDPOINT HIT");
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            System.out.println("Deleted user ID: " + id);
            return ResponseEntity.ok().build(); // Returns 200 OK with no content
        }
        return ResponseEntity.notFound().build();
    }
}