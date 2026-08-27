package ws.reto.fullstack.WSRetoFullStackAPI2.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import ws.reto.fullstack.WSRetoFullStackAPI2.entity.Usuario;
import ws.reto.fullstack.WSRetoFullStackAPI2.repository.UsuarioRepository;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public boolean validar(String usuario, String password) {

        Usuario usuarioBD = usuarioRepository.findByUsuario(usuario).orElse(null);

        if (usuarioBD == null) {
            return false;
        }

        return passwordEncoder.matches(
                password,
                usuarioBD.getPassword()
        );
    }
}
