package junit_pkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

import org.junit.Test;

public class responce_code 
{
	   String url="https://www.google.com/";
	    @Test
	    public void linktest() throws Exception {
	        URI ob=new URI(url); //verify the text is in link format
	        URL link=ob.toURL(); // Convert URI to URL (used to open connections)
	        HttpURLConnection con=(HttpURLConnection)link.openConnection(); //used to send request and get response
	
	        //HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
	
	        int respcode=con.getResponseCode();
	
	        System.out.println("Response Code "+respcode);
	    }
}
