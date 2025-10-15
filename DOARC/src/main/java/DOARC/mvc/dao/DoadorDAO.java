
package DOARC.mvc.dao;

import DOARC.mvc.model.Doador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoadorDAO extends JpaRepository<Doador, Long> {
    // Nenhuma implementação de método é necessária aqui.
    // O Spring Data JPA fornece automaticamente: save(), findById(), findAll(), deleteById(), etc.
}