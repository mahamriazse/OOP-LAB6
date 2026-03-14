//task 4
class account {
    double balance;
    account(double balance){
        this.balance=balance;
    }

}
class savingsacc extends account{
    savingsacc(double balance){
        super(balance);
    }


}
class premiumsavings extends savingsacc{
    premiumsavings(double balance){
        super(balance);
    }
    double interest = (balance*7)/100;
    void showinterest(){
        System.out.println("interest"+(int)interest);
    }

}

public class bank {
    public static void main(String[] args) {
        premiumsavings p = new premiumsavings(134000);
        p.showinterest();

    }
}
