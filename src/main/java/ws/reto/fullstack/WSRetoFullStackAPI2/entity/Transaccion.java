package ws.reto.fullstack.WSRetoFullStackAPI2.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Transaccion {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, length = 20)
	private String operacion;
	
	@Column(nullable = false, scale = 2)
	private BigDecimal importe;
	
	@Column(nullable = false, length = 100)
	private String cliente;
	
	@Column(unique = true)
	private String referencia;
	
	@Column(nullable = false, length = 20)
	private String estatus;
	
	@Column(nullable = false, length = 500)
	private String secreto;

}
