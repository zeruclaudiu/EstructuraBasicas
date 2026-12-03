import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Botin {
    public static void main(String[] args) {
        int ladrones = 2;
        int[] billetes = {10, 20, 50, 100, 200, 500};
    }

public static Map<Integer, ArrayList<Integer>> repartir(int ladrones, int[] billetes){
            ArrayList<Integer> billetesLadron;
            Map<Integer, ArrayList<Integer>> botin = new HashMap<>();
            for (int i = 0; i < billetes.length; i++) {
                billetesLadron = botin.getOrDefault(i % ladrones, new ArrayList<>());
                billetesLadron.add(billetes[i]);
                botin.put(i % ladrones, billetesLadron);
            }
            return (botin);
        }
}

