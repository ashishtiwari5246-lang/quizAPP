import java.util.Scanner;

public class Questionservice {
   Question[] questions=new Question[5];
   String selection[]=new String[5];
   public Questionservice(){
    questions[0]=new Question(1, "1.size of int", "2","6", "4","8", "4");
    questions[1]=new Question(2, "2.size of double", "2","6", "4","8", "8");
    questions[2]=new Question(3, "3.size of char", "2","6", "4","8", "2");
    questions[3]=new Question(4, "4.size of long", "2","6", "4","8", "8");
    questions[4]=new Question(5, "5.4size of boolean", "1","6", "4","8", "1");
   }

   public void playQuiz(){
     int i=0;
    for(Question q:questions){
   System.out.println (q.getQuestion());
   System.out.println (q.getOtp1());
   System.out.println (q.getOpt2());
   System.out.println (q.getOpt3());
   System.out.println (q.getOpt4());
   System.out.println("enter your answer");
   Scanner sc=new Scanner(System.in);
    selection[i] =sc.nextLine();
    i++;
   }
   System.out.println("your input answer of each question");
   for(String s:selection){
   System.out.println(s);
   }
}
public void printScore(){
    int score=0;
    for(int i=0;i<questions.length;i++){
        Question que=questions[i];
        String actualanswer=que.getAnswer();

        String useranswer=selection[i];
        if(actualanswer.equals(useranswer)){
            score++;
        }
      
    }
  System.out.println("your score is :" + score);

          if(score<2){
        System.out.println("fail");

    }
    else{
        System.out.println("pass");
    }
    
   
}
}
