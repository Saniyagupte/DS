//Final correct one

import CalcModule.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;

public class CalculatorClient {
    public static void main(String[] args) throws Exception {

        ORB orb = ORB.init(args, null);

        NamingContextExt ncRef = NamingContextExtHelper.narrow(
            orb.resolve_initial_references("NameService"));

        Calculator calc = CalculatorHelper.narrow(
            ncRef.resolve_str("Calculator"));

        System.out.println("Add: " + calc.add(10, 5));
        System.out.println("Sub: " + calc.sub(10, 5));
    }
}


