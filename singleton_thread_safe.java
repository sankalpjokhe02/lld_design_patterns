class JudgeAnalytics {
    private static final JudgeAnalytics INSTANCE = new JudgeAnalytics();

    int run = 0;
    int submit = 0;

    private JudgeAnalytics() {
    }

    public static JudgeAnalytics getInstance() {
        return INSTANCE;
    }
}


public class singleton_thread_safe {
    
}
