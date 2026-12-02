package buttonswtich;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ButtonSwitch button = new ButtonSwitch();

        System.out.println("===== BUTTON SWITCH =====");
        System.out.println("Press ENTER to switch.");
        System.out.println("Type exit to stop.");

        while (true) {

            String choice = input.nextLine();

            if (choice.equalsIgnoreCase("exit")) {
                break;
            }

            button.pressButton();
        }

    }
}