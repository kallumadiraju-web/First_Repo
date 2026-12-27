package Learning.ProjectQuiz_1;

public class Main {
    public static void main(String[] args) {
        System.out.println("Inside the Main");

        QuestionService service = new QuestionService();
        service.playQuiz();
        service.printScore();

    }
}