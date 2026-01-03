import java.util.Scanner;

public class QuestionService{
    Question[] questions = new Question[5];
    String []userAnswer = new String[5];
    public QuestionService(){
        questions[0] = new Question(1, "What is the capital of France?", "Berlin", "Madrid", "Paris", "Rome", "Paris");
        questions[1] = new Question(2, "What is the capital of France?", "Berlin", "Madrid", "Paris", "Rome", "Paris");
        questions[2] = new Question(3, "What is the capital of France?", "Berlin", "Madrid", "Paris", "Rome", "Paris");
        questions[3] = new Question(4, "What is the capital of France?", "Berlin", "Madrid", "Paris", "Rome", "Paris");
        questions[4] = new Question(5, "What is the capital of France?", "Berlin", "Madrid", "Paris", "Rome", "Paris");
    }

    public void playQuiz() {
        int i = 0;
        for(Question q : questions){
            System.out.println("Question: " + q.getId());
            System.out.println(q.getQuestion());
            System.out.println("1. " + q.getOpt1());
            System.out.println("2. " + q.getOpt2());
            System.out.println("3. " + q.getOpt3());
            System.out.println("4. " + q.getOpt4());
            Scanner scanner = new Scanner(System.in);
            System.out.print("Your answer: ");
            userAnswer[i] = scanner.nextLine();
            i++;
        }
        for(String s : userAnswer){
            System.out.println(s);
        }
    }
    public void printScore(){
        int score = 0;
        for(int i = 0; i < questions.length; i++) {
            Question ques = questions[i];
            if(userAnswer[i].equals(ques.getAnswer())){
                score++;
            }
        }
        System.out.println("Your score is: " + score + " out of " + questions.length);
    }
}