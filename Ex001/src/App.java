import java.util.LinkedList;

public class App {
    public static void main(String[] args) throws Exception {
        LinkedList<String> Customers = new LinkedList<String>();
        Customers.addLast("Lorena");
        Customers.addLast("Pedro");
        Customers.addLast("Leticia");
        Customers.addLast("Camila");
        Customers.removeFirst();
        System.out.println(Customers);
        
    }
}
