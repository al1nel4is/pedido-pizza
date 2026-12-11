package model;

public class ItemPedido {
    private String sabor;
    private String tamanho;
    private int quantidade;
    private double precoUnitario;

    public ItemPedido() {
    }

    public ItemPedido(String sabor, String tamanho, int quantidade, double precoUnitario) {
        this.sabor = sabor;
        this.tamanho = tamanho;
        setQuantidade(quantidade);
        setPrecoUnitario(precoUnitario);
    }

    public double calcularSubtotal() {
        return precoUnitario * quantidade;
    }

    public String getSabor() {
        return sabor;
    }

    public void String sabor() {
        this.sabor = sabor;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void String tamanho {
        this.tamanho = tamanho;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade > 0) {
            this.quantidade = quantidade;
        }
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void StingPrecoUnitario(double precoUnitario) {
        if (precoUnitario >= 0) {
            this.precoUnitario = precoUnitario;
        }
    }

    @Override
    public String toString() {
        return String.format("%dx Tam %s - %s | Subtotal: R$ %.2f", 
                quantidade, tamanho, sabor, calcularSubtotal());
    }
}

