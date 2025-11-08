import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
   Scanner sc= new Scanner(System.in);
   System.out.println("entrez le nombre d\'unites consommees :");
   int n=sc.nextInt();
   double total=0;

   if(n<=100){
     total=n*0.8;
//     System.out.println(" Le montat consommer est :"+total);
   }else if (n>101 && n<=300){
       total= 100 *0.8 +((n-100)*1.2) ;
//       System.out.println(" Le montat consommer est :"+total);
   }else {
       total = 100 * 0.8 + 200 * 1.2 + (n - 300) * 1.5;
//       System.out.println(" Le montat consommer est :"+total);
   }
        double taxe = total*0.10;
        double facture = total + taxe;
        System.out.println("----- فاتورتك -----");
        System.out.println("عدد الوحدات: " + n);
        System.out.println("الإجمالي قبل الضريبة: " + total);
        System.out.println("الضريبة (5%): " + taxe);
        System.out.println("المبلغ الواجب دفعه: " + facture);
// game robotic

//        Scanner sc1= new Scanner(System.in);
//        System.out.println("entre how many times wanna play  :");
//        int num=sc1.nextInt();
//        int x=0,y=0;
//        String command="";
//        for(int i=1;i<=num;i++){
//            System.out.println("To start playing write up or down or left or right ");
//            System.out.println("when you finish write stop");
//            String input=sc1.next();
//            String [] command=input.split(",");
//
//        }

        
        // scenario 2 robotic game
        Scanner sc1= new Scanner(System.in);
        int x=0,y=0;
        String command="";
        System.out.println("entre up,down,left,right to star playing");
        System.out.println("entre stop to game over");
        while(true){
            System.out.println("commande :");
            command=sc1.nextLine().toLowerCase();
            if(command.equals("stop")){
                break;
            }
            switch (command){
                case "up":
                    y+=1;
                    break;
                    case "down":
                        y-=1;
                        break;
                        case "left":
                            x-=1;
                            break;
                            case "right":
                                x+=1;
                                break;
                default:
  System.out.println("أمر غير معروف! يرجى إدخال UP/DOWN/LEFT/RIGHT فقط.");

            }
        }
        System.out.println("\n Final result:");
        System.out.println("Final position of robut is ("+x+","+y+")");
        if(x==0 && y==0){
            System.out.println("Robut back to start position :");
        }else{
            System.out.println("Robut doesn't back to start position :");
        }
        
        

//      Scenario 3   Plan de Répartition dans une Salle de Classe
        Scanner sc3= new Scanner(System.in);
        System.out.println("entrez le nombre des Etudients:");
        int nmEtudient = sc3.nextInt();
        System.out.println("entrez le nombre de bancs :");
        int nmTables = sc3.nextInt();

        int maxCapacity = nmTables * 2;
        System.out.println("---------- Repartition des etudiants-------- :");
        if(nmEtudient<=0 || nmTables<=0) {
            System.out.println("error : le nombre d'étudiants ou de bancs doit être positif !");

        }else{
            int student =1;

            for(int i=1;i<=nmTables;i++){
               System.out.print("Banc "+i+" :");
               if(student <=nmEtudient ){
                   System.out.print("Student "+student+" :");
                   student ++;
               }
               if(student <=nmEtudient){
                   System.out.print(", Student "+student+" :");
                   student ++;
               }
               System.out.println();
            }
               if(student <=nmEtudient){
                   for(int i =student;i<=nmEtudient; i++){
       System.out.println("Student "+i+" ne trouve pas de place.");
                   }
               }
        }


        sc.close();
    }
}

