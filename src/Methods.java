public class Methods {

    Data_Set ds = new Data_Set();

    public int n (){
        int n;
        n = ds.getX().length;
        if (ds.getX().length != ds.getY().length){

            System.out.println("Los arreglos son diferentes");

        }
        return n;

    }

    public  double sumX() {
        double suma = 0;
        for (int i = 0; i < ds.getX().length; i++) {

            suma += ds.getX()[i];
        }
        return suma;
    }

    public double sumY() {
        double suma = 0;

        for (int i = 0; i < ds.getY().length; i++) {

            suma += ds.getY()[i];
        }
        return suma;
    }

    public  double sumXY() {
        double sumaxy = 0;


        for (int i = 0; i < ds.getX().length; i++) {

            sumaxy += ds.getX()[i] * ds.getY()[i];

        }

        return sumaxy;
    }

    public  double sumXcuadrada() {
        double xCuad = 0;

        for (int i = 0; i < ds.getX().length; i++)

            xCuad += Math.pow(ds.getX()[i], 2);

        return xCuad;
    }

    public  double sumXalCuadrado() {
        double sumXcuad;
        double sumx = 0;

        for (int i = 0; i < ds.getX().length; i++) {

            sumx += ds.getX()[i];
        }
        sumXcuad = Math.pow(sumx, 2);
        return sumXcuad;
    }
}
