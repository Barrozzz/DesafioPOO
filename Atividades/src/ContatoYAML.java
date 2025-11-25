import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ContatoYAML {

    public static void gravar(List<Contato> lista) throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter("contatos.yaml"));

        for (Contato c : lista) {
            pw.println("- id: " + c.getId());
            pw.println("  nome: " + c.getNome());
            pw.println("  email: " + c.getEmail());
            pw.println("  telefone: " + c.getTelefone());
            pw.println("  nascimento: " + c.getNascimento());
            pw.println();
        }

        pw.close();
    }

    public static List<Contato> ler() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("contatos.yaml"));
        List<Contato> lista = new ArrayList<>();

        String linha;
        Contato c = null;

        while ((linha = br.readLine()) != null) {
            linha = linha.trim();

            if (linha.startsWith("- id:")) {
                c = new Contato();
                c.setId(Integer.parseInt(linha.split(":")[1].trim()));
            }
            if (linha.startsWith("nome:")) {
                c.setNome(linha.split(":")[1].trim());
            }
            if (linha.startsWith("email:")) {
                c.setEmail(linha.split(":")[1].trim());
            }
            if (linha.startsWith("telefone:")) {
                c.setTelefone(linha.split(":")[1].trim());
            }
            if (linha.startsWith("nascimento:")) {
                c.setNascimento(linha.split(":")[1].trim());
                lista.add(c);
            }
        }

        br.close();
        return lista;
    }
}
