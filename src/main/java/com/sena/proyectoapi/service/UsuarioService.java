package com.sena.proyectoapi.service;

import com.sena.proyectoapi.model.Usuario;
import com.sena.proyectoapi.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Servicio que contiene el registro y login de usuarios
 */
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    // Constructor
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    /**
     * Registra un nuevo usuario
     */
    public String registrarUsuario(String username, String password) {

        // Verificar si el usuario ya existe
        Optional<Usuario> usuarioExistente = usuarioRepository.findByUsername(username);
        if (usuarioExistente.isPresent()) {
            return "El usuario ya existe";
        }

        // Encriptar la contraseña
        String passwordEncriptada = passwordEncoder.encode(password);

        // Crear y guardar el usuario
        Usuario usuario = new Usuario(username, passwordEncriptada);
        usuarioRepository.save(usuario);

        return "Usuario registrado correctamente";
    }

    /**
     * Login de usuario
     */
    public String login(String username, String password) {

        // Buscar el usuario
        Optional<Usuario> usuarioOptional = usuarioRepository.findByUsername(username);

        if (usuarioOptional.isEmpty()) {
            return "Usuario no encontrado";
        }

        Usuario usuario = usuarioOptional.get();

        // Verificar contraseña
        boolean passwordCorrecta =
                passwordEncoder.matches(password, usuario.getPassword());

        if (passwordCorrecta) {
            return "Autenticación satisfactoria";
        } else {
            return "Error en la autenticación";
        }
    }
}
