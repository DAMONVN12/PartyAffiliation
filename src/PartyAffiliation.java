
import java.util.Scanner;

public class PartyAffiliation {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Select your party affiliation:");
        System.out.println("D = Democrat");
        System.out.println("R = Republican");
        System.out.println("I = Independent");
        System.out.print("Enter your choice: ");

        String choice = in.nextLine().trim().toUpperCase();

        switch (choice) {
            case "D":
                System.out.println("You get a Democratic Donkey.");
                break;
            case "R":
                System.out.println("You get a Republican Elephant.");
                break;
            case "I":
                System.out.println("You get an Independent Person.");
                break;
            default:
                System.out.println("You get an Other.");
                break;
        }

        in.close();
    }
}

