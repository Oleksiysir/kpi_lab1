package library.service;
import java.io.*;

public class FileFactory {

    public PrintWriter getWriter(String fileName) throws IOException {
        return new PrintWriter(new FileWriter(fileName));
    }

    public BufferedReader getReader(String fileName) throws IOException {
        return new BufferedReader(new FileReader(fileName));
    }
}
