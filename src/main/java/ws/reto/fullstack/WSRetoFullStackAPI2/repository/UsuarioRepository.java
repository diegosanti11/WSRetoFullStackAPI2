package ws.reto.fullstack.WSRetoFullStackAPI2.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import ws.reto.fullstack.WSRetoFullStackAPI2.entity.Usuario;


public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUsuario(String usuario);
}