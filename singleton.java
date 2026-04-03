// insures that we do not have multiple instances of that class
// and only one shared global object

class JudgeAnalytics {
    private static JudgeAnalytics judgeAnalytics;
    int run=0;
    int submit = 0;

    private JudgeAnalytics(){
    }

    public static JudgeAnalytics getInstance(){
        if(judgeAnalytics == null){
            judgeAnalytics = new JudgeAnalytics();
           
        }
        return judgeAnalytics;
    }
}
class singleton{
    public static void main(String[] args) {
        
    }
}

