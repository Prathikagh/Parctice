import java.util.Scanner;

public class program31 {
  public static void checkAdult(int age){
      if(age>=0){
          System.out.println("Adult");
      }
  }
  public static void main(String[]args){
      Scanner sc = new Scanner(System.in);
      int age = sc.nextInt();
      checkAdult(age);
      System.out.println("Progerm end");
  }
}
