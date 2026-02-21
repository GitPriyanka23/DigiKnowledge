package com.utils.filerename;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.SimpleDateFormat;
import java.util.*;

public class SmartFileRenamerUtil {

    public static void rename(RenameConfig config) throws Exception {

        File root = new File(config.rootFolder);

        if (!root.exists())
            throw new RuntimeException("Folder not found");

        FileWriter historyWriter = config.enableUndoLog
                ? new FileWriter(config.historyFile, true)
                : null;

        processFolder(root, config, historyWriter);

        if (historyWriter != null)
            historyWriter.close();
    }

    private static void processFolder(File folder,
                                      RenameConfig config,
                                      FileWriter historyWriter) throws Exception {

        if (folder.isFile()) return;

        File[] files = folder.listFiles();
        if (files == null) return;

        List<File> renameList = new ArrayList<>();

        for (File f : files) {

            if (f.isDirectory()) {
                processFolder(f, config, historyWriter);
                continue;
            }

            if (!isValidType(f, config))
                continue;

            if (alreadyRenamed(f))
                continue;

            renameList.add(f);
        }

        renameList.sort(Comparator.comparing(SmartFileRenamerUtil::getCreationTime));

        int counter = 1;
        String folderName = folder.getName().replaceAll("[^a-zA-Z0-9]", "");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");

        for (File file : renameList) {

            Date date = getCreationTime(file);

            String base = folderName + "_" + sdf.format(date) + "_" + counter;
            String newName = base + getExtension(file);

            File newFile = new File(file.getParent(), newName);

            int dup = 1;
            while (newFile.exists()) {
                newName = base + "(" + dup + ")" + getExtension(file);
                newFile = new File(file.getParent(), newName);
                dup++;
            }

            System.out.println(file.getName() + " → " + newName);

            if (!config.previewMode) {

                boolean success = file.renameTo(newFile);

                if (success && historyWriter != null)
                    historyWriter.write(newFile.getAbsolutePath()
                            + "||" + file.getAbsolutePath() + "\n");
            }

            counter++;
        }
    }

    private static boolean isValidType(File f, RenameConfig config) {
        String name = f.getName().toLowerCase();
        return config.fileTypes.stream().anyMatch(name::endsWith);
    }

    private static boolean alreadyRenamed(File f) {
        return f.getName().matches("^[A-Za-z0-9]+_\\d{4}-\\d{2}-\\d{2}_.*");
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

    private static String getExtension(File f) {
        String name = f.getName();
        return name.substring(name.lastIndexOf("."));
    }

    // ===== Undo =====
    public static void undo(String historyFile) throws Exception {

        BufferedReader br = new BufferedReader(new FileReader(historyFile));
        String line;

        while ((line = br.readLine()) != null) {

            String[] p = line.split("\\|\\|");

            File newFile = new File(p[0]);
            File oldFile = new File(p[1]);

            if (newFile.exists())
                newFile.renameTo(oldFile);
        }

        br.close();
        System.out.println("Undo complete.");
    }
}
