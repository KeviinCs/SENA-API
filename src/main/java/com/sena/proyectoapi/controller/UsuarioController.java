package com.sena.proyectoapi.controller;

import com.sena.proyectoapi.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador que expone los servicios web para registro y login de usuarios
 */
@RestController
@RequestMapping("/api")
public class UsuarioController {

    private final UsuarioService usuarioService;

    // Constructor
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * Servicio web para registrar un usuario
     */
    @PostMapping("/registro")
    public String registrarUsuario(
            @RequestParam String username,
            @RequestParam String password) {

        return usuarioService.registrarUsuario(username, password);
    }

    /**
     * Servicio web para login de usuario
     */
    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password) {

        return usuarioService.login(username, password);
    }
}

