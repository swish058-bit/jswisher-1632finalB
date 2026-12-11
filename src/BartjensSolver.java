import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class BartjensSolver {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter filename: ");
        String fileName = keyboard.nextLine();

        try {

            Scanner input = new Scanner(new File(fileName));

            while (input.hasNextLine()) {

                String line = input.nextLine().trim();

                if (line.equals("=")) {
                    break;
                }

                System.out.println(line);
            }

            input.close();

        } catch (FileNotFoundException e) {

            System.out.println("File not found.");
        }
    }
}