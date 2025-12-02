package padroesestruturais.flyweight;

import java.util.ArrayList;
import java.util.List;

public class CentralAtendimento {

    private List<Cliente> clientes = new ArrayList<>();

    public void registrarCliente(String nomeCliente, String nomeFarmacia, String cnpj) {
        Farmacia farmacia = FarmaciaFactory.getFarmacia(nomeFarmacia, cnpj);
        Cliente cliente = new Cliente(nomeCliente, farmacia);
        clientes.add(cliente);
    }

    public List<String> obterClientes() {
        List<String> saida = new ArrayList<String>();
        for (Cliente cliente : this.clientes) {
            saida.add(cliente.obterCliente());
        }
        return saida;
    }
}
