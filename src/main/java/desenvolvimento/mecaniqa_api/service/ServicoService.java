package desenvolvimento.mecaniqa_api.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import desenvolvimento.mecaniqa_api.dto.ServicoDTO;
import desenvolvimento.mecaniqa_api.exception.DadosInvalidosException;
import desenvolvimento.mecaniqa_api.exception.ServicoNaoEncontradoException;
import desenvolvimento.mecaniqa_api.mapper.ServicoMapper;
import desenvolvimento.mecaniqa_api.model.Servico;
import desenvolvimento.mecaniqa_api.repository.ServicoRepository;

@Service
@org.springframework.transaction.annotation.Transactional(readOnly = true)
public class ServicoService {

    private final ServicoMapper mapper;
    private final ServicoRepository repository;

    public ServicoService(ServicoRepository repository, ServicoMapper mapper) {
        this.mapper = mapper;
        this.repository = repository;
    }

    public List<ServicoDTO> listarTodos() {
        return repository.findAllByOrderByNomeAsc().stream().map(mapper::paraDTO).toList();
    }

    public ServicoDTO buscarPorCodigo(String codigo) {
        Servico servico = repository.findById(codigo)
                .orElseThrow(() -> new ServicoNaoEncontradoException(codigo));
        return mapper.paraDTO(servico);
    }

    @org.springframework.transaction.annotation.Transactional
    public ServicoDTO cadastrar(ServicoDTO dto) {
        validar(dto);
        Servico servico = mapper.paraEntidade(dto);
        LocalDateTime agora = LocalDateTime.now().withNano(0);
        servico.setCodigo(null);
        servico.setDataCadastro(agora);
        servico.setDataAtualizacao(agora);
        return mapper.paraDTO(repository.save(servico));
    }

   @org.springframework.transaction.annotation.Transactional
public ServicoDTO atualizar(String codigo, ServicoDTO dto) {
    validar(dto);

    Servico anterior = repository.findById(codigo)
            .orElseThrow(() -> new ServicoNaoEncontradoException(codigo));

    Servico servico = mapper.paraEntidade(dto);
    servico.setCodigo(codigo);
    servico.setDataCadastro(anterior.getDataCadastro());
    servico.setDataAtualizacao(LocalDateTime.now().withNano(0));

    repository.save(servico);
    return buscarPorCodigo(codigo);
}

    @org.springframework.transaction.annotation.Transactional
    public void excluir(String codigo) {
        if (!repository.existsById(codigo)) {
            throw new ServicoNaoEncontradoException(codigo);
        }
        repository.deleteById(codigo);
    }

    private void validar(ServicoDTO dto) {
        boolean invalido = dto == null
                || dto.getNome() == null
                || dto.getNome().isBlank()
                || dto.getDuracaoEstimadaMinutos() <= 0
                || dto.getCustoTabela() == null
                || dto.getCustoTabela().compareTo(BigDecimal.ZERO) < 0;
        if (invalido) {
            throw new DadosInvalidosException("Informe nome, duração positiva e custo válido.");
        }
    }
}
