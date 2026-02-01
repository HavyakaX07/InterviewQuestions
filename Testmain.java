import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import static java.util.stream.Collectors.*;

public class Testmain {

	public static void main(String[] args) {
		System.out.println("===============Interview========================");

		Node head = new Node(1);
		Node node_2 = new Node(2);
		Node node_3 = new Node(3);
		Node node_4 = new Node(4);
		Node node_5 = new Node(5);
		
		// Make Link
		head.next = node_2;
		node_2.next = node_3;
		node_3.next = node_4;
		node_4.next =node_5;
		
		// Call the rotation function
		// Make rotation call
		//Clock wise
		System.out.println("Clock wise rotation");
		Node newHeadC = ListRotation.rotate(2, head);
		ListRotation.printLinkedList(newHeadC);
		
		
		
	}
}

