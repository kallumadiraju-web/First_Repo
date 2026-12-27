package Learning.ProjectQuiz_1;
public class QuestionService {

Question [] questions  = new Question[5];

public QuestionService(){
    questions[0]= new Question(1, "size of Int","2","6","4","8","4");
    questions[1]= new Question(2, "size of Double","2","6","4","8","8");
    questions[2]= new Question(3, "size of Char","2","6","4","8","2");
    questions[3]= new Question(4, "size of Long","2","6","4","8","8");
    questions[4]= new Question(5, "size of Boolean","2","6","4","8","1");

}
public void displayQuestions()

{
    for (Question q: questions){
    System.out.println ("Inside the DisplayQuestion Service: " + q.getQuestion());
}

}