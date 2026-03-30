package ma.ens.security.web;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/user/profile")
    public Map<String, Object> getUserProfile(Authentication auth) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Bienvenue dans votre espace USER");
        response.put("username", auth.getName());
        response.put("roles", auth.getAuthorities());
        return response;
    }

    @GetMapping("/admin/dashboard")
    public Map<String, Object> getAdminDashboard(Authentication auth) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Bienvenue dans votre espace ADMIN");
        response.put("username", auth.getName());
        response.put("roles", auth.getAuthorities());
        return response;
    }
}