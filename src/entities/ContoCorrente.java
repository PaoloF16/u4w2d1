package entities;

import java.util.Scanner;

public class ContoCorrente {
    private String User;
    private int Saldo;
    private int movimentiConto;

    public ContoCorrente(String User,int Saldo){
        this.User = User;
        this.Saldo = Saldo;
        movimentiConto = 0;
    }
    public int prelievoConto(){
        System.out.println("How much do you want to extract");
        Scanner sc = new Scanner(System.in);
        int prelievo= sc.nextInt();
        return Saldo - prelievo;
    }
    public int showConto(){
        System.out.println("Your founds are : "+ Saldo);
    }
}
