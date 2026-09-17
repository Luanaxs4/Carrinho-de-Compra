public class ItemCompra {
    private int codigo;
    private int quantidade;

    public ItemCompra(int codigo, int quantidade) {
        this.codigo = codigo;
        this.quantidade = quantidade;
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

    public void obtersubtotal() {
       double subtotal = getQuantidade() * getPreco();
        return subtotal;

    } 

    public String mostrar() {
        System.out.println("O produto" + get.descrição + "custa" + get.preco + ". Você está fazendo o pedido de " + quantidade + "produto(s) e o subtotal é de" + obtersubtotal());

    }

    

    
    

}