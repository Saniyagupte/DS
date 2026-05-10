import java.rmi.*;

public class AddClient {
    public static void main(String[] args) throws Exception {

        AddServerIntf obj = (AddServerIntf)
            Naming.lookup("rmi://localhost/AddServer");

        System.out.println("Result: " + obj.add(5, 6));
    }
}