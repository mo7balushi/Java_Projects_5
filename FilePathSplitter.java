package Java_Projects_5;
import java.util.Scanner;
public class FilePathSplitter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter full file path: ");
        String originalPath = input.nextLine().trim();
        if (originalPath.isEmpty()) {
            System.out.println("Invalid path.");
            input.close();
            return;
        }
        boolean hasBackslash = originalPath.contains("\\");
        String updatedPath = originalPath.replace('\\', '/');
        int slashPosition = updatedPath.lastIndexOf('/');
        String folder;
        String fileName;
        if (slashPosition >= 0) {
            folder = updatedPath.substring(0, slashPosition);
            fileName = updatedPath.substring(slashPosition + 1);
        } else {
            folder = "none";
            fileName = updatedPath;
        }
        int dotPosition = fileName.lastIndexOf('.');
        String extension;
        if (dotPosition > 0 && dotPosition < fileName.length() - 1) {
            extension = fileName.substring(dotPosition + 1).toLowerCase();
        } else {
            extension = "none";
        }
        String pathStyle;
        if (hasBackslash) {
            pathStyle = "Windows Path";
        } else {
            pathStyle = "Unix Path";
        }
        System.out.println("Path: " + originalPath);
        System.out.println("Folder: " + folder);
        System.out.println("File Name: " + fileName);
        System.out.println("Extension: " + extension);
        System.out.println("Path Style: " + pathStyle);
        input.close();
    }
}