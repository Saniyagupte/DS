/**
 * 
 */

/**
 * 
 */
import java.io.*;
import java.net.*;

public class Client {

	/**
	 * @param args
	 */
	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
		Socket ss=new Socket("localhost", 5000);
		
		
		PrintWriter out=new PrintWriter(ss.getOutputStream(), true);
		BufferedReader in = new BufferedReader(new InputStreamReader(ss.getInputStream()));
		
		out.println("c:hello server");
		System.out.println("C:i received from server : "+in.readLine());
		
		ss.close();
	}

}
