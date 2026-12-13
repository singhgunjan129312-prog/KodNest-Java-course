import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileBRBW {
    public static void main(String[] args) throws IOException {
        String path1 = "D:\\June\\input.txt";
        String path2 = "D:\\June\\output.txt";
        FileReader fr = null;
        FileWriter fw = null;
        BufferedReader br = null;
        BufferedWriter bw = null;
        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path2);
            br = new BufferedReader(fr);
            bw = new BufferedWriter(fw);
            String data;
            System.out.println("BRBW successfullll");
            while((data=br.readLine())!=null){
                bw.write(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            if(br!=null)br.close();
            if(bw!=null)bw.close();
            if(fr!=null)fr.close();
            if(fw!=null)fw.close();
        }
    }
}