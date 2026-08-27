package ws.reto.fullstack.WSRetoFullStackAPI2.controller;

import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import ws.reto.fullstack.WSRetoFullStackAPI2.dto.ActualizarEstatusDTO;
import ws.reto.fullstack.WSRetoFullStackAPI2.dto.RequestOperacionDTO;
import ws.reto.fullstack.WSRetoFullStackAPI2.dto.ResponseOperacionDTO;
import ws.reto.fullstack.WSRetoFullStackAPI2.service.TransaccionService;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ws.reto.fullstack.WSRetoFullStackAPI2.entity.Transaccion;


@RestController
@RequestMapping("/api2")
@RequiredArgsConstructor
public class API2Controller {
	
    private final TransaccionService transaccionService;

	@PostMapping("/insertaTransaccion")
	public ResponseOperacionDTO insertaTransaccion(@RequestBody RequestOperacionDTO request) {	
		return transaccionService.guardar(request);
	}
	
    @GetMapping("/sort")
    public ResponseEntity<Page<Transaccion>> consultar(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Page<Transaccion> resultado = transaccionService.consultar(page,size,sortBy,direction);
        return ResponseEntity.ok(resultado);
    }
    
    @PatchMapping("/cancelar")
    public ResponseEntity<String> cancelar(@RequestBody ActualizarEstatusDTO request) {

        transaccionService.cancelar(request);

        return ResponseEntity.ok("Transacción cancelada correctamente");
    }
	

}
