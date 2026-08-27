package ws.reto.fullstack.WSRetoFullStackAPI2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import ws.reto.fullstack.WSRetoFullStackAPI2.entity.Transaccion;

@Repository
public interface TransaccionRepository extends JpaRepository<Transaccion, Long> {
	
	  @Modifying
	  @Query("""
	        UPDATE Transaccion t
	        SET t.estatus = 'Cancelada'
	        WHERE t.id = :id
	          AND t.referencia = :referencia
	  		""")
	  int cancelarTransaccion(@Param("id") Long id, @Param("referencia") String referencia);
	  
	  boolean existsByReferencia(String referencia);
}
