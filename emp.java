//task 3
public class emp {
    double salary=12000;
    public void displaysalary(){
        System.out.println(salary);
    }
}
public class permemp extends emp{
    public void calcbonus(){
        double bonus= (salary*0.1);
        int b=(int)bonus;

        System.out.println(b);
    }
}

    public void main(String[] args) {
        permemp p = new permemp();
        p.displaysalary();
        p.calcbonus();
    }

