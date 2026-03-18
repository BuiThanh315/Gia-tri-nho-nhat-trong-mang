import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class GiaTriNhoNhat {
    public static void main(String[] args){
        int size;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập độ dài mảng: ");
        size = scanner.nextInt();

        Set<Integer> set = new HashSet<>();
        Random number = new Random();
        while (set.size() < size){
            set.add(number.nextInt(100));
        }

        int index = 0;
        int numberArr[] = new int[size];
        for (Integer x : set){
            numberArr[index] = x;
            index++;
        }
        System.out.print("Các phần tử trong mảng: ");
        for (int i = 0; i < numberArr.length; i++){
            System.out.print(numberArr[i] + " ");
        }
        System.out.println();
        System.out.println("---------------------------");

        int min = numberArr[0];
        for (int i = 1; i < numberArr.length; i++){
            if (min > numberArr[i]){
                min = numberArr[i];
            }
        }
        System.out.println("Phần tử nhỏ nhất trong mảng là: " + min);
    }
}
