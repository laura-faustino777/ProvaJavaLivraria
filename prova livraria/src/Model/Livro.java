package Model;

public class Livro {

    public String titulo;
    public String autor;
    private double valorMulta;

    public Livro(String titulo, String autor, double valorMulta) {
        this.titulo = titulo;
        this.autor = autor;
        this.valorMulta = valorMulta;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public double getValorMulta() {
        return valorMulta;
    }

    public void setValorMulta(double valorMulta) {
        this.valorMulta = valorMulta;
    }
    public void exibirDetalhes(){

    }
    public void aplicarMultaExtra(){
        int diasAtraso * valorMulta = aplicarMultaExtra();
    }
}
