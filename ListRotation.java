
public class ListRotation {
	
	//Make this as static as it is utility
	public static Node rotate(int rotateCount, Node head) {
		
		// Get Information such as size and tail of the LL
		MetaData metaData = getListAndTail(head);
		
		// Normalize the rotateCount
		int size = metaData.getSize();
		rotateCount = rotateCount % size;
		
		//If rotateCount is zero or multiplier of size  means no rotation then return head
		if(rotateCount == 0) return head;
		
		// Key observation 
		// rotate negative means anti-clockwise and it is equal to rotate clockwise size - rotateCount
		
		// Example 1-2-3-4-5 and n = -2
		// Result is 3-4-5-1-2 this is same as n = 3 
		
		if(rotateCount < 0)
			rotateCount = size+rotateCount;
		
		// Make tail connection to head
		Node tail = metaData.getTail();
		//Make connection
		tail.next = head;
		
		// After this List will become
		// 1-2-3-4-5-1--" (kind of circular)
		// Now we can try doing same thing rotateCount times the same logic 
		// But if we find the new tail then we make the that node as directly the tail
		
		// If rotateCunt is 2 means from tail 2 elements behind node will be the tail 
		
		int newTailCount = size - rotateCount;
		Node newTail = head;
		
		// Now (size - rotateCount)3 element from the back is the new tail
		// 1-2-3-4-5-1"-.. in this  3 become the new tail
		// So I need to land on 3 to make it as the new tail
		for(int i=1;i<newTailCount;i++) {
			newTail = newTail.next;
		}
		
		// After this loop, my newTail pointer next should be head like 4 is my new head
		Node neadHead = newTail.next;
		newTail.next = null;
		
		// Just return the new head.
		return neadHead;
	}
	
	private static MetaData getListAndTail(Node head) {
		
		int count = 1;
		Node tail = head;
		while(tail.next != null) {
			tail = tail.next;
			count++;
		}
		//System.out.println("Size of LL is "+count);
		return new MetaData(tail, count);
		
	}
	
	public static void printLinkedList(Node head) {
		//System.out.println("--------------");
		while(head != null) {
			System.out.print(head.value+" ");
			head = head.next;
		}
		//System.out.println("--------------");
	}

}

class MetaData {
	private Node tail;
	private int size;
	
	public MetaData(Node tail, int size) {
		super();
		this.tail = tail;
		this.size = size;
	}

	public Node getTail() {
		return tail;
	}
	
	public int getSize() {
		return size;
	}
	public void setTail(Node tail) {
		this.tail = tail;
	}
	public void setSize(int size) {
		this.size = size;
	}
	
	
}

