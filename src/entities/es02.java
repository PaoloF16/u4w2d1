package entities;

import java.util.Scanner;

public class es02 {
    public static final Scanner SCANNER = new Scanner(System.in);
    public void es02run(){
        System.out.println("Ciao, Insert first the km percorsed,");
        double km = SCANNER.nextDouble();
        System.out.println("Insert liters expended");
        double lt = SCANNER.nextDouble();
        double result = calcola(km,lt);
        System.out.println(String.format("The program have a calculated &f",result));

    }
    public double calcola(double km, double lt){
        return km/lt;
    }
}
