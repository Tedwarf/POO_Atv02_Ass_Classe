public class Livro {
    private String titulo;
    private String autor;
    private int isbn;
    private boolean emprestado;

    public String getTitulo() {return titulo;}
    public void setTitulo(String titulo) {this.titulo = titulo;}
    public String getAutor() {return autor;}
    public void setAutor(String autor) {this.autor = autor;}
    public int getIsbn() {return isbn;}
    public void setIsbn(int isbn) {this.isbn = isbn;}
    public boolean getEmprestado(){return emprestado;}
    public void setEmprestado(boolean emprestado){this.emprestado = emprestado;}

    void marcarComoEmprestado(){
        setEmprestado(true);
    }

    void marcarComoDisponivel(){
        setEmprestado(false);
    }

    void isEmprestado(){
        if(getEmprestado()==true) System.out.println("Indisponivel");
        else System.out.println("Disponivel");
    }

    void exibirInformacoes(){
        System.out.print("Livro: "+getTitulo());
        System.out.print(" | Autor: "+getAutor());
        System.out.println(" | Isbn:"+getIsbn());
    }

}
