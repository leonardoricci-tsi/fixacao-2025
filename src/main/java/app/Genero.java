package app; // Como a propriedade é privada, tenho que acessar por meio de um dominio público, por isso get e set

public class Genero{
    private long id;
    private String nome;


    public void setId(long id){
        if (id < 1) {
            throw ne IllegalArgumentException("Id inválido");
        }
        this.id = id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getId() {
        return this.id;
    }

    public void setNome( String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public Genero(long id,String nome) {   
        this.setId(id); 
        this.setNome(nome);
    }

    public Genero() {}
}