import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
	private static final int PORT = 8080;
	
	public static void main(String[] args) {
		try (ServerSocket serverSocket = new ServerSocket(PORT)) {
			System.out.println("Server listening on port " + PORT);
			
			while (true) {
				Socket clientSocket = serverSocket.accept();
				System.out.println("New client at " + clientSocket.getInetAddress());
				
				Thread clientThread = new Thread(new ServerThread(clientSocket));
				clientThread.start();
			}
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}
}
