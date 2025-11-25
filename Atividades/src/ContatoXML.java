import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ContatoXML {

    public static void gravar(List<Contato> lista) throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter("contatos.xml"));

        pw.println("<contatos>");

        for (Contato c : lista) {
            pw.println("  <contato>");
            pw.println("    <id>" + c.getId() + "</id>");
            pw.println("    <nome>" + c.getNome() + "</nome>");
            pw.println("    <email>" + c.getEmail() + "</email>");
            pw.println("    <telefone>" + c.getTelefone() + "</telefone>");
            pw.println("    <nascimento>" + c.getNascimento() + "</nascimento>");
            pw.println("  </contato>");
        }

        pw.println("</contatos>");
        pw.close();
    }

    public static List<Contato> ler() throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("contatos.xml"));
        List<Contato> lista = new ArrayList<>();

        String linha;
        Contato c = null;

        while ((linha = br.readLine()) != null) {
            linha = linha.trim();

            if (linha.startsWith("<contato>")) {
                c = new Contato();
            }
            if (linha.startsWith("<id>"))
                c.setId(Integer.parseInt(linha.replace("<id>","").replace("</id>","")));
            if (linha.startsWith("<nome>"))
                c.setNome(linha.replace("<nome>","").replace("</nome>",""));
            if (linha.startsWith("<email>"))
                c.setEmail(linha.replace("<email>","").replace("</email>",""));
            if (linha.startsWith("<telefone>"))
                c.setTelefone(linha.replace("<telefone>","").replace("</telefone>",""));
            if (linha.startsWith("<nascimento>")) {
                c.setNascimento(linha.replace("<nascimento>","").replace("</nascimento>",""));
                lista.add(c);
            }
        }

        br.close();
        return lista;
    }
}
