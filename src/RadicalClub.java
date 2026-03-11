import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

public class RadicalClub {
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Queue<Integer> angka = new PriorityQueue<>();
        
        System.out.println("Masukkan Umur:");
        String input = sc.nextLine();
        String[] input1 = input.split(" ");

        for(int i = 0;i < input1.length;i++){
            String n = input1[i];
            int angka1 = Integer.parseInt(n);
            if(angka1 >= 28 && angka1 <= 118){
                angka.add(angka1);
            }
        }
        System.out.println("Yang lolos : " + angka);
        System.out.println("Yang tidak lolos : " + input);

        sc.close();;
    }
}