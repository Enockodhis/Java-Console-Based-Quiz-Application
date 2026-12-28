import java.util.Scanner;

public class QuestionService {

    Question[] questions = new Question[5];
    String selection[] = new String[5];

    public QuestionService() {
    questions[0] = new Question(1, "Which planet is the largest in our solar system?",
            "Earth", "Jupiter", "Mars", "Venus", "Jupiter");
    questions[1] = new Question(2, "What is the chemical symbol for gold?",
            "Ag", "Au", "Go", "Gd", "Au");
    questions[2] = new Question(3, "Which is the largest ocean on Earth?",
            "Atlantic", "Indian", "Arctic", "Pacific", "Pacific");
    questions[3] = new Question(4, "How many legs does a spider have?",
            "Six", "Eight", "Ten", "Twelve", "Eight");
    questions[4] = new Question(5, "What is the capital of Japan?",
            "Seoul", "Beijing", "Tokyo", "Bangkok", "Tokyo");
    }

    public void playQuiz() 
    {
        int i = 0;
        for(Question q : questions) {
            System.out.println("Question no. : " + q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());
            Scanner sc = new Scanner(System.in);
            selection[i] = sc.nextLine();
            i++;
        }
        for(String s : selection) {
            System.out.println(s);
        }
    }

        public void printScore() {
                int score = 0;
                for(int i = 0; i < questions.length; i++) 
                {
                 Question que = questions[i];
                 String actualAnswer = que.getAnswer();
                 String userAnswer = selection[i];

                 if(actualAnswer.equals(userAnswer)) 
                 {
                  score++;
                 }
                 
                }
                System.out.println("Your score is: " + score + "/" + questions.length);
        }

}
