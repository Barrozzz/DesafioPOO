import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ContatoJSON {

    public static void gravar(List<Contato> lista) throws IOException {
        FileWriter arq = new FileWriter("contatos.json");
        PrintWriter gravarArq = new PrintWriter(arq);

        gravarArq.println("[");

        for (int i = 0; i < lista.size(); i++) {
            Contato c = lista.get(i);

            gravarArq.println("  {");
            gravarArq.println("    \"id\": " + c.getId() + ",");
            gravarArq.println("    \"nome\": \"" + c.getNome() + "\",");
            gravarArq.println("    \"email\": \"" + c.getEmail() + "\",");
            gravarArq.println("    \"telefone\": \"" + c.getTelefone() + "\",");
            gravarArq.println("    \"nascimento\": \"" + c.getNascimento() + "\"");
            if (i == lista.size() - 1) {
                gravarArq.println("  }");
            } else {
                gravarArq.println("  },");
            }
        }

        gravarArq.println("]");
        arq.close();
    }

    public static List<Contato> ler() throws IOException {
        List<Contato> lista = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader("contatos.json"));
        String linha;

        int id = 0;
        String nome="", email="", telefone="", nascimento="";

        while ((linha = br.readLine()) != null) {
            linha = linha.trim();

            if (linha.startsWith("\"id\"")) id = Integer.parseInt(linha.replaceAll("\\D+",""));
            if (linha.startsWith("\"nome\"")) nome = linha.split(":")[1].replace("\"","").replace(",","").trim();
            if (linha.startsWith("\"email\"")) email = linha.split(":")[1].replace("\"","").replace(",","").trim();
            if (linha.startsWith("\"telefone\"")) telefone = linha.split(":")[1].replace("\"","").replace(",","").trim();
            if (linha.startsWith("\"nascimento\"")) {
                nascimento = linha.split(":")[1].replace("\"","").replace(",","").trim();

                Contato c = new Contato();
                c.setId(id);
                c.setNome(nome);
                c.setEmail(email);
                c.setTelefone(telefone);
                c.setNascimento(nascimento);

                lista.add(c);
            }
        }

        br.close();
        return lista;
    }
}
