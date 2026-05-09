import java.util.Scanner;

//MiniProject
public class Main{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        int usernumber=0;
        int mynumber=(int)(Math.random()*100);

        do {
            System.out.println("Guess my number: ");
            usernumber=sc.nextInt();

            if(usernumber == mynumber){
                System.out.println("WOOOOHOOOOOO..... CORRECT NUMBER!!");
                break;
            }
            else if(usernumber > mynumber){
                System.out.println("Number gussed is too LARGE");
            }
            else{
                System.out.println("Number gussed is too small");
            }
        }while(usernumber>=0);
        System.out.print("My number was: ");
        System.out.println(mynumber);

    }
}

