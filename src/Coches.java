import java.util.ArrayList;
import java.util.Scanner;

public class Coches {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> coches = new ArrayList<>();
        String marca;
        System.out.println("Introduce la marca: ");
        while (true) {
            marca = input.nextLine();
            if (marca.isEmpty()){
                break;
        }
            coches.add(marca);
    }
}
