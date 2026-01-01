import java.io.*;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FileSplit {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Queue<String> queue = new LinkedList<>();

        System.out.print("Masukkan nama file (contoh: data.txt): ");
        String fileName = input.nextLine();

        System.out.print("Masukkan jumlah baris per file: ");
        int barisPerFile = input.nextInt();

        
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                queue.add(line);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file.");
            return;
        }

        int fileKe = 1;

   
        while (!queue.isEmpty()) {
            try (BufferedWriter writer = new BufferedWriter(
                    new FileWriter("hasil_" + fileKe + ".txt"))) {

                for (int i = 0; i < barisPerFile && !queue.isEmpty(); i++) {
                    writer.write(queue.poll());
                    writer.newLine();
                }

                System.out.println("File hasil_" + fileKe + ".txt berhasil dibuat.");
                fileKe++;

            } catch (IOException e) {
                System.out.println("Gagal menulis file.");
            }
        }

        input.close();
    }
}

