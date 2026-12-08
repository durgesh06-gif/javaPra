package Collections;

import java.util.Comparator;
import java.util.PriorityQueue;

public class pra19 {
    public static void main(String[] args) {
       
        PriorityQueue<Task> taskQueue = new PriorityQueue<>(Comparator.comparingInt(Task::getComplationtime));

        taskQueue.add(new Task("Coding", 120));
        taskQueue.add(new Task("Testing", 45));
        taskQueue.add(new Task("Documentation", 60));
        taskQueue.add(new Task("Code Review", 30));
        taskQueue.add(new Task("Bug Fixing", 90));
        taskQueue.add(new Task("Gym Workout", 60));

        System.out.println("--- Processing Tasks in Sorted Order ---");
        
      
        while (!taskQueue.isEmpty()) {
            Task task = taskQueue.poll();
            System.out.println("Task Name: " + task.getName() + " | Completion Time: " + task.getComplationtime() + " mins");
        }
    }
}
