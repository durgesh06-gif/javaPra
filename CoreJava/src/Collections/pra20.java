package Collections;

import java.util.PriorityQueue;

public class pra20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		PriorityQueue<Task> taskList = new PriorityQueue<>((a,b)->a.getComplationtime()-b.getComplationtime());

	       
        taskList.add(new Task("Coding", 120));
        taskList.add(new Task("Testing", 45));
        taskList.add(new Task("Documentation", 60));
        taskList.add(new Task("Code Review", 30));
        taskList.add(new Task("Bug Fixing", 90));
        taskList.add(new Task("Gym Workout", 60));
        
        taskList.forEach(t->System.out.println(t));
	}

}
