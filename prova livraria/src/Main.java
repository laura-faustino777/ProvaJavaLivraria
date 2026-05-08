import Model.Emprestimo;
import Model.Livro;
import Model.Usuario;

public class Main {
    public static void main(String[] args) {

        Usuario usuario = new Usuario("liz", "liz_nvm@gmail.com","40028922");

        Livro livro = new Livro("xquest", "luc", 10);

        System.out.println(usuario.getNome() + "   " + usuario.getEmail()  + "   " + usuario.getContato());
        System.out.println(livro.getTitulo() + "  " + livro.getAutor() + "   " + livro.getValorMulta());
    }

}