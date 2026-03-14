//task 5

 class animal {

    public void sound(){
         System.out.println("animla maekes sounds");

    }

}

class dog extends animal{
@Override
public void sound(){
    System.out.println("dog barks");
}

}

class cat extends animal{
    @Override
    public void sound(){
        System.out.println("cat meows");
    }
}

public class ANIMAL{
    public static void main(String []args){
        animal a1=new dog();
        animal a2=new cat();

        a1.sound();
        a2.sound();

    }
}

