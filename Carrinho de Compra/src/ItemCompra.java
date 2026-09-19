public class ItemCompra {
    private int codigo;
    private int quantidade;
    private Produto produto;

    
    public ItemCompra(int codigo, int quantidade, Produto produto) {
        this.codigo = codigo;
        this.quantidade = quantidade;
        this.produto = produto;
    }

    
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    
    public double obterSubtotal() {
        return quantidade * produto.getPreco();
    }

    
    public void mostrar() {
        System.out.printf("%s | R$ %.2f | %d | R$ %.2f\n", 
            produto.getDescricao(), 
            produto.getPreco(), 
            quantidade, 
            obterSubtotal());
    }
}
