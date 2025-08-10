package stackArray;

public class StackDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StackUsingArray st=new StackUsingArray();
		System.out.println(st.cap);
		st.push("abcd");
		st.push("efgh");
		st.push("ijkl");
		st.push("mnop");
		st.push("qrst");
		st.push("uvwx");
		System.out.println((st.peek()==null)?"Underflow":st.peek()); //peek will not decrement. so directly it is used without storing it in a variable
		String res=st.pop(); //pop will decrement. so store it in a variable(res)
		System.out.println((res==null)?"Underflow":res);
		res=st.pop();
		System.out.println((res==null)?"Underflow":res);
	}

}
