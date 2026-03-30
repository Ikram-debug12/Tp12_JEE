package ma.ens.security.web;

import ma.ens.security.jwt.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final UserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager authManager,
                          UserDetailsService userDetailsService,
                          JwtUtil jwtUtil) {
        this.authManager = authManager;
        this.userDetailsService = userDetailsService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        // Authentification de l'utilisateur
        authManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));

        // Chargement des détails de l'utilisateur
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);

        // Génération du token JWT
        String jwtToken = jwtUtil.generateToken(userDetails.getUsername());

        // Retour sous forme de Map
        Map<String, Object> response = new HashMap<>();
        response.put("token", jwtToken);
        response.put("username", username);
        response.put("type", "Bearer");

        return response;
    }
}