    package Array;

    import java.util.Scanner;

    public class Arrayss {
    Scanner in = new Scanner(System.in);


    public void traversal(int[] a) {
        for (int i = 0; i < a.length; i++)
            System.out.println("index " + i + ": " + a[i]);
    }

    public void Revtraversall(int[] a) {
        for (int i = a.length - 1; i >= 0; i--)
            System.out.println("index " + i + ": " + a[i]);
    }

    public void input(int[] a) {
        for (int i = 0; i < a.length; i++) {
            a[i] = in.nextInt();
        }
    public int update(int[] number,int index,int newValue){
            number[index]=newValue;
            return;
        }
    public void del(int[]array ,int index){
            array[index]=0;
        }
        public int LinearSearch(int []a,int savelue){
            for (int i = 0; i < a.length; i++) {
                if (savelue==a[i])
                    return i;}
            return -1;
        }
    }

    public int binarySearch(int [a],int fvalue,int lvalue, int svalue){
        while (fvalue<=lvalue){
            int mid = (fvalue+lvalue)/2;
            if (svalue==a[mid])
        }
        }

        public void shift_delete(int a[],int index){
            for (int i = index; i < a.length-1; i++) {
                a[i]=i+1;
                a[a.length-1]=Integer.MAX_VALUE;
            }

        }
}


