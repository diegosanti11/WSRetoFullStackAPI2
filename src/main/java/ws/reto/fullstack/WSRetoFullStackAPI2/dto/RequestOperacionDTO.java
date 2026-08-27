package ws.reto.fullstack.WSRetoFullStackAPI2.dto;


import lombok.Data;

@Data
public class RequestOperacionDTO {
	

	private String operacion;
	private String importe;
	private String cliente;
	private String secreto;

}
