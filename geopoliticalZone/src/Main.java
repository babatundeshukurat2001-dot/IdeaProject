
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        GeopoliticalZoneFinder finder = new GeopoliticalZoneFinder();

        System.out.println("Welcome to Nigeria Geo-Political Zone Finder");

        System.out.print("Enter your state: ");
        String state = scanner.nextLine();

        GeopoliticalZone result = finder.findZone(state);

        if (result != null) {

            System.out.println(
                    state + " belongs to " + result
            );

        } else {

            System.out.println("Invalid state entered!");
        }
        
    }
}
