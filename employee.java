//task1

public class employee {
    public void work(){
        System.out.println("hello");
    }
}

public class manager extends employee{
    public manager(){

    }
    public void manageteam(){
        System.out.println("team managed for work");

    }
}
public void main(String[] args){
    manager m=new manager();
    m.work();
    m.manageteam();
}
