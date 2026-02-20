public class StepCounter {
    public static int totalStepsAllUsers;
    private int individualSteps;

    public StepCounter(int individualSteps){
        this.individualSteps = individualSteps;
    }

    public int getIndividualSteps(){
        return this.individualSteps;
    }

    public void walk(int steps){
        totalStepsAllUsers += steps;
        individualSteps += steps;
    }

    public static void resetGlobalSteps(){
        totalStepsAllUsers = 0;
    }

}

class StepCounterTest{
    public static void main(String[] args){
        StepCounter userA = new StepCounter(1000);
        StepCounter userB = new StepCounter(1500);

        userA.walk(500);
        System.out.println(StepCounter.totalStepsAllUsers);
        userB.walk(700);
        System.out.println(StepCounter.totalStepsAllUsers);
    }
}