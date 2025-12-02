package padroesestruturais.flyweight;

import java.util.HashMap;
import java.util.Map;

public class FarmaciaFactory {

    private static Map<String, Farmacia> farmacias = new HashMap<>();

    public static Farmacia getFarmacia(String nome, String cnpj) {
        Farmacia farmacia = farmacias.get(nome);
        if (farmacia == null) {
            farmacia = new Farmacia(nome, cnpj);
            farmacias.put(nome, farmacia);
        }
        return farmacia;
    }

    public static int getTotalFarmacias() {
        return farmacias.size();
    }
}
