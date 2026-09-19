import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        String arquivo = "PRODUTOS.txt";
        Scanner sc = new Scanner(System.in);
        try(BufferedReader buf = new BufferedReader(new InputStreamReader(new FileInputStream(arquivo)))){
            String linha;
            ArrayList<Produto> listaProduto = new ArrayList<>();
            ArrayList<ItemCompra> listaItem = new ArrayList<>();
            while ((linha = buf.readLine()) != null) {
                String[] partes = linha.split(";");
                int codigo = Integer.parseInt(partes[0]);
                String descricao = partes[1];
                double preco = Double.parseDouble(partes[2]);
                listaProduto.add(new Produto(codigo,descricao,preco));

            }
            for(Produto p:listaProduto){
                System.out.println(p.getCodigo()+" "+p.getDescricao()+ " "+ p.getPreco());
            }
            /*
            int cod=1;
            while(cod!=0){
                System.out.println("----Produto----");
                System.out.println("Codigo do Produto: digite 0 para sair");
                cod = sc.nextInt();
                boolean encontrado = false;
                for(Produto p: listaProduto){
                    if(p.getCodigo() == cod){
                        encontrado=true;
                        break;
                    }
                }
                if(encontrado==false){
                    System.out.println("Codigo não encontrado");
                }else{
                    int qtd = 0;
                    while(qtd==0){
                        System.out.println("Quantidade do produto:");
                        qtd = sc.nextInt();
                    }
                    listaItem.add(new ItemCompra(cod,qtd));
                }
            }
            Carrinho carrinho = new Carrinho(listaItem,10.0);
            carrinho.mostrar();                            
            sc.close();  */ 

        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    
}
