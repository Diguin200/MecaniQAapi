
package desenvolvimento.mecaniqa_api.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "servico")
public class Servico {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(length = 36)
    private String codigo;
    @Column(nullable = false, length = 150)
    private String nome;
    @Column(nullable = false)
    private int duracaoEstimadaMinutos; 
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal custoTabela;
    @Column(nullable = false, updatable = false)
    private LocalDateTime dataCadastro;
    @Column(nullable = false)
    private LocalDateTime dataAtualizacao;

    public Servico() {
    }

    public Servico(String codigo, String nome,
                   int duracaoEstimadaMinutos, BigDecimal custoTabela) {
        this.codigo = codigo;
        this.nome = nome;
        this.duracaoEstimadaMinutos = duracaoEstimadaMinutos;
        this.custoTabela = custoTabela;
        this.dataCadastro = LocalDateTime.now();
        this.dataAtualizacao = LocalDateTime.now();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getDuracaoEstimadaMinutos() {
        return duracaoEstimadaMinutos;
    }

    public void setDuracaoEstimadaMinutos(int duracaoEstimadaMinutos) {
        this.duracaoEstimadaMinutos = duracaoEstimadaMinutos;
    }

    public BigDecimal getCustoTabela() {
        return custoTabela;
    }

    public void setCustoTabela(BigDecimal custoTabela) {
        this.custoTabela = custoTabela;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(LocalDateTime dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }
}
