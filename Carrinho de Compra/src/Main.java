import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        String arquivo = "PRODUTOS.txt";
        try(BufferedReader buf = new BufferedReader(new InputStreamReader(new FileInputStream(arquivo)))){
            String linha;
            while ((linha = buf.readLine()) != null) {
                String[] partes = linha.split(";");
                int codigo = Integer.parseInt(partes[0]);
                String descricao = partes[1];
                double preco = Double.parseDouble(partes[3]);
                
            }
            
                                        
            
        }catch (Exception e) {
            System.out.println("Erro de leitura");
        }
    }
}
