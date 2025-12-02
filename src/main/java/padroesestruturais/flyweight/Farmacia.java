package padroesestruturais.flyweight;

public class Farmacia {

    private String nome;
    private String uf;
    private String cnpj;

    public Farmacia(String nome, String uf) {
        this.nome = nome;
        this.uf = uf;
    }

    public String getNome() {
        return nome;
    }

    public String getUf() {
        return uf;
    }

    public String getCnpj() { return cnpj;
    }
}
