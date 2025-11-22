//take an array input from user then search for the given element then print the index

import java.util.*;
public class arr2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size = sc.nextInt();
        int array[] = new int[size];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < size; i++) {

            array[i] = sc.nextInt();
        }
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println("");
        System.out.println("Enter the element to be searched: ");
        int x = sc.nextInt();
        for(int i = 0; i < size; i++){
            if(x == array[i]){
                System.out.println(x + " is found "+i);
                break;
            }
        }

    }
}
