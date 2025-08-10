package deque;

public class CircularDeque {
	int cap=5;
	int front=-1;
	int rear=-1;
	int size=0;
	String arr[]=new String[cap];
	boolean isEmpty() {
		return (size==0)?true:false;
	}
	boolean isFull() {
		return size==cap;
	}
	void add(String data) {
		if(isFull()) {
			System.out.println("Overflow");
			return;
		}
		if(isEmpty()) {
			front=rear=0;
		}
		else {
			rear=(rear+1)%cap;
		}
		arr[rear]=data;
		size++;
		return;
	}
	void addFirst(String data) {
		if(isFull()) {
			System.out.println("Overflow");
			return;
		}
		if(isEmpty()) {
			front=rear=0;
		}
		else {
			front=(front-1+cap)%cap;
		}
		arr[front]=data;
		size++;
	}
	String poll() {
		if(isEmpty()) {
			return null;
		}
		String data=arr[front];
		if(front==rear) {
			front=rear=-1;
		}else {
			front=(front+1)%cap;
		}
		size--;
		return data;
	}
	String pollLast() {
		if(isEmpty()) {
			return null;
		}
		String data=arr[rear];
		if(front==rear) {
			front=rear=-1;
		}else {
			rear=(rear-1+cap)%cap;
		}
		size--;
		return data;	
	}
}
