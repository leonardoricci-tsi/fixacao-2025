package app;

public class Filme {
    private long id;
    private String titulo;
    private Genero genero;    // Classe utilizando atributos de outra classe(tracejado)

    public void setId( long id){  // this se refere ao membro do obj
        this.id = id;
    }

    public long getId(){
        return this.id;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public String getTitulo(){
        return this.titulo;
    }

    public void setGenero(Genero genero){
        this.genero = genero;
    }

    public Genero getGenero(){
        return this.genero;
    }

    public Filme(long Id, String titulo, Genero genero){
        this.setId(id);
        this.setTitulo(titulo);
        this.setGenero(genero);
    }

    public Filme() {};


    @Override
    public String toString(){
        return this.titulo + "(" + this.getGenero().getNome() + ")";
    }

}

