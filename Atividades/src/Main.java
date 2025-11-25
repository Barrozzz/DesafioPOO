public class Main {
    public static void main(String[] args) throws Exception {

        ListaContatos lista = new ListaContatos();

        Contato c1 = new Contato();
        c1.setId(1);
        c1.setNome("Enzo");
        c1.setEmail("enzin@email.com");
        c1.setTelefone("111111111");
        c1.setNascimento("2006-03-17");
        lista.add(c1);

        Contato c2 = new Contato();
        c2.setId(2);
        c2.setNome("Cris");
        c2.setEmail("cris@email.com");
        c2.setTelefone("222222222");
        c2.setNascimento("1980-04-27");
        lista.add(c2);

        ContatoCSV.gravar(lista.getLista());
        ContatoJSON.gravar(lista.getLista());
        ContatoXML.gravar(lista.getLista());
        ContatoTOON.gravar(lista.getLista());

        for (Contato c : ContatoCSV.ler()) {
            System.out.println(c);
        }
    }
}
