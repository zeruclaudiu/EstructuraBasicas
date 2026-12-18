package Ordenable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PruebaCoche {
    public static void main(String[] args) {
        Coche uno= new Coche("Seat","Ibiza",5, 2015);
        Coche dos= new Coche("Renault","Clio",5,2047);
        Coche tres= new Coche("BMW","S3",5,2020);
        List<Coche> coches= new ArrayList<>();
        coches.add(uno);
        coches.add(dos);
        coches.add(tres);

        Collections.sort(coches);


        for(Coche c:coches){
            System.out.print(c.getMarca()+" ");
            System.out.print(c.getModelo()+" ");
            System.out.print(c.getCantidad()+" ");
            System.out.println(c.getYear()+" ");
        }
    }
}
