import java.util.Scanner;

public class Sensor {
    private String location;
    private double reading;

    public Sensor(String location, double reading){
        if (reading>50.0 || reading<-50.0){
            this.reading=0.0;
        } else{
            this.reading=reading;
        }
        this.location=location;

    }

}

class SensorTest{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 5 temperatures: ");
        int num=5;
        double total=0.0;
        for(int i=0; i<num; i++){
            double temp=sc.nextDouble();
            total+=temp;
        }

        System.out.print("Average is "+total/5);

        sc.close();
    }


}
