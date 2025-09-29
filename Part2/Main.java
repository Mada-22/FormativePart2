import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        String Batsman;
        String Stadium;
        int RunsScored;

        System.out.println("The cricketer name: ");
        Batsman= sc.next();
        System.out.println("Enter the stadium: ");
        Stadium= sc.next();
        System.out.println("Enter the total runs scored by " + Batsman + " at " + Stadium);
        RunsScored= sc.nextInt();

        CricketRunsScored cricketRunsScored=new CricketRunsScored(Batsman,Stadium,RunsScored);
        cricketRunsScored.printReport();
    }
}