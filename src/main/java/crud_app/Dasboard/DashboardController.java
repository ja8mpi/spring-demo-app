package crud_app.Dasboard;

import crud_app.User.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final UserRepository userRepository;

    public DashboardController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

//    @GetMapping("/")
//    public String index(HttpSession session) {
//        // If no user is in session, force them to select one
//        if (session.getAttribute("currentUserId") == null) {
//            return "redirect:/auth/select-screen";
//        }
//        return "redirect:/dashboard";
//    }

    @GetMapping("/dashboard")
    public String showDashboard(HttpSession session) {
        if (session.getAttribute("currentUserId") == null) {
            return "redirect:/"; // Security: No session? No dashboard.
        }
        return "dashboard"; // Full page load
    }
}