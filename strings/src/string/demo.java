package string;

public class demo {
    public static void main(String[]args){
        employee e1=new employee();
        e1.setSalary(50000.000);
    }
}
class employee{
    private double salary;
    public void setSalary(double sal){
        salary=sal;
    }
    public double getSalary(){
        return salary;
    }
}

