import java.util.Scanner;
public class task14 {
    public static void cycleSwap(int[] array){
        int last = array[array.length-1];
        for(int i = array.length-1; i>0; i--){
                 array[i] = array[i-1];
        }
        array[0] = last;
    }
    public static void cycleSwap(int[] array, int shift){



    }
    public static void main(String[] args){
        int[] a = {1,2,3,4,5};
        cycleSwap(a);
        for(int i = 0; i<a.length;i++) {
            System.out.print(a[i] + " ");
        }
    }
}