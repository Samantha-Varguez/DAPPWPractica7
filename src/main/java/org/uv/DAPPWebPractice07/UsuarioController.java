package org.uv.DAPPWebPractice07;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @GetMapping("/me")
    public Usuario getCurrentUser(@AuthenticationPrincipal UserDetails user) {
        Usuario u = new Usuario();
        u.setUsername(user.getUsername());
        u.setRole(user.getAuthorities().iterator().next().getAuthority().replace("ROLE_", ""));
        return u;
    }
}
