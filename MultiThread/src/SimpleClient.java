import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class SimpleClient {

    public static void main(String[] args) {
        String host = "localhost"; // 같은 PC에서 테스트
        int port = 5000;

        try (Socket socket = new Socket(host, port)) {
            System.out.println("서버에 연결되었습니다: " + socket.getRemoteSocketAddress());

            // 서버에 보낼 출력 스트림
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // 서버로부터 받을 입력 스트림
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream(), "UTF-8")
            );

            // 키보드 입력
            Scanner scanner = new Scanner(System.in, "UTF-8");
            System.out.print("서버에 보낼 문자열을 입력하세요: ");
            String msg = scanner.nextLine();

            // 서버로 문자열 전송
            out.println(msg);

            // 서버로부터 응답 한 줄 읽기
            String response = in.readLine();
            System.out.println("서버 응답: " + response);

            System.out.println("클라이언트 종료.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

