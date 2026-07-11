import java.util.Scanner;

public class program30 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        checknumbermuliplefive(num);
    }
    public static void checknumbermuliplefive(int num){
        if(num % 5 == 0){
            System.out.println("hot");
        }
        System.out.println("progerm end");
    }
}
