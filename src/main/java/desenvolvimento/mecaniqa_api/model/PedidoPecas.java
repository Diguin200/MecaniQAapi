
package desenvolvimento.mecaniqa_api.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedido_pecas")
public class PedidoPecas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.VARCHAR)
    @Column(nullable = false, length = 30)
    private StatusPedidoPecas status;
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("id ASC")
    private List<ItemPedido> itens;

    protected PedidoPecas() { this(null); }

    public PedidoPecas(Long id) {
        this.id = id;
        this.status = StatusPedidoPecas.ORCANDO;
        this.itens = new ArrayList<>();
    }

    /** Reconstrói um pedido já persistido (usado pelo mapper do banco). */
    public PedidoPecas(Long id, StatusPedidoPecas status, List<ItemPedido> itens) {
        this.id = id;
        this.status = status;
        this.itens = new ArrayList<>(itens);
        this.itens.forEach(item -> item.setPedido(this));
    }

    public void adicionarItem(ItemPedido item) {
        if (status != StatusPedidoPecas.ORCANDO) {
            throw new IllegalStateException(
                "Só é possível adicionar peças enquanto o pedido está sendo orçado."
            );
        }

        if (item == null) {
            throw new IllegalArgumentException("O item é obrigatório.");
        }

        item.setPedido(this);
        itens.add(item);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public StatusPedidoPecas getStatus() {
        return status;
    }

    public void setStatus(StatusPedidoPecas status) {
        if (status == null) {
            throw new IllegalArgumentException("O status é obrigatório.");
        }

        this.status = status;
    }

    public List<ItemPedido> getItens() {
        return new ArrayList<>(itens);
    }
}
    