import java.util.Scanner;

public class program29 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        checkMuliple(num);
    }
    public static void checkMuliple(int num){
        if(num%5==0)
        System.out.println("program end");
    }

}
