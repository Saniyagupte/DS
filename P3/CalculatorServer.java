//Final correct one

import CalcModule.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.CosNaming.*;

public class CalculatorServer {
    public static void main(String[] args) throws Exception {

        ORB orb = ORB.init(args, null);

        POA rootpoa = POAHelper.narrow(
            orb.resolve_initial_references("RootPOA"));
        rootpoa.the_POAManager().activate();

        CalculatorImpl impl = new CalculatorImpl();

        org.omg.CORBA.Object ref =
            rootpoa.servant_to_reference(impl);

        Calculator href = CalculatorHelper.narrow(ref);

        NamingContextExt ncRef = NamingContextExtHelper.narrow(
            orb.resolve_initial_references("NameService"));

        ncRef.rebind(ncRef.to_name("Calculator"), href);

        System.out.println("Server ready...");
        orb.run();
    }
}










