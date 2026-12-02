package desenvolvimento.mecaniqa_api.repository;
import desenvolvimento.mecaniqa_api.model.Peca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface PecaRepository extends JpaRepository<Peca, String> {
    List<Peca> findAllByOrderByNomeAsc();
}
