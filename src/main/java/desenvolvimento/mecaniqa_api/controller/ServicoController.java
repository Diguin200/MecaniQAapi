package desenvolvimento.mecaniqa_api.controller;

import desenvolvimento.mecaniqa_api.dto.ServicoDTO;
import desenvolvimento.mecaniqa_api.service.ServicoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/servicos")
public class ServicoController {

    private final ServicoService service;

    public ServicoController(ServicoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<?> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<?> buscarPorCodigo(@PathVariable String codigo) {
        return ResponseEntity.ok(service.buscarPorCodigo(codigo));
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody ServicoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrar(dto));
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<?> atualizar(@PathVariable String codigo, @RequestBody ServicoDTO dto) {
        return ResponseEntity.ok(service.atualizar(codigo, dto));
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<?> excluir(@PathVariable String codigo) {
        service.excluir(codigo);
        return ResponseEntity.noContent().build();
    }
}
