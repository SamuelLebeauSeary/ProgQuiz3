import java.util.ArrayList;

public class Patient
{
    private String name;
    private String doctorName;
    private ArrayList<Double> temperature = new ArrayList<>();
    public Patient()
    {
        name = "Samuel L.S";
        doctorName = "Rafael P.";
    }
    public boolean hasDoctor(String name){
        if (name == doctorName){
            return true;
        }
        else {
            return false;
        }
    }
    public void addTemperature(double temp){
        if (temp >= 45 || temp <= 25){
            System.out.println(temp + " isn't a valid temperature!");
        }
        else{
            temperature.add(temp);
        } 
    }
    public void printFeverAlert(){
        for(int i = 0; i < temperature.size(); i++){
            if (temperature.get(i) >= 37.5){
                System.out.print("Fever alert: " + i + ": " + temperature.get(i));
            }
        }
    }
}