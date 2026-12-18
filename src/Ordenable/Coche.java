package Ordenable;

public class Coche implements Comparable<Coche>  {
    private String marca;
    private String modelo;
    private int cantidad;
    private int year;


    @Override
    public int compareTo(Coche otro) {
        if (this.cantidad == otro.cantidad) {
            return this.year - otro.year;
        }
        return this.cantidad - otro.cantidad;
    }



    public Coche(String marca, String modelo, int cantidad, int year) {
        this.marca = marca;
        this.modelo = modelo;
        this.cantidad = cantidad;
        this.year = year;

    }
    public Coche(int year) {
        this.year = year;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }


    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
