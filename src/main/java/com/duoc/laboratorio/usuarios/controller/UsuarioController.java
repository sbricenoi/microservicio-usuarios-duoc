package com.duoc.laboratorio.usuarios.controller;

import com.duoc.laboratorio.usuarios.dto.*;
import com.duoc.laboratorio.usuarios.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/registro")
    public ResponseEntity<ApiResponse<UsuarioDTO>> registrarUsuario(@Valid @RequestBody RegistroRequest request) {
        UsuarioDTO usuarioCreado = usuarioService.registrarUsuario(request);
        ApiResponse<UsuarioDTO> response = ApiResponse.success("Usuario registrado exitosamente", usuarioCreado);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse loginResponse = usuarioService.login(request);
        ApiResponse<LoginResponse> response = ApiResponse.success("Inicio de sesión exitoso", loginResponse);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UsuarioDTO>>> obtenerTodos() {
        List<UsuarioDTO> usuarios = usuarioService.obtenerTodos();
        ApiResponse<List<UsuarioDTO>> response = ApiResponse.success("Lista de usuarios obtenida exitosamente", usuarios);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UsuarioDTO>> obtenerPorId(@PathVariable Long id) {
        UsuarioDTO usuario = usuarioService.obtenerPorId(id);
        ApiResponse<UsuarioDTO> response = ApiResponse.success("Usuario encontrado", usuario);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/rol/{rol}")
    public ResponseEntity<ApiResponse<List<UsuarioDTO>>> obtenerPorRol(@PathVariable String rol) {
        List<UsuarioDTO> usuarios = usuarioService.obtenerPorRol(rol);
        ApiResponse<List<UsuarioDTO>> response = ApiResponse.success("Usuarios con rol " + rol + " obtenidos exitosamente", usuarios);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/buscar")
    public ResponseEntity<ApiResponse<List<UsuarioDTO>>> buscar(@RequestParam String texto) {
        List<UsuarioDTO> usuarios = usuarioService.buscarPorNombreOApellido(texto);
        ApiResponse<List<UsuarioDTO>> response = ApiResponse.success("Búsqueda completada", usuarios);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UsuarioDTO>> actualizarUsuario(@PathVariable Long id, @Valid @RequestBody UsuarioDTO usuarioDTO) {
        UsuarioDTO usuarioActualizado = usuarioService.actualizarUsuario(id, usuarioDTO);
        ApiResponse<UsuarioDTO> response = ApiResponse.success("Usuario actualizado exitosamente", usuarioActualizado);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> eliminarUsuario(@PathVariable Long id) {
        usuarioService.eliminarUsuario(id);
        ApiResponse<Object> response = ApiResponse.success("Usuario eliminado exitosamente", null);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}/permanente")
    public ResponseEntity<ApiResponse<Object>> eliminarUsuarioPermanente(@PathVariable Long id) {
        usuarioService.eliminarUsuarioPermanente(id);
        ApiResponse<Object> response = ApiResponse.success("Usuario eliminado permanentemente", null);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> healthCheck() {
        ApiResponse<String> response = ApiResponse.success("Microservicio de Usuarios funcionando correctamente", "OK");
        return ResponseEntity.ok(response);
    }
}
