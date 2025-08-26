import java.util.Scanner;

public class QuestionService{

    Question[] questions = new Question[5];
    String[] selection = new String[5];

    public QuestionService(){
        questions[0] = new Question(1, "size of int", "2", "6", "4", "8", "4");
        questions[1] = new Question(2, "size of double", "2", "6", "4", "8", "8");
        questions[2] = new Question(3, "size of char", "2", "6", "4", "8", "2");
        questions[3] = new Question(4, "size of long", "2", "6", "4", "8", "8");
        questions[4] = new Question(5, "size of boolean", "1", "2", "4", "8", "1");
    }

    public void playQuiz(){
        for(int i=0; i<questions.length; i++){
            System.out.println("Question No: " + questions[i].getId());
            System.out.println(questions[i].getQuestion());
            System.out.println(questions[i].getOpt1());
            System.out.println(questions[i].getOpt2());
            System.out.println(questions[i].getOpt3());
            System.out.println(questions[i].getOpt4());
            Scanner sc = new Scanner(System.in);
            selection[i] = sc.nextLine();
        }
        for(String s : selection){
            System.out.println(s);
        }
    }

    public void printScore(){
        int score = 0;
        for(int i=0; i<questions.length; i++){
            Question que = questions[i];
            String actualAns = que.getAnswer();
            String userAns = selection[i]; 

            if(actualAns.equals(userAns)){
                score++;
            }
        }
        System.out.println("Your Score is: " + score);
    }

}