import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Вариант 25: Эхо с уникальными символами.
 * Сервер принимает строку и возвращает только уникальные символы,
 * сохраняя порядок первого вхождения.
 * Пример: "hello" → "helo"
 */
public class EchoServer {
    private static final int PORT = 12345;

    public static void main(String[] args) {
        System.out.println("Сервер запущен на порту " + PORT);
        System.out.println("Вариант 25: Эхо с уникальными символами");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Подключился клиент: " + clientSocket.getInetAddress());
                handleClient(clientSocket);
            }
        } catch (IOException e) {
            System.err.println("Ошибка в работе сервера: " + e.getMessage());
        }
    }

    private static void handleClient(Socket clientSocket) {
        try (clientSocket;
             BufferedReader in  = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
             PrintWriter    out = new PrintWriter(clientSocket.getOutputStream(), true)) {

            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                System.out.println("Получено от клиента: " + inputLine);

                String unique   = uniqueChars(inputLine);
                String response = "ЭХО (уникальные символы): " + unique;

                System.out.println("Отправлено клиенту: " + response);
                out.println(response);
            }

            System.out.println("Клиент отключился: " + clientSocket.getInetAddress());

        } catch (IOException e) {
            System.err.println("Ошибка при обработке клиента: " + e.getMessage());
        }
    }

    /**
     * Возвращает строку, содержащую только уникальные символы
     * в порядке их первого появления.
     * Использует LinkedHashSet — сохраняет порядок вставки и гарантирует уникальность.
     *
     * Примеры:
     *   "hello"      → "helo"
     *   "aabbcc"     → "abc"
     *   "Mississippi" → "Misp"
     */
    private static String uniqueChars(String input) {
        // LinkedHashSet: Set — уникальность, Linked — порядок первого вхождения
        Set<Character> seen = new LinkedHashSet<>();
        for (char ch : input.toCharArray()) {
            seen.add(ch);
        }
        StringBuilder result = new StringBuilder();
        for (char ch : seen) {
            result.append(ch);
        }
        return result.toString();
    }
}
