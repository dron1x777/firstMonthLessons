import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
    }
    public static int[] abs(boolean ... thing){
        Random r = new Random();
        int[] a =  new int[thing.length];
        for(int i = 0; i < thing.length; i++){
            if(thing[i]==true){
                int randomNum=r.nextInt(10);
                if(randomNum%2==0){
                    a[i]=randomNum;
                }
            } else {
                int randomNum=r.nextInt(10);
                if(randomNum%3==0){
                    a[i]=randomNum;
                }
            }
        }
        for(int i = 0; i < a.length; i++){
            int min =a[0];
            if(a[i]>min){}
        }

    }
}

