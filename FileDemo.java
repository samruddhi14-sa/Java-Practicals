
import java.io.*;

void main() {

    String fileName = "demo.txt";

    try {

        File file = new File(fileName);

        // 1. Create File
        if (file.createNewFile()) {
            System.out.println("File created successfully");
        }
        else {
            System.out.println("File already exist");
        }

        // 2. Writing Data
        FileWriter writer = new FileWriter(fileName);
        writer.write("Java Programming Lab");
        System.out.println("Written file successfully");
        writer.close();

        // 3. Reading Data
        FileReader reader = new FileReader(fileName);
        int ch;

        while ((ch = reader.read()) != -1) {
            System.out.print((char) ch);
        }

        reader.close();

        // 4. Appending Data
        FileWriter append = new FileWriter(fileName, true);
        append.write("\nComputer Engineering");
        System.out.println("\nData appended successfully");
        append.close();

        // 5. Display File Information
        System.out.println("\nFile Name: " + file.getName());
        System.out.println("File Path: " + file.getAbsolutePath());
        System.out.println("File Size: " + file.length() + " bytes");
        System.out.println("File Exists: " + file.exists());
        System.out.println("Readable: " + file.canRead());
        System.out.println("Writable: " + file.canWrite());

        // 6. Delete File
        if (file.delete()) {
            System.out.println("File deleted successfully");
        }
        else {
            System.out.println("Unable to delete file");
        }

    }
    catch (IOException e) {
        System.out.println(e.getMessage());
    }
}

