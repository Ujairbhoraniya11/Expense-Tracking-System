import java.util.*;
import java.nio.file.*;
class ExpenseFileReader {

    public void readData(String file1, String file2, String file3) {
        System.out.println("\n\n");

        String fileArr[] = { file1, file2, file3 };

        try {

            for (String selectFile : fileArr) {

                System.out.println(selectFile + " Data  ");

                List<String> lines = Files.readAllLines(Path.of(selectFile));

                for (String line : lines) {
                    String parts[] = line.split(",");
                    System.out.println("Expenses Name     : " + parts[0]);
                    System.out.println("Expenses Location : " + parts[1]);
                    System.out.println("Expenses Date     : " + parts[2]);
                    System.out.println("Expenses Amount   : " + parts[3]);
                    System.out.println("\n");
                }
                System.out.println("\n");

            }

        } catch (Exception e) {
            System.out.println("Error in readData Method : " + e.getMessage());
        }

    }

}