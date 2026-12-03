import java.io.*;
import java.util.*;
public class Anagrams {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        System.out.println("Introduce el tamaño mínimo del grupo:");
        int minGroupSize = input.nextInt();
        System.out.println(anagrams(minGroupSize));
    }
    public static String anagrams(int minGroupSize) throws IOException{
        BufferedReader reader = new BufferedReader(new FileReader("resources/spanish-dict.txt"));
        String palabra, anagrama;
        String resultado = "";
        Map<String, ArrayList<String>> mapa = new HashMap<>();
        while ((palabra = reader.readLine())!=null) {
            //Trabajar con line
            anagrama=alphabetize(palabra);
            ArrayList<String> lista = mapa.getOrDefault(anagrama, new ArrayList<>());
            lista.add(palabra);
            mapa.put(anagrama, lista);
        }
        reader.close();

        for (List<String> lista : mapa.values()){
            if (lista.size() >= minGroupSize){
                resultado += lista.size() + ": "+ lista + "\n";
            }
        }
        return resultado;
    }

    private static String alphabetize(String s) {
        char[] a = s.toCharArray();
        Arrays.sort(a);
        return new String(a);
    }

}
