

public class Question {
    private int id;
    private String question;
    private String otp1;
    private String opt2;
     private String opt3;
      private String opt4;
      private String answer;


      public Question(int id, String question, String otp1, String opt2, String opt3, String opt4, String answer) {
        this.id = id;
        this.question = question;
        this.otp1 = otp1;
        this.opt2 = opt2;
        this.opt3 = opt3;
        this.opt4 = opt4;
        this.answer = answer;
    }
      public int getId() {
          return id;
      }
      public void setId(int id) {
          this.id = id;
      }
      public String getQuestion() {
          return question;
      }
      public void setQuestion(String question) {
          this.question = question;
      }
      public String getOtp1() {
          return otp1;
      }
      public void setOtp1(String otp1) {   // setter
          this.otp1 = otp1;
      }
      public String getOpt2() {          // getter
          return opt2;
      }
      public void setOpt2(String opt2) {
          this.opt2 = opt2;
      }
      public String getOpt3() {
          return opt3;
      }
      public void setOpt3(String opt3) {
          this.opt3 = opt3;
      }
      public String getOpt4() {
          return opt4;
      }
      public void setOpt4(String opt4) {
          this.opt4 = opt4;
      }
      public String getAnswer() {
          return answer;
      }
      public void setAnswer(String answer) {
          this.answer = answer;

      }
      @Override
      public String toString() {
        return "Question [id=" + id + ", question=" + question + ", otp1=" + otp1 + ", opt2=" + opt2 + ", opt3=" + opt3
                + ", opt4=" + opt4 + ", answer=" + answer + "]";
      }
      
}

