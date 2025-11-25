import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ContatoTOON {

    public static void gravar(List<Contato> lista) throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter("contatos.toon"));

        for (Contato c : lista) {
            pw.println("[contato]");
            pw.println("id=" + c.getId());
            pw.println("nome=" + c.getNome());
            pw.println("email=" + c.getEmail());
            pw.println("telefone=" + c.getTelefone());
            pw.println("nascimento=" + c.getNascimento());
            pw.println();
        }

        pw.close();
    }

    public static List<Contato> ler() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("contatos.toon"));
        List<Contato> lista = new ArrayList<>();

        String linha;
        Contato c = null;

        while ((linha = br.readLine()) != null) {
            linha = linha.trim();

            if (linha.equals("[contato]")) {
                c = new Contato();
            }
            if (linha.startsWith("id=")) c.setId(Integer.parseInt(linha.split("=")[1]));
            if (linha.startsWith("nome=")) c.setNome(linha.split("=")[1]);
            if (linha.startsWith("email=")) c.setEmail(linha.split("=")[1]);
            if (linha.startsWith("telefone=")) c.setTelefone(linha.split("=")[1]);
            if (linha.startsWith("nascimento=")) {
                c.setNascimento(linha.split("=")[1]);
                lista.add(c);
            }
        }

        br.close();
        return lista;
    }
}
