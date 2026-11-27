import java.util.ArrayList;
import java.util.List;

public class Votos_del_consejo_escolar {
    public static void main(String[] args) {
        List<String> votos = new ArrayList<>(List.of("Laura", "pablo", " LAURA", "Iván", "Pablo ", "laura", "iván", "Nerea", "pablo", "Laura"));
        List<String> candidatos = new ArrayList<>();
        List<Integer> resultados = new ArrayList<>();
        for (int i = 0; i < votos.size(); i++) {
            votos.set(i, votos.get(i).trim().toLowerCase());

            if (!candidatos.contains(votos.get(i))) {
                candidatos.add(votos.get(i));

            }

        }
        System.out.println(candidatos);

    }
}
