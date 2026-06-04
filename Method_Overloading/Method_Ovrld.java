package Method_Overloading;

public class Method_Ovrld {
    private double Number;
    private double Number2;
    private double Number3;

    public Method_Ovrld(double number, double number2, double number3) {
        this.Number = number;
        this.Number2 = number2;
        this.Number3 = number3;
    }

    public void setNumber(double number) {
        Number = number;
    }

    public void setNumber2(double number2) {
        Number2 = number2;
    }

    public void setNumber3(double number3) {
        Number3 = number3;
    }

    public double add(double a,double b){
        return (a+b);
    }
    public double add(double a,double b,double c){
        return (a+b+c);
    }

    public double getAdd(){
         return add(Number,Number2);
    }
    public double getAdd2(){
        return add(Number,Number2,Number3);
    }

}

