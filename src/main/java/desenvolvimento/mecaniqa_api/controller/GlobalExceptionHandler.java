package desenvolvimento.mecaniqa_api.controller;
import desenvolvimento.mecaniqa_api.exception.*;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import java.util.Map;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<Map<String,String>> naoEncontrado(RecursoNaoEncontradoException e) { return RespostaErro.de(HttpStatus.NOT_FOUND,e.getMessage()); }
    @ExceptionHandler(DadosInvalidosException.class)
    public ResponseEntity<Map<String,String>> invalidos(DadosInvalidosException e) { return RespostaErro.de(HttpStatus.BAD_REQUEST,e.getMessage()); }
    @ExceptionHandler(RegraDeNegocioException.class)
    public ResponseEntity<Map<String,String>> conflito(RegraDeNegocioException e) { return RespostaErro.de(HttpStatus.CONFLICT,e.getMessage()); }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String,String>> integridade(DataIntegrityViolationException e) { return RespostaErro.de(HttpStatus.CONFLICT,"Operação viola a integridade dos dados."); }
    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class})
    public ResponseEntity<Map<String,String>> formato(Exception e) { return RespostaErro.de(HttpStatus.BAD_REQUEST,"Dados da requisição inválidos."); }
    @ExceptionHandler({PersistenciaException.class, DataAccessException.class, jakarta.persistence.PersistenceException.class, org.springframework.transaction.TransactionException.class})
    public ResponseEntity<Map<String,String>> persistencia(Exception e) { return RespostaErro.de(HttpStatus.INTERNAL_SERVER_ERROR,"Falha na persistência dos dados."); }
}
