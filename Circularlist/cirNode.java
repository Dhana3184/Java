package Circularlist;
class cirNode {
	int data;
	cirNode next;
}
class code extends cirNode{
	cirNode head=null;
	
	void insertBegin(int data) {
		cirNode newnode=new cirNode();
		newnode.data=data;
		newnode.next=null;
		if(head==null) {
			head=newnode;
			newnode.next=head;
		}else {
			cirNode current=head;
			while(current.next!=head) {
				current=current.next;
			}
			current.next=newnode;
			newnode.next=head;
			head=newnode;
			}
		}
		
		void insertEnd(int data) {
			cirNode newnode=new cirNode();
			newnode.data=data;
			newnode.next=null;
			if(head==null) {
				head=newnode;
				newnode.next=head;
			}else {
				cirNode current=head;
				while(current!=head) {
					current=current.next;
				}
				newnode.next=head;
				current.next=newnode;
			}
		}

		void display() {
			cirNode current=head;
			while(current.next!=head) {
				System.out.print(current.data+" --> ");
				current=current.next;
			}
			System.out.println(current.data);
		}
		void insertPos(int data,int pos) {
			cirNode newnode=new cirNode();
			newnode.data=data;
			cirNode current=head;
			if(head==null || pos==0) {
				if(pos==0) {
					insertBegin(data);
					return;
				}
				System.out.println("Index out of bound");
				return;
			}
			int cp=1;
			while(current.next!=head) {
				if(cp==pos) {
					newnode.next=current.next;
					current.next=newnode;
					return;
				}
				cp++;
				current = current.next;
			}
	}
		void delBegin() {
			if(head==null) {
				System.out.println("LL is empty");
			}
			cirNode current=head;
			while(current.next!=head) {
				current=current.next;
			}
			head=head.next;
			current.next=head;
		}
		void delEnd() {
			cirNode current=head;
			while(current.next.next!=head) {
				current=current.next;
			}
			current.next=head;	
		}
}
class CSNode{
	public static void main(String[] args) {
		code cs=new code();
		cs.insertBegin(1);
		cs.insertBegin(2);
		cs.display();
		cs.insertPos(3, 1);
		cs.display();
		cs.delBegin();
		cs.display();
		cs.delEnd();
		cs.display();
	}
}
