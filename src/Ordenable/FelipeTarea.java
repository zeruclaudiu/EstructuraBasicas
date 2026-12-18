package Ordenable;

public class FelipeTarea {
    private int cantidadTarea;
    private int prioridad;
    private int duracion;

    @Override
    public int compareTo(Coche otro) {
        if (this.prioridad == otro.prioridad) {
            return this.year - otro.year;
        }
        return this.cantidad - otro.cantidad;
    }




    public FelipeTarea(int cantidadTarea, int prioridad, int duracion) {
        this.cantidadTarea = cantidadTarea;
        this.prioridad = prioridad;
        this.duracion = duracion;

    }

    public int getCantidadTarea() {
        return cantidadTarea;
    }

    public void setCantidadTarea(int cantidadTarea) {
        this.cantidadTarea = cantidadTarea;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }


}
