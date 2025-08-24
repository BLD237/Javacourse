import java.util.ArrayList;
import java.util.Scanner;
 public class Main {
     //     Task task = new Task("HELLO", "HELLO");
     static ArrayList<Task> tasks = new ArrayList<>();
     static Scanner scanner = new Scanner(System.in);

     public static void main(String[] args) {
         while (true) {
             System.out.println("1. Add Task");
             System.out.println("2. View Tasks");
             System.out.println("3. Mark Task as Completed");
             System.out.println("4. Delete Task");
             System.out.println("5. Exit");
             System.out.println("Choose an option: ");
             int option = scanner.nextInt();
             scanner.nextLine();

             switch (option) {
                 case 1:
                     addTask();
                     break;
                 case 2:
                     viewTasks();
                     break;
                 case 3:
                     markTaskCompleted();
                     break;
                 case 4:
                     deleteTask();
                     break;
                 case 5:
                     System.exit(0);
                 default:
                     System.out.println("Invalid option. please choose a valid option");

             }
         }

     }

     static void addTask() {
         System.out.println("Enter task title: ");
         String title = scanner.nextLine();
         System.out.println("Enter task description: ");
         String description = scanner.nextLine();
         tasks.add(new Task(title, description));
         System.out.println("Task added successfully!");

     }

     static void viewTasks() {
         if (tasks.isEmpty()) {
             System.out.println("No tasks available");
         } else {
             for (int i = 0; i < tasks.size(); i++) {
                 System.out.println((i + 1) + "." + tasks.get(i));
             }
         }
     }

     static void markTaskCompleted() {
         viewTasks();
         System.out.println("Enter task number to mark as completed: ");
         int tasknumber = scanner.nextInt();
         scanner.nextLine();
         if (tasknumber > 0 && tasknumber <= tasks.size()) {
             tasks.get(tasknumber - 1).markCompleted();
             System.out.println("Task marked as completed");
         } else {
             System.out.println("Invalid task number.");
         }
     }

     static void deleteTask() {
         System.out.println("Enter task number to delete: ");
         int taskNumber = scanner.nextInt();
         scanner.nextLine();
         if (taskNumber > 0 && taskNumber <= tasks.size()) {
             tasks.remove(taskNumber - 1);
             System.out.println("Task deleted successfully!");
         } else {
             System.out.println("Invalid task number.");

         }

     }


 }