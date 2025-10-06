import java.util.Scanner;
public class Main {
    String dri = "";
    String trash = "";
    void main() {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter your political party [DRI]: ");
        dri = in.nextLine();
        if (dri.equals("D"))
        {
            System.out.println("You are a Democrat, so you get a Democratic Donkey!");
        } else if  (dri.equals("R"))
        {
            System.out.println("You are a Republican, so you get a Republican Elephant!");
        } else if (dri.equals("I")){
            System.out.println("You are an Independent, so you get an Independent Man!");
        } else
        {
            System.out.println("Invalid input! Please re-run the program.");
        }
    }
}
