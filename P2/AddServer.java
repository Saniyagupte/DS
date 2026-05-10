import java.rmi.*;

public class AddServer {
    public static void main(String[] args) throws Exception {
        Naming.rebind("AddServer", new AddServerImpl());
        System.out.println("Server Started");
    }
}