package ws.reto.fullstack.WSRetoFullStackAPI2.service;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import ws.reto.fullstack.WSRetoFullStackAPI2.dto.ActualizarEstatusDTO;
import ws.reto.fullstack.WSRetoFullStackAPI2.dto.RequestOperacionDTO;
import ws.reto.fullstack.WSRetoFullStackAPI2.dto.ResponseOperacionDTO;
import ws.reto.fullstack.WSRetoFullStackAPI2.entity.Transaccion;
import ws.reto.fullstack.WSRetoFullStackAPI2.repository.TransaccionRepository;

@Service
@RequiredArgsConstructor
public class TransaccionService {

    private final TransaccionRepository transaccionRepository;

    public ResponseOperacionDTO guardar(RequestOperacionDTO request) {

        Transaccion transaccion = Transaccion.builder()
                .operacion(request.getOperacion())
                .importe(new BigDecimal(request.getImporte()))
                .cliente(request.getCliente())
                .secreto(request.getSecreto())
                .estatus("Aprobada")
                .build();

        transaccion = transaccionRepository.save(transaccion);

        String referencia = generarReferencia();

        transaccion.setReferencia(referencia);

        transaccion = transaccionRepository.save(transaccion);

        return ResponseOperacionDTO.builder()
                .id(transaccion.getId())
                .estatus(transaccion.getEstatus())
                .referencia(transaccion.getReferencia())
                .operacion(transaccion.getOperacion())
                .build();
    }
    
    
 public Page<Transaccion> consultar(int pagina,int registros,String ordenarPor,String direccion) {

        Sort sort;

        if ("desc".equalsIgnoreCase(direccion)) {
            sort = Sort.by(ordenarPor).descending();
        } else {
            sort = Sort.by(ordenarPor).ascending();
        }

        Pageable pageable = PageRequest.of(pagina,registros,sort);
        return transaccionRepository.findAll(pageable);
    }
 

 @Transactional
 public void cancelar(ActualizarEstatusDTO request) {

     if (!"cancelar".equalsIgnoreCase(request.getEstatus())) {
         throw new RuntimeException("El estatus solicitado debe ser cancelar");
     }

     int registrosActualizados = transaccionRepository.cancelarTransaccion(request.getId(),request.getReferencia());

     if (registrosActualizados == 0) {
         throw new RuntimeException("No se encontró una transacción aprobada con el id y referencia enviados");
     }
 }

    private String generarReferencia() {

        String referencia;

        do {
            int numero = ThreadLocalRandom.current().nextInt(1, 1_000_000);
            referencia = String.format("%06d", numero);
            
        } while (transaccionRepository.existsByReferencia(referencia));

        return referencia;
    }
}
