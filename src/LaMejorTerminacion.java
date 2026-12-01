import java.util.HashMap;
import java.util.Map;

public class LaMejorTerminacion {
    public static void main(String[] args) {
        String[] boletos = {"00004", "03847", "39804"};
        System.out.println(terminaciones(boletos));
    }

       public static Map<Character, Integer> terminaciones (String[] boletos){
            Map<Character, Integer> terminaciones = new HashMap<Character, Integer>();
            for (int i = 0; i<boletos.length;i++) {
                terminaciones.put(boletos[i].charAt(4),
                        terminaciones.getOrDefault(boletos[i].charAt(4),
                                0) + 1);
            }
            return terminaciones;

        }

    }

