package padroesestruturais.flyweight;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void deveRetornarClientes() {
        CentralAtendimento central = new CentralAtendimento();
        central.registrarCliente("Carlos", "Farmácia Popular", "00.111.222/0001-33");
        central.registrarCliente("Ana", "Farmácia Popular", "00.111.222/0001-33");
        central.registrarCliente("Marcos", "Farmácia Popular", "00.111.222/0001-33");
        central.registrarCliente("Julia", "Drogaria Saúde", "55.666.777/0001-99");

        List<String> saida = Arrays.asList(
                "Cliente{nome='Carlos', farmacia='Farmácia Popular', cnpj='00.111.222/0001-33'}",
                "Cliente{nome='Ana', farmacia='Farmácia Popular', cnpj='00.111.222/0001-33'}",
                "Cliente{nome='Marcos', farmacia='Farmácia Popular', cnpj='00.111.222/0001-33'}",
                "Cliente{nome='Julia', farmacia='Drogaria Saúde', cnpj='55.666.777/0001-99'}"
        );

        assertEquals(saida, central.obterClientes());
    }

    @Test
    void deveRetornarTotalFarmacias() {
        CentralAtendimento central = new CentralAtendimento();
        central.registrarCliente("Carlos", "Farmácia Popular", "00.111.222/0001-33");
        central.registrarCliente("Ana", "Farmácia Popular", "00.111.222/0001-33");
        central.registrarCliente("Marcos", "Farmácia Popular", "00.111.222/0001-33");
        central.registrarCliente("Julia", "Drogaria Saúde", "55.666.777/0001-99");

        assertEquals(2, FarmaciaFactory.getTotalFarmacias());
    }
}
