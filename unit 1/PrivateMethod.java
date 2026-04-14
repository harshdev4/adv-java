interface Example{
    private void checkBalance(){
        System.out.println("Checking Balance");
    }
    default void deposit(){
        System.out.println("money deposited");
        checkBalance();
    }
}
public class PrivateMethod implements Example{
    public static void main(String[] args) {
        PrivateMethod pm=new PrivateMethod();
        pm.deposit();
    }    
}
