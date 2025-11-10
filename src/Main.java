public class Main {


    public static void main(String[] args) {
        Methods m = new Methods();
        SLR_B0_B1 slr = new SLR_B0_B1();
        System.out.println(" ");
        System.out.println("Jeaustin Avik Perez Camacho ");
        System.out.println(" ");


        System.out.println("B0 = " + slr.beta0());
        System.out.println("B1 = " + slr.beta1());
        System.out.println(" ");
        slr.yHat();
    }
}