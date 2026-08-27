package ws.reto.fullstack.WSRetoFullStackAPI2.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseOperacionDTO {

    private Long id;
    private String estatus;
    private String referencia;
    private String operacion;
}