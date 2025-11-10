public class SLR_B0_B1 {

    Methods m = new Methods();
    Data_Set ds = new Data_Set();

    double b0, b1;


    public double beta0() {
        b0 = ((m.sumXcuadrada() * m.sumY() - m.sumX() * m.sumXY()) / (m.n() * m.sumXcuadrada() - m.sumXalCuadrado()));

        return b0;
    }

    public double beta1() {

        b1 = ((m.n() * m.sumXY() - m.sumX() * m.sumY()) / (m.n() * m.sumXcuadrada() - m.sumXalCuadrado()));

        return b1;
    }

    public void yHat() {
        double predict = 0;

        for ( int i=0; i<ds.getZ().length; i++){
            predict += b0 + b1 * ds.getZ()[i];
            System.out.println("Prediccion " + "x = " + ds.getZ()[i] + " : " + predict);
        }

    }

}
