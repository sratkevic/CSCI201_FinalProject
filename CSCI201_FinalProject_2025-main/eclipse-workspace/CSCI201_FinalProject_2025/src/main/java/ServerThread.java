import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;

public class ServerThread implements Runnable {
	private Socket clientSocket;
	
	public ServerThread(Socket clientSocket) {
		this.clientSocket = clientSocket;
	}
	
	@Override
	public void run() {
		try (BufferedReader reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
			 PrintWriter writer = new PrintWriter(new OutputStreamWriter(clientSocket.getOutputStream()), true)
		) {
			
		} catch (IOException e) {
			System.out.println(e.getMessage());
		} finally {
			try {
				clientSocket.close();
				System.out.println("Client disconnected.");
			} catch (IOException e) {
				System.out.println(e.getMessage());
			}
		}
	}
}
