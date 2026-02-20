public class MathTool {
    public static long factorialRecursive(int n){
        if (n==0 || n==1){
            return 1;
        }
        return n*factorialRecursive(n-1);
    }

    public static long factorialIterative(int n){
        long result=1;
        for (int i=1; i<=n; i++){
            result*=i;
        }
        return result;
    }

}

class Test{
    public static void main(String[] args){
        StopWatch watch=new StopWatch();
        watch.start();

        for (int i=0; i<1000000; i++){
            MathTool.factorialRecursive(20);
        }
        watch.stop();
        long recursiveTime=watch.getElapsedTime();

        watch.start();
        for (int i=0; i<1000000; i++){
            MathTool.factorialRecursive(20);
        }
        watch.stop();
        long iterativeTime=watch.getElapsedTime();

        System.out.println("Recursive time: "+ recursiveTime);
        System.out.println("Iterative time: "+ iterativeTime);
    }
}
