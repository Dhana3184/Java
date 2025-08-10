package doublyLL;
class DoubleNode {
	int data;
	DoubleNode prev;
	DoubleNode next;
}
class DoublyLinkedList extends DoubleNode{
	DoubleNode head;
	DoubleNode tail;
	void insertBegin(int data) {
		DoubleNode newNode=new DoubleNode();
		newNode.prev=null;
		newNode.data=data;
		newNode.next=null;
		if(head==null) {
			head=newNode;
			tail=newNode;
		}
		else {
			head.prev=newNode;
			newNode.next=head;
			head=newNode;
		}
	}
	void insertEnd(int data) {
		DoubleNode newNode=new DoubleNode();
		newNode.data=data;
		newNode.next=null;
		newNode.prev=null;
		if(head==null) {
			head=newNode;
			tail=newNode;
		}else {
			tail.next=newNode;
			newNode.prev=tail;
			tail=newNode;
		}
	}
	void insertpos(int data,int pos) {
		DoubleNode newNode=new DoubleNode();
		newNode.data=data;
		DoubleNode current=head;
		if(head==null || pos==0) {
			if(pos==0) {
				insertBegin(data);
				return;
			}
			System.out.println("Index out of bound");
			return;
		}
		int cp=1;
		while(current!=null) {
			if(cp==pos) {
				newNode.next=current.next;
				current.next.prev=newNode;
				current.next=newNode;
				newNode.prev=current;
				return;
			}
			cp++;
			current = current.next;
		}
		System.out.println("Index out of bound");
	}
	//another method
	void insertposi(int data,int pos) {
        DoubleNode newnode=new DoubleNode();
        newnode.data=data;
        newnode.next=null;
        newnode.prev=null;
        if(pos==0) {
            insertBegin(data);
        }else {
            DoubleNode temp=head;
            for(int i=1;i<=pos-1;i++) {
                temp=temp.next;
            }
            temp.next.prev=newnode;
            newnode.next=temp.next;
            temp.next=newnode;
            newnode.prev=temp;
            
        }
    }
	void deleteBegin() {
		DoubleNode current=head;
		if(head==null) {
			System.out.println("LL is empty");
		}
		else {
			current.next.prev=null;
			head=head.next;
		}
	}
	void revDisplay() {
		DoubleNode newNode=new DoubleNode();
		newNode=tail;
		while(newNode.prev!=null) {
			System.out.print(newNode.data+" --> ");
			newNode=newNode.prev;
		}
		System.out.println(newNode.data);
	}
	void display() {
		DoubleNode newNode=new DoubleNode();
		newNode=head;
		while(newNode.next!=null) {
			System.out.print(newNode.data+" --> ");
			newNode=newNode.next;
		}
		System.out.println(newNode.data);
	}
	void deleteEnd() {
		DoubleNode current=head;
		if(head==null) {
			System.out.println("LL is empty");
		}else {
			tail=tail.prev;
			tail.next.prev=null;
			tail.next=null;
		}
	}
	void search(int key) {
		DoubleNode temp=head;
		int pos=0;
		boolean found=false;
		while(temp!=null) {
			if(temp.data==key) {
				System.out.println("Element "+key+" found at position "+pos);
				found=true;
				break;
			}
			temp=temp.next;
			pos++;
		}
		if(!found) {
			System.out.println("Element "+key+ " not found in the list");
		}
	}
	void delPos(int pos) {
		DoubleNode current=head;
        DoubleNode prev=null;
		if(head==null) {
            System.out.println("Can't delete.linked list is empty");
            return;
        }
		else if(pos==0) {
			deleteBegin();
			return;
		}
		else {
			for(int i=1;i<=pos;i++) {
				prev=current;
				current=current.next;
				if(current.next==null) {
					deleteEnd();
					return;
				}
			}
			current.next.prev=prev;
			prev.next=current.next;
			current.next=null;
			current.prev=null;
		}
	}
}
class demo extends DoublyLinkedList {
	public static void main(String[] args) {
		demo d=new demo();
		d.insertBegin(1);
		d.insertBegin(2);
		d.insertBegin(3);
		d.display();
		d.insertEnd(4);
		d.display();
		d.revDisplay();
		d.insertpos(5,1);
		d.display();
		d.insertposi(6,2);
		d.display();
		d.deleteBegin();
		d.display();
		d.deleteEnd();
		d.display();
		d.delPos(0);
		d.display();
		d.search(9);
	}
}
