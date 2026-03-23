package crud_app.User;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalControllerAdvice {

    private final UserRepository userRepository;

    public GlobalControllerAdvice(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @ModelAttribute("currentUser")
    public User addCurrentUserToModel(HttpSession session) {
        Long userId = (Long) session.getAttribute("currentUserId");
        if (userId == null) return null;

        // This makes 'currentUser' available in dashboard.html automatically
        return userRepository.findById(userId).orElse(null);
    }
}