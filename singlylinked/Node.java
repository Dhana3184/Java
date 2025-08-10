package singlylinked;

class Node {
	int data;
	Node next;
	Node(int data){  //constructor(same name as class name)
		this.data=data; //this.data points the data in 4th line(instance variable)
		next=null;    //this keyword points the current class object
	}
}
