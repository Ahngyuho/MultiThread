import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class SimpleServer {

    public static void main(String[] args) {
        int port = 5000; // 서버가 열 포트 번호

        System.out.println("서버 시작. 포트: " + port);

        // try-with-resources: ServerSocket 자동 close
        try (ServerSocket serverSocket = new ServerSocket(port)) {

            System.out.println("클라이언트 접속 대기 중...");

            // 클라이언트가 접속할 때까지 여기서 블로킹
            try (Socket clientSocket = serverSocket.accept()) {
                System.out.println("클라이언트 접속: " + clientSocket.getRemoteSocketAddress());

                // 클라이언트로부터 데이터 읽기 위한 입력 스트림
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(clientSocket.getInputStream(), "UTF-8")
                );

                // 클라이언트에게 데이터 보내기 위한 출력 스트림
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true); // autoFlush = true

                // 클라이언트가 한 줄 보낼 때까지 대기
                String received = in.readLine();
                System.out.println("클라이언트로부터 받은 문자열: " + received);

                // 간단한 응답 작성 (예: 대문자로 바꿔서 응답)
                String response = "[서버 응답] 길이=" + received.length()
                        + ", 대문자=" + received.toUpperCase();

                // 클라이언트에게 응답 전송
                out.println(response);

                System.out.println("응답 전송 후 서버 종료.");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

