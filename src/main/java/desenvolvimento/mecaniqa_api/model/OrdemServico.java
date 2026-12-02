
package desenvolvimento.mecaniqa_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ordem_servico")
public class OrdemServico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 255)
    private String descricao;
    @Column(nullable = false, length = 150)
    private String nomeCliente;
    @Enumerated(EnumType.STRING)
    @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.VARCHAR)
    @Column(nullable = false, length = 30)
    private StatusOrdemServico status;

    protected OrdemServico() {}

    public OrdemServico(
            Long id,
            String descricao,
            String nomeCliente,
            StatusOrdemServico status) {
        this.id = id;
        this.descricao = descricao;
        this.nomeCliente = nomeCliente;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public StatusOrdemServico getStatus() {
        return status;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public void setStatus(StatusOrdemServico status) {
        if (status == null) {
            throw new IllegalArgumentException("O status é obrigatório.");
        }
        this.status = status;
    }
}
