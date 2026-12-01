import java.util.*;

public class Votos {
    public static void main(String[] args) {
        List<String> votos = new ArrayList<>(List.of("Laura", "pablo", " LAURA", "Iván", "Pablo ", "laura", "iván", "Nerea", "pablo", "Laura"));
        System.out.println(ganador(votos));            }
public static String ganador(List<String> votos) {
    String normaizado;
    int maxvotos = 0;
    String ganador = "";
    Map<String, Integer> votosConsejo = new HashMap<>();
    for (String voto : votos) {
        normaizado = voto.toLowerCase().trim();
        votosConsejo.put(normaizado, votosConsejo.getOrDefault(normaizado, 0) + 1);

    }
    for (Map.Entry<String, Integer> entry : votosConsejo.entrySet()) {
        if (entry.getValue() > maxvotos) {
            maxvotos = entry.getValue();
            ganador = entry.getKey().substring(0, 1).toUpperCase() + entry.getKey().substring(1);
        }
    }
    return ganador;
}


        }



