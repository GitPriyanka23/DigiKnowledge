package Assignment;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.SimpleDateFormat;
import java.util.*;

public class BulkRenameWithFolderName {

    public static void main(String[] args) {

        String rootFolder = "C:\\Users\\dawan\\OneDrive\\Pictures";

        File root = new File(rootFolder);

        if (!root.exists() || !root.isDirectory()) {
            System.out.println("Invalid root folder");
            return;
        }

        File[] subFolders = root.listFiles(File::isDirectory);

        if (subFolders == null) {
            System.out.println("No folders found");
            return;
        }

        for (File folder : subFolders) {
            renameFilesInFolder(folder);
        }

        System.out.println("\n✅ Renaming completed.");
    }

    private static void renameFilesInFolder(File folder) {

        File[] files = folder.listFiles((dir, name) ->
                name.toLowerCase().endsWith(".png") ||
                        name.toLowerCase().endsWith(".jpg") ||
                        name.toLowerCase().endsWith(".jpeg")
        );

        if (files == null || files.length == 0) {
            return;
        }

        Arrays.sort(files, Comparator.comparing(BulkRenameWithFolderName::getCreationTime));

        int counter = 1;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");

        // Clean folder name (remove spaces/special chars)
        String folderName = folder.getName().replaceAll("[^a-zA-Z0-9]", "");

        System.out.println("\n📂 Processing Folder: " + folder.getName());

        for (File file : files) {
            try {
                Date date = getCreationTime(file);

                String newName = folderName + "_"
                        + sdf.format(date) + "_"
                        + counter
                        + getExtension(file);

                File newFile = new File(folder.getAbsolutePath()
                        + File.separator + newName);

                if (file.renameTo(newFile))
                    System.out.println("Renamed → " + file.getName()
                            + " -> " + newName);
                else
                    System.out.println("Failed → " + file.getName());

                counter++;

            } catch (Exception e) {
                System.out.println("Error → " + file.getName());
            }
        }
    }

    private static Date getCreationTime(File file) {
        try {
            BasicFileAttributes attr =
                    Files.readAttributes(file.toPath(), BasicFileAttributes.class);
            return new Date(attr.creationTime().toMillis());
        } catch (Exception e) {
            return new Date(file.lastModified());
        }
    }

    private static String getExtension(File file) {
        String name = file.getName();
        return name.substring(name.lastIndexOf("."));
    }
}

