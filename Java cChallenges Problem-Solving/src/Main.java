import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//     Scanner sc= new Scanner(System.in);
//     System.out.println("Enter l'unite :");
//     int unite= sc.nextInt();
//     double total=0;
//     if(unite<=100){
//         total= unite *  0.8;
//     }else if(unite <=300){
//        total = (100 * 0.8)+ ((unite -100) *1.2);
//     }else {
//         total=(100 * 0.8) +(200 * 1.2)+ ((unite -300) *1.5);
//     }
//     double tax = total * 0.10;
//     double facture = total + tax;
//     System.out.println("Facture avant taxe : "+total + "DH");
//     System.out.println("Taxe (10%) : "+tax + "DH");
//     System.out.println("Facture totale  : "+facture + "DH");

        // challenge 2  robotic
       // Scanner robot = new Scanner(System.in);
        Scanner times = new Scanner(System.in);

        int x = 0, y = 0;
        System.out.println("Welcome to robotic game how many times do you want to play ");
        int n = times.nextInt();
        String[] numb = new String[n];
        System.out.println("play game by clicking up ,down,right,left :");
        String game = robot.nextLine();
        String[] games = game.split(",");
        for (int i = 0; i < n; i++) {
            String move = games[i].trim().toLowerCase();
            switch (move) {
                case "down":
                    y -= 1;
                    break;
                case "right":
                    x += 1;
                    break;
                case "left":
                    x -= 1;
                    break;
                case "up":
                    y += 1;
                    break;
                default:
                    System.out.println("Invalid input");
            }
    }
        System.out.println(" Final position x : " + x + "y : " + y);
        if (x == 0 && y == 0) {
            System.out.println(" Back to  Starting point:");
        } else {
            System.out.println("Did not BAck to Starting point");
        }
 robot.close();
    }
}


