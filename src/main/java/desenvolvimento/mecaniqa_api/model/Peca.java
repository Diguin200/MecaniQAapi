
package desenvolvimento.mecaniqa_api.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "peca")
public class Peca {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(length = 36)
    private String codigo;
    @Column(name = "codigo_barras", length = 50)
    private String codigoBarras;
    @Column(nullable = false, length = 150)
    private String nome;
    @Column(length = 150)
    private String fornecedor;
    @Column(nullable = false)
    private int quantidadeEstoque;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precoCusto;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precoVenda;
    @Column(nullable = false, updatable = false)
    private LocalDateTime dataCadastro;
    @Column(nullable = false)
    private LocalDateTime dataAtualizacao;
    @Column(length = 30)
    private String tamanho;
    @Column(length = 30)
    private String cor;
    @Enumerated(EnumType.STRING)
    @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.VARCHAR)
    @Column(nullable = false, length = 30)
    private CategoriaPeca categoria;

    public Peca() {
    }

    public Peca(String codigo, String codigoBarras, String nome,
                String fornecedor, int quantidadeEstoque,
                BigDecimal precoCusto, BigDecimal precoVenda,
                String tamanho, String cor, CategoriaPeca categoria) {

        this.codigo = codigo;
        this.codigoBarras = codigoBarras;
        this.nome = nome;
        this.fornecedor = fornecedor;
        this.quantidadeEstoque = quantidadeEstoque;
        this.precoCusto = precoCusto;
        this.precoVenda = precoVenda;
        this.tamanho = tamanho;
        this.cor = cor;
        this.categoria = categoria;
        this.dataCadastro = LocalDateTime.now();
        this.dataAtualizacao = LocalDateTime.now();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(String fornecedor) {
        this.fornecedor = fornecedor;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public BigDecimal getPrecoCusto() {
        return precoCusto;
    }

    public void setPrecoCusto(BigDecimal precoCusto) {
        this.precoCusto = precoCusto;
    }

    public BigDecimal getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(BigDecimal precoVenda) {
        this.precoVenda = precoVenda;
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

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public CategoriaPeca getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaPeca categoria) {
        this.categoria = categoria;
    }
}
