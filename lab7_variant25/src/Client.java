import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

/**
 * Вариант 25: Клиент для эхо-сервера с уникальными символами.
 * Отправляет строку на сервер и выводит ответ.
 */
public class Client {
    private static final String HOST = "localhost";
    private static final int    PORT = 12345;

    public static void main(String[] args) {
        try (Socket socket = new Socket(HOST, PORT);
             BufferedReader in     = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter    out    = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader stdIn  = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.println("Подключено к серверу (Вариант 25: уникальные символы).");
            System.out.println("Вводите строки — сервер вернёт только уникальные символы.");
            System.out.println("Пример: hello → helo");
            System.out.println("(Ctrl+D / Ctrl+C для выхода)");
            System.out.println("-----------------------------------------------");

            String userInput;
            while ((userInput = stdIn.readLine()) != null) {
                out.println(userInput);
                String response = in.readLine();
                System.out.println("Ответ сервера: " + response);
            }

        } catch (UnknownHostException e) {
            System.err.println("Неизвестный хост: " + HOST);
        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода: " + e.getMessage());
        }
    }
}
