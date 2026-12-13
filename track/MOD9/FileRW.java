
import java.io.FileReader;
import java.io.FileWriter;
public class FileRW {
    public static void main(String[] args) {
        String path1 = "D:\\June\\input.txt";
        String path2 = "D:\\June\\output.txt";
        FileReader fr = null;
        FileWriter fw = null;
        System.out.println("Successfull File Reader and Writer");
        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path2);
            int data;
            
            while((data=fr.read())!=-1) {
                fw.write(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            try {
                if(fr!=null)fr.close();
                if(fw!=null)fw.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

    }
}