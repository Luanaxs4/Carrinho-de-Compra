import java.util.ArrayList;

public class Carrinho {
    private ArrayList<ItemCompra> listaItens;
    private double porcentagemDesconto;

    public Carrinho(ArrayList<ItemCompra> listItens, double porcentagemDesconto) {
        this.listaItens = listItens;
        this.porcentagemDesconto = porcentagemDesconto;
    }

    public double obterSubtotal() {
        double total = 0.0;
        for(int i = 0; i < listaItens.size(); i++){
            total += listaItens.get(i).obterSubtotal();
        }
        return total;
    }
    
    public double obterValorDesconto() {
        return obterSubtotal() * (porcentagemDesconto / 100);
    }

    public double obterTotal() {
        return obterSubtotal() - obterValorDesconto();
    }

    public void mostrar() {
        System.out.println(" | Item | Preço | Quantidade | Subtotal");
        System.out.println("---------------------------------------------------------");
        
        for(int i = 0; i < listaItens.size(); i++){
            System.out.print((i + 1) + " | ");
            listaItens.get(i).mostrar(); // Chama o void mostrar() do ItemCompra
        }
        
        System.out.println("\n | Subtotal | | | R$ " + String.format("%.2f", obterSubtotal()));
        System.out.println(" | Descontos | | | R$ -" + String.format("%.2f", obterValorDesconto()));
        System.out.println(" | TOTAL | | | R$ " + String.format("%.2f", obterTotal()));
    }
}