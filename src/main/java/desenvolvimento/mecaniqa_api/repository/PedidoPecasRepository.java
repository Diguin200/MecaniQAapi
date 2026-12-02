package desenvolvimento.mecaniqa_api.repository;
import desenvolvimento.mecaniqa_api.model.PedidoPecas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface PedidoPecasRepository extends JpaRepository<PedidoPecas, Long> {
    List<PedidoPecas> findAllByOrderByIdAsc();
}
