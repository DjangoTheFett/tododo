
import  java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class ToDoManager {
    Scanner scanner = new Scanner(System.in);


    List<ToDo> ToDos = new ArrayList<>();

    public void add(String task, String category,String dueDate) {
        ToDos.add(new ToDo(task,category,dueDate));

    }


    public void list() {
        for (int i = 0; i < ToDos.toArray().length; i ++) {
            System.out.println((i + 1) + ". " + ToDos.get(i));
        }
    }

    public void delete(int index) {
        ToDos.remove((index -1));
    }

    public void mainLoop() {
        char  option;
        boolean isRunning = true;

        
        do {

            System.out.println("please select an option");
            System.out.println(" please type a to add a todo , l for listing your todos, d for deleting a todo,   or e for exit");
            option = scanner.next().charAt(0);
            scanner.nextLine();

           
            switch (option) {
                case 'a':
                    System.out.println("please input a task");
                    String askTask = scanner.nextLine();


                    System.out.println("please input a category");
                    String askCategory = scanner.nextLine();
                    System.out.println("please input a date");
                    String askDate = scanner.nextLine();

                    add(askTask, askCategory, askDate);

                    break;

                case 'l':
                    list();

                    break;

                case 'd':
                    list();
                    System.out.println("please select the index of the item you would like to delete");


                    if (scanner.hasNextInt()) {
                        int index = scanner.nextInt();
                        delete(index);
                    } else {
                        System.out.println("sorry that input was invalid. you will be returned to the main menu.");

                    }

                    break;

                case 'e':
                    System.out.println("thank you for using tododo for all your todo app needs");
                    isRunning = false;

                
                
            }
                

        }while (isRunning);
    }


}
