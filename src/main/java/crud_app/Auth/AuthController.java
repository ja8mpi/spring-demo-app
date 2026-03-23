package crud_app.Auth;

import crud_app.User.User;
import crud_app.User.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller // Use @Controller to return Thymeleaf templates
public class AuthController {

    private UserRepository userRepository;
    public AuthController( UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @PostMapping("/auth/select/{id}")
    public String selectUser(@PathVariable Long id, HttpSession session) {
        session.setAttribute("currentUserId", id);
        return "redirect:/dashboard";
    }

    @GetMapping("/auth/switch")
    public String switchUser(HttpSession session) {
        session.invalidate(); // Kill the session entirely
        return "redirect:/"; // Go back to selection
    }
}