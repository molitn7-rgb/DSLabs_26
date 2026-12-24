package SingleLinkedList;

public class Main {
        public static void main(String[] args) {
            SLL<String> list=new SLL<String>();

            list.addFirst("Zahraa");
            list.addFirst("ZAHRAA");
            list.addFirst("Zahraa");
            System.out.println("************************************************************************");
            list.removeFirst();
            list.display();




        }

    }


