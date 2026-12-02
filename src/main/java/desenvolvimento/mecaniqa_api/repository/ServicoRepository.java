package desenvolvimento.mecaniqa_api.repository;
import desenvolvimento.mecaniqa_api.model.Servico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface ServicoRepository extends JpaRepository<Servico, String> {
    List<Servico> findAllByOrderByNomeAsc();
}
