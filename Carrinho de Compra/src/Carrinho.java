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
    
    public double obterValorDesconto(){

    }

    public double obterSubtotal(){

    }

    public double obterTotal(){

    }


}
