package CirculyLinkedList;

public class Main {
    public static void main(String[] args) {
        CLL<Integer> clist=new CLL<Integer>();
        clist.addFirst(12);
        clist.addFirst(13);
        clist.addLast(14);
        clist.addLast(15);
        clist.addLast(16);
        clist.addLast(17);
        System.out.println("******************************************");
        clist.removeFirst();
        clist.removeLast();
        System.out.println("******************************************");
        System.out.println(clist.getLast());
        System.out.println("******************************************");
        clist.display();
        clist.rotate();
        clist.display();

    }
}
