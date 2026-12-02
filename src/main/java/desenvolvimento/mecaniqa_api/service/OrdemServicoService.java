package desenvolvimento.mecaniqa_api.service;

import desenvolvimento.mecaniqa_api.builder.OrdemServicoBuilder;
import desenvolvimento.mecaniqa_api.dto.OrdemServicoDTO;
import desenvolvimento.mecaniqa_api.exception.DadosInvalidosException;
import desenvolvimento.mecaniqa_api.exception.OrdemServicoNaoEncontradaException;
import desenvolvimento.mecaniqa_api.mapper.OrdemServicoMapper;
import desenvolvimento.mecaniqa_api.model.OrdemServico;
import desenvolvimento.mecaniqa_api.repository.OrdemServicoRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
@org.springframework.transaction.annotation.Transactional(readOnly = true)
public class OrdemServicoService {

    private final OrdemServicoMapper mapper;
    private final OrdemServicoRepository repository;

    public OrdemServicoService(OrdemServicoRepository repository, OrdemServicoMapper mapper) {
        this.mapper = mapper;
        this.repository = repository;
    }

    @org.springframework.transaction.annotation.Transactional
    public OrdemServicoDTO criar(OrdemServicoDTO dto) {
        if (dto == null) {
            throw new DadosInvalidosException("Os dados da ordem de serviço são obrigatórios.");
        }
        try {
            OrdemServico ordem = new OrdemServicoBuilder()
                    .descricao(dto.getDescricao())
                    .nomeCliente(dto.getNomeCliente())
                    .build();
            return mapper.paraDTO(repository.save(ordem));
        } catch (IllegalArgumentException e) {
            throw new DadosInvalidosException(e.getMessage());
        }
    }

    public List<OrdemServicoDTO> listar() {
        return repository.findAllByOrderByIdAsc().stream().map(mapper::paraDTO).toList();
    }

    public OrdemServicoDTO buscarPorId(Long id) {
        return mapper.paraDTO(buscarEntidade(id));
    }

    @org.springframework.transaction.annotation.Transactional
    public OrdemServicoDTO atualizarStatus(Long id, OrdemServicoDTO dto) {
        if (dto == null || dto.getStatus() == null) {
            throw new DadosInvalidosException("O status é obrigatório.");
        }
        OrdemServico ordem = buscarEntidade(id);
        ordem.setStatus(dto.getStatus());
        repository.save(ordem);
        return mapper.paraDTO(ordem);
    }

    @org.springframework.transaction.annotation.Transactional
    public void excluir(Long id) {
        if (!repository.existsById(id)) {
            throw new OrdemServicoNaoEncontradaException(id);
        }
        repository.deleteById(id);
    }

    private OrdemServico buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new OrdemServicoNaoEncontradaException(id));
    }
}
