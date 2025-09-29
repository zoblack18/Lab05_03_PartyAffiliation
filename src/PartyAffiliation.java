import java.util.Scanner;

public class PartyAffiliation
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        String party = "";

        System.out.print("Enter your party affiliation: (D) Democrat, (R) Republican, (I) Independent: ");
        party = in.nextLine().toUpperCase(); // D or R or I

        if(party.equals("R"))
        {
            System.out.println("You chose Republican and you get an elephant.");
        }
        else if(party.equals("D"))
        {
            System.out.println("You chose Democrat and you get a donkey.");
        }
        else if(party.equals("I"))
        {
            System.out.println("You chose Independent and you get a person.");
        }
        else
        {
            System.out.println("I don't know what party " + party + " is.");
            System.out.println("Exiting...");
            System.exit(0);
        }

    }
}