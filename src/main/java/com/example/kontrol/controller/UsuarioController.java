package com.example.kontrol.controller;

import com.example.kontrol.model.Usuario;
import com.example.kontrol.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioRepository repository;
    private final BCryptPasswordEncoder encoder;

    public UsuarioController(UsuarioRepository repository, BCryptPasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    // 🔍 LISTAR
    @GetMapping
    public List<Usuario> listar() {
        return repository.findAll();
    }

    // 🔍 BUSCAR POR ID
    @GetMapping("/{id}")
    public Usuario buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // ➕ CRIAR
    @PostMapping
    public Usuario criar(@RequestBody Usuario usuario) {
        // 🔐 criptografa antes de salvar
        usuario.setSenha(encoder.encode(usuario.getSenha()));
        return repository.save(usuario);
    }

    // ✏️ ATUALIZAR
    @PutMapping("/{id}")
    public Usuario atualizar(@PathVariable Long id, @RequestBody Usuario usuario) {
        usuario.setId(id);
        return repository.save(usuario);
    }

    // ❌ DELETAR
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}