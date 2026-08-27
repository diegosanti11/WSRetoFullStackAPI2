package ws.reto.fullstack.WSRetoFullStackAPI2.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import ws.reto.fullstack.WSRetoFullStackAPI2.dto.LoginRequestDTO;
import ws.reto.fullstack.WSRetoFullStackAPI2.record.LoginResponseDTO;
import ws.reto.fullstack.WSRetoFullStackAPI2.service.LoginService;


@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class LoginController {

    private final LoginService loginService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request) {
    	
    	System.out.println("%s - %s".formatted(request.getUsuario(),request.getPassword()));
        boolean correcto = loginService.validar(request.getUsuario(),request.getPassword());
        System.out.println("CORRECTO: "+correcto);

        if (!correcto) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new LoginResponseDTO(false,"Usuario o contraseña incorrectos"));
        }
        return ResponseEntity.ok(new LoginResponseDTO(true,"Login correcto"));
    }
}
