package desenvolvimento.mecaniqa_api.service;

import desenvolvimento.mecaniqa_api.dto.PecaDTO;
import desenvolvimento.mecaniqa_api.exception.DadosInvalidosException;
import desenvolvimento.mecaniqa_api.exception.PecaNaoEncontradaException;
import desenvolvimento.mecaniqa_api.mapper.PecaMapper;
import desenvolvimento.mecaniqa_api.model.Peca;
import desenvolvimento.mecaniqa_api.repository.PecaRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
@org.springframework.transaction.annotation.Transactional(readOnly = true)
public class PecaService {

    private final PecaMapper mapper;
    private final PecaRepository repository;

    public PecaService(PecaRepository repository, PecaMapper mapper) {
        this.mapper = mapper;
        this.repository = repository;
    }

    public List<PecaDTO> listarTodas() {
        return repository.findAllByOrderByNomeAsc().stream().map(mapper::paraDTO).toList();
    }

    public PecaDTO buscarPorCodigo(String codigo) {
        Peca peca = repository.findById(codigo)
                .orElseThrow(() -> new PecaNaoEncontradaException(codigo));
        return mapper.paraDTO(peca);
    }

    @org.springframework.transaction.annotation.Transactional
    public PecaDTO cadastrar(PecaDTO dto) {
        validar(dto);
        Peca peca = mapper.paraEntidade(dto);
        LocalDateTime agora = LocalDateTime.now().withNano(0);
        peca.setCodigo(null);
        peca.setDataCadastro(agora);
        peca.setDataAtualizacao(agora);
        return mapper.paraDTO(repository.save(peca));
    }

    @org.springframework.transaction.annotation.Transactional
    public PecaDTO atualizar(String codigo, PecaDTO dto) {
        validar(dto);
        Peca anterior = repository.findById(codigo)
                .orElseThrow(() -> new PecaNaoEncontradaException(codigo));
        Peca peca = mapper.paraEntidade(dto);
        peca.setCodigo(codigo);
        peca.setDataCadastro(anterior.getDataCadastro());
        peca.setDataAtualizacao(LocalDateTime.now().withNano(0));
        repository.save(peca);
        return buscarPorCodigo(codigo);
    }

    @org.springframework.transaction.annotation.Transactional
    public void excluir(String codigo) {
        if (!repository.existsById(codigo)) {
            throw new PecaNaoEncontradaException(codigo);
        }
        repository.deleteById(codigo);
    }

    private void validar(PecaDTO dto) {
        boolean invalido = dto == null
                || dto.getNome() == null
                || dto.getNome().isBlank()
                || dto.getCategoria() == null
                || dto.getQuantidadeEstoque() < 0
                || dto.getPrecoCusto() == null
                || dto.getPrecoVenda() == null
                || dto.getPrecoCusto().compareTo(BigDecimal.ZERO) < 0
                || dto.getPrecoVenda().compareTo(BigDecimal.ZERO) < 0;
        if (invalido) {
            throw new DadosInvalidosException(
                    "Informe nome, categoria, estoque e precos validos.");
        }
    }
}
