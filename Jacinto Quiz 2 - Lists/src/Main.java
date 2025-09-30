public class Main {
    public static void main(String[] args) {
        PlayerLinkedList playerLinkedList = new PlayerLinkedList();;
        playerLinkedList.addToFront(new Player(1,"Lebron", 67));
        playerLinkedList.addToFront(new Player(2,"BappaNada", 123));
        playerLinkedList.addToFront(new Player(3,"Kiko", 10));

        //remove first element
        playerLinkedList.removeFromFront();

        playerLinkedList.printList();

        System.out.println(playerLinkedList.getSize());
        //contains
        System.out.println(playerLinkedList.contains(new Player(3,"Kiko", 10)));

        //get index
        System.out.println(playerLinkedList.indexOf(new Player(1,"Lebron", 67)));
        System.out.println(playerLinkedList.indexOf(new Player(2,"BappaNada", 123)));
    }
}