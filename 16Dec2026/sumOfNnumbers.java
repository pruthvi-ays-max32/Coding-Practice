import java.util.Scanner;

class sumOfNnumbers {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the last number for sum : ");
    int num = sc.nextInt();
    int total = 0;
    for(int i=1; i<=num; i++){
      total += i;
    }

    System.out.println("Sum of " + num + " Numbers is " + total);
  }
}