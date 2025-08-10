package singlylinked;

public class SllDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		singlyLL sll=new singlyLL();
		sll.display();
		sll.inBegin(25);
		sll.inBegin(5);
		sll.display();
		sll.end(30);
		sll.end(40);
		sll.display();
		sll.atPosition(58, 2);
		sll.display();
		sll.atPosition(55, 8);
		sll.atPosition(50, 0);
		sll.display();
		sll.delpos(30, 9);
		sll.delpos(40,5);
		sll.display();
		sll.delVal(30);
		sll.display();
		sll.delVal(55);
		sll.display();
		sll.bubbleSort();
		sll.display();
		sll.size();
		sll.search(58);
	}
 
}
