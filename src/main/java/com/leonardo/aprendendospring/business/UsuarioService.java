package com.leonardo.aprendendospring.business;

import com.leonardo.aprendendospring.infrastructure.entity.Usuario;
import com.leonardo.aprendendospring.infrastructure.exceptions.ConflictException;
import com.leonardo.aprendendospring.infrastructure.exceptions.ResourceNotFoundException;
import com.leonardo.aprendendospring.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;


    public Usuario salvaUsuario(Usuario usuario) {
        try {
            emailExiste(usuario.getEmail());
            usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
            return usuarioRepository.save(usuario);

        } catch (ConflictException e) {
            throw new ConflictException("Email já cadastrado", e.getCause());
        }
    }

    public void emailExiste(String email){
        try {
            boolean existe = verificarEmailExistente(email);
            if (existe){
                throw new ConflictException("Email já cadastrado" + email);
            }

        }catch (ConflictException e){
            throw new ConflictException("Email já cadastrado" + e.getCause());

        }
    }

    public boolean verificarEmailExistente(String email){
        return usuarioRepository.existsByEmail(email);

    }
    public Usuario buscarUsuarioPorEmail(String email){
        return usuarioRepository.findByEmail(email).orElseThrow(
                () -> new ResourceNotFoundException("email não encontado" + email));
    }

    public void deletaUsuarioPorEmail(String email){
        usuarioRepository.deleteByEmail(email);
    }


}
