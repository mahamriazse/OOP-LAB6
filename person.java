//task2
public class person {
    public void displayperson(){
        System.out.println("iam a person");
    }
}
public class students extends person{
    public void displaystd(){
        System.out.println("iam also a student");
    }
}
public class graduatestd extends students{
    public void research(){
        System.out.println("i am here for graduation");
    }

}

public void main(String[] args){
    graduatestd g= new graduatestd();
    g.displayperson();
    g.displaystd();
    g.research();
}

