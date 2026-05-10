/**
 * 
 */

/**
 * 
 */

import java.io.*;
import java.net.*;
public class Server {

	public static void main(String[] args) {
    try {
        ServerSocket server = new ServerSocket(5000);

        System.out.println("server running");

        Socket ss = server.accept();

        BufferedReader in = new BufferedReader(
                new InputStreamReader(ss.getInputStream()));

        PrintWriter out = new PrintWriter(ss.getOutputStream(), true);

        System.out.println("msg from client " + in.readLine());
        out.println("s:hello client");

        ss.close();
        server.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

}