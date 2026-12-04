import java.util.HashMap;
import java.util.Map;

public class Pendientes {
    public static void main(String[] args) {
        int [] pendientes={7, 7, 7, 5, 5, 9, 8, 8, 8};
        int contador = 0;
        System.out.println(parejasDePendientes(pendientes));
            }
public static int parejasDePendientes(int[] pendientes){
    Map<Integer, Integer> mapa = new HashMap<>();
    int contador = 0;
    for (int i = 0; i < pendientes.length; i++){
        mapa.put(pendientes[i], mapa.getOrDefault(pendientes[i],0)+1);

    }
    for (Integer value: mapa.values()){
        contador+=value/2;
    }
    return contador;
}

        }


