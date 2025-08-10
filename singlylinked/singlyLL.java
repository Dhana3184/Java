package singlylinked;

public class singlyLL {
	Node head=null;
	//insert in beginning
	void inBegin(int data) {
		Node newNode=new Node(data);
		newNode.next=head;
		head=newNode;
	}
	void bubbleSort() {
		if(head==null) {
			return;
		}
		Node current=head;
		boolean flag=true;
		while(flag) {
			flag=false;
			while(current.next!=null) {
				if(current.data>current.next.data) {
					int temp=current.data;
					current.data=current.next.data;
					current.next.data=temp;
					flag=true;
				}
				current=current.next;
			}
			current=head;
		}
	}
	//print element
	void display() {
		if(head==null) {
			System.out.println("Empty Linked list");
			return; //goes out of the method
		}
		Node current=head;
		while(current.next!=null) {
			System.out.print(current.data+" --> ");
			current=current.next;
		}
		System.out.println(current.data);
	}
	void end(int data) {
		Node newNode=new Node(data);
		if(head==null) {
			head=newNode;
			return;
		}
		Node current=head;
		while(current.next!=null) {
			current=current.next;
		}
		current.next=newNode;
	}
	void atPosition(int data,int posi) {
		Node newNode=new Node(data);
		if(head==null || posi==0) {
			if(posi==0) {
				inBegin(data);
				return;
			}
			System.out.println("Index out of bound");
			return;
		}
		Node current=head;
		int cp=1;
		while(current!=null) {
			if(cp==posi) {
				newNode.next=current.next;
				current.next=newNode;
				return;
			}
			current=current.next;
			cp++;
		}
		System.out.println("Index out of bound");
	}
	void delpos(int data,int pos) {
        if(head==null) {
            System.out.println("Can't delete.linked list is empty");
            return;
        }
        Node current=head;
        int cp=1;
        while(current!=null) {
            if(cp==pos) {
                current.next=current.next.next;
                return;
            }
            current=current.next;
            cp++;
        }
        System.out.println("Index out of bound");
    }
	void delVal(int val) {
		if(head==null) {
			System.out.println("LL is empty can't delete");
			return;
		}
		if(head.data==val) {
			head=head.next;
			return;
		}
		Node current=head;
		while(current.next!=null && current.next.data!=val) {
			current=current.next;
		}
		if(current.next!=null && current.next.data==val) {
			current.next=current.next.next;
			return;
		}
		System.out.println(val+" not found");
	}
	void size() {
		Node current=head;
		int count=0;
		while(current!=null) {
			count++;
			current=current.next;
		}
		System.out.println(count);
	}
	void search(int data) {
		Node current=head;
		if(head==null) {
			System.out.println("LL is empty");
			return;
		}
		int count=0;
		while(current!=null) {
			if(current.data==data) {
				System.out.println(data+" found at index "+count);
				return;
			}
			count++;
			current=current.next;
		}
		System.out.println(data+" not found in LL");
	}


}
