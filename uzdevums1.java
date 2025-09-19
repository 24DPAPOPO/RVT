import java.util.Scanner;

public class uzdevums1 {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
                System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.println("Enter your age: ");
        int daudzums = scanner.nextInt();

        System.out.println("You have kids?: ");
        boolean kids = scanner.nextBoolean();

        System.out.println("Name: " + name + ", Age: " + daudzums + ", Kids: " + kids);
        
        System.out.println("You have kids?: ");
        double cena = scanner.nextDouble();

        System.out.println("Total price:" + daudzums * cena);
    }
}