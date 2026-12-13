
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Demo1 {
    public static void main(String[] args) throws IOException {

        String path1 = "D:\\June\\input.txt";
        String path2 = "D:\\June\\output.txt";

            FileInputStream fis = new FileInputStream(path1);
            FileOutputStream fos = new FileOutputStream(path2);
            int data;

            while ((data = fis.read()) != -1) {
                fos.write(data);
            }

            System.out.println("Successful..............");
           fis.close();
           fos.close();
    }
}

