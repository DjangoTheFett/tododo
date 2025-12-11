public class ToDo {
    String task;
    String category;
    String dueDate;

    public ToDo(String Task, String Category, String DueDate) {
        this.task = Task;
        this.category = Category;
        this.dueDate = DueDate;
    }

@Override
    public String toString() {
        return this.task + " | " + this.category + " | " + this.dueDate;
}


}
