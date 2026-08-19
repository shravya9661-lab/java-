package demo1;

public class bb {
    public static void main(String[] args){


    }
}
class bank {
    private double balance;
    String acc;
    private int pin;

    public String getAcc() {
        return acc;
    }

    public void setAcc(String acc) {
        this.acc = acc;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    void deposit(int e_pin, double amount) {
        if (pin == e_pin) {
            balance += amount;
            System.out.println("amount deposited succesfully");
        } else {
            System.out.println("invalid PIN");
        }
    }

    void withdraw(int e_pin, double amount) {
        if (pin == e_pin)
        {
           if(amount>balance)
           {
            System.out.println("amount withdraw succesfully");
        } else {
            System.out.println("invalid PIN");

        }
    }
        void checkBalance(int e_pin){
            if(pin==e_pin) {
                System.out.println("current balance:" + balance);
            }
            else{
                System.out.println("invalid PIN");
            }
            }
        }
}
