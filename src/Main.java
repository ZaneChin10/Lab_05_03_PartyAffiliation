import java.util.Scanner;

public class Main
{
    public static void main()
    {
        String partyAffiliation;
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your party affiliation (D, R, I): ");
        partyAffiliation = in.nextLine();


            if (partyAffiliation.equals("D"))
            {
                System.out.println("Welcome to the Democratic Party, you get a Donkey!");
            }
            else if (partyAffiliation.equals("R"))
            {
                System.out.println("Welcome to the Republican Party, you get an Elephant!");
            }
            else if (partyAffiliation.equals("I"))
            {
                System.out.println("Welcome to the Independent, you get a Man!");
            }
            else // Other
            {
                System.out.println("You did not enter a (D, R, I), you get Other!");
            }
    }
}
