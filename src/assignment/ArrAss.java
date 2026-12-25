package assignment;

public class ArrAss {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
{
    System.out.println("====================================================================");
    int[] c = new int[arr.length];
    for (int i = 0; i < arr.length-1; i++) {
        c[i]=arr[i];
    }
    for (int i = 0; i < c.length; i++) {
        System.out.print(c[i] + " . ");
    }
    System.out.println("====================================================================");

}}}
