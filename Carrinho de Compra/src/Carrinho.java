import java.util.ArrayList;

public class Carrinho {
    private ArrayList<ItemCompra> listaItens = new ArrayList<>();
    private double porcentagemDesconto;

    public Carrinho(ArrayList<ItemCompra> lst, double porcentagemDesconto){
        this.listaItens = lst;
        this.porcentagemDesconto = porcentagemDesconto;
    }

    public void mostrar(){
        for(int i = 0;i<listaItens.size();i++){
            System.out.println((i+1)+"   "+listaItens.get(i).mostrar());
        }
    }

    public double obterSubtotal(){
        double total;
        for(int i = 0;i<listaItens.size();i++){
            total += listaItens.obterSubtotal();
        }
        return total;
    }
    
    public double obterValorDesconto(){
        return obterSubtotal()*(porcentagemDesconto/100);
    }

    public double obterTotal(){
        return obterSubtotal()-obterValorDesconto();
    }


}
