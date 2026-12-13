import java.util.PriorityQueue;



public class PriorityQuDemo1 {

	public static void main(String[] args) {

		PriorityQueue pq = new PriorityQueue();

		pq.add(30);

		pq.add(10);

		pq.add(20);

		pq.add(99);

		pq.add(50);

		pq.add(5);

		pq.add(1);

		pq.add(45);

		System.out.println(pq);

		System.out.println(pq.remove());//1

		System.out.println(pq.remove()); //5



	}



}

