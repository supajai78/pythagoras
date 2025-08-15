/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pythagoras;
import java.util.Scanner;
/**
 *
 * @author 344_10
 */
public class Pythagoras {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        calculate pytha = new calculate();
        present leo = new present();
        Scanner scan = new Scanner(System.in);
        
        try{
        System.out.print("Enter A side : ");
        pytha.setA(scan.nextDouble());
        System.out.print("Enter B side : ");
        pytha.setB(scan.nextDouble());
        }catch(Exception e ){
            System.out.println("Error : "+e.getMessage());
        }
        pytha.calArea();
        System.out.println(""+leo.presentArea(pytha));

    }

}
