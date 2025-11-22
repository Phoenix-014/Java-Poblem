5import java.util.Scanner;
public class SquareStars {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number for square stars: ");
        int n = sc.nextInt();
        int arr[][] = new int[n][n];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        sc.close();
    }
}
