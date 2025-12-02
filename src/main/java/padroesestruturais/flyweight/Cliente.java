package padroesestruturais.flyweight;

public class Cliente {

    private String nome;
    private Farmacia farmaciaPreferida;

    public Cliente(String nome, Farmacia farmaciaPreferida) {
        this.nome = nome;
        this.farmaciaPreferida = farmaciaPreferida;
    }

    public String obterCliente() {
        return "Cliente{" +
                "nome='" + this.nome + '\'' +
                ", farmacia='" + farmaciaPreferida.getNome() + '\'' +
                ", cnpj='" + farmaciaPreferida.getCnpj() + '\'' +
                '}';
    }
}
