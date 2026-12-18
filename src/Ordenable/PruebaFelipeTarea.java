package Ordenable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PruebaFelipeTarea {
    public static void main(String[] args) {
        FelipeTarea tarea1 =new FelipeTarea(3,1,10);
        FelipeTarea tarea2 =new FelipeTarea(3,1,10);
        FelipeTarea tarea3 =new FelipeTarea(3,1,10);
        List<FelipeTarea> tareas = new ArrayList<>();
        tareas.add(tarea1);
        tareas.add(tarea2);
        tareas.add(tarea3);
        Collections.sort(tareas);
        for(FelipeTarea tarea:tareas){
            System.out.println(tarea);
        }
    }
}
