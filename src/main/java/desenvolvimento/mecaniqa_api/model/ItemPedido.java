
package desenvolvimento.mecaniqa_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "item_pedido")
public class ItemPedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pedido_id", nullable = false)
    private PedidoPecas pedido;

    protected ItemPedido() {}

    void setPedido(PedidoPecas pedido) { this.pedido = pedido; }


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "peca_codigo", nullable = false)
    private Peca peca;
    @Column(nullable = false)
    private int quantidade;

    public ItemPedido(Peca peca, int quantidade) {
        if (peca == null) {
            throw new IllegalArgumentException("A peça é obrigatória.");
        }

        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }

        this.peca = peca;
        this.quantidade = quantidade;
    }

    public Peca getPeca() {
        return peca;
    }

    public void setPeca(Peca peca) {
        if (peca == null) {
            throw new IllegalArgumentException("A peça é obrigatória.");
        }
        this.peca = peca;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        this.quantidade = quantidade;
    }
}
