import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ContatoCSV {

    public static void gravar(List<Contato> lista) throws IOException {
        FileWriter arq = new FileWriter("contatos.csv");
        PrintWriter gravarArq = new PrintWriter(arq);

        for (Contato c : lista) {
            gravarArq.printf("%d;%s;%s;%s;%s\n",
                    c.getId(),
                    c.getNome(),
                    c.getEmail(),
                    c.getTelefone(),
                    c.getNascimento());
        }

        arq.close();
    }

    public static List<Contato> ler() throws IOException {
        List<Contato> lista = new ArrayList<>();
        FileReader arq = new FileReader("contatos.csv");
        BufferedReader lerArq = new BufferedReader(arq);

        String linha = lerArq.readLine();

        while (linha != null) {
            String[] p = linha.split(";");

            Contato c = new Contato();
            c.setId(Integer.parseInt(p[0]));
            c.setNome(p[1]);
            c.setEmail(p[2]);
            c.setTelefone(p[3]);
            c.setNascimento(p[4]);

            lista.add(c);
            linha = lerArq.readLine();
        }

        arq.close();
        return lista;
    }
}
