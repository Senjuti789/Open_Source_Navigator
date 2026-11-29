
package com.navigator.scanner;

import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;

public class filescanner {

    private boolean skipFolder(String name) {
        return name.equals("target") || name.equals("dist")
                || name.equals("node_modules") || name.equals(".git")
                || name.equals("build");
    }

    public void scanfile(String folderpath) {
        File folder = new File(folderpath);
        File[] filelist = folder.listFiles();

        if (filelist != null) {
            System.out.println("\n--------Repository Files--------");

            for (File i : filelist) {
                if (i.isFile()) {
                    System.out.println("\nFile name : " + i.getName());
                    System.out.println("File path : " + i.getAbsolutePath());
                    System.out.println("File size : " + i.length());
                    countlines(i);

                    String name = i.getName();
                    int dot = name.lastIndexOf(".");
                    System.out.println("Extension : " +
                            (dot != -1 ? name.substring(dot) : "No extension"));
                } else if (i.isDirectory()) {
                    System.out.println("Folder name : " + i.getName());
                }
            }
        }
    }

    public void countlines(File i) {
        int count = 0;

        try {
            BufferedReader reader = new BufferedReader(new FileReader(i));
            while (reader.readLine() != null) count++;
            reader.close();
            System.out.println("Total Lines: " + count);
        } catch (Exception e) {
            System.out.println("Unable to read file: " + i.getName());
        }
    }

    public boolean shouldSkipFile(File file) {
        String name = file.getName().toLowerCase();

        if (name.endsWith(".class") || name.endsWith(".jar")
                || name.endsWith(".png") || name.endsWith(".jpg")
                || name.endsWith(".jpeg") || name.endsWith(".gif")
                || name.endsWith(".zip") || name.endsWith(".exe")) {
            System.out.println("Skipped Binary File: " + name);
            return true;
        }

        if (file.length() > 1024 * 1024) {
            System.out.println("Warning: Large File - " + name);
            System.out.println("File Size: " + file.length() + " Bytes");
        }

        return false;
    }

    public void scanRecursive(File folder) {
        File[] filelist = folder.listFiles();
        if (filelist == null) return;

        for (File item : filelist) {
            if (item.isFile()) {
                if (!shouldSkipFile(item)) {
                    System.out.println("File: " + item.getName());
                    System.out.println("Path: " + item.getAbsolutePath());
                }
            } else if (item.isDirectory()) {
                String name = item.getName();

                if (skipFolder(name)) {
                    System.out.println("Skipped folder: " + name);
                } else {
                    System.out.println("\nFolder: " + name);
                    scanRecursive(item);
                }
            }
        }
    }

    public void groupAndSortFiles(File folder) {
        HashMap<String, ArrayList<File>> groups = new HashMap<>();
        ArrayList<File> subfolders = new ArrayList<>();
        File[] filelist = folder.listFiles();

        if (filelist == null) return;

        for (File item : filelist) {
            if (item.isFile()) {
                String name = item.getName();
                int dot = name.lastIndexOf(".");
                String ext = dot != -1
                        ? name.substring(dot + 1).toLowerCase()
                        : "no extension";

                if (!groups.containsKey(ext))
                    groups.put(ext, new ArrayList<>());

                groups.get(ext).add(item);

            } else if (item.isDirectory() && !skipFolder(item.getName())) {
                subfolders.add(item);
            }
        }

        System.out.println("\n====================================");
        System.out.println("FOLDER: " + folder.getName());
        System.out.println("Path: " + folder.getAbsolutePath());
        System.out.println("------------------------------------");

        ArrayList<String> extensions = new ArrayList<>(groups.keySet());
        Collections.sort(extensions);

        for (String ext : extensions) {
            ArrayList<File> files = groups.get(ext);
            Collections.sort(files);

            System.out.println("\n[" + ext.toUpperCase()
                    + "] FILES (" + files.size() + ")");

            for (File file : files)
                System.out.println("  - " + file.getName());
        }

        for (File subfolder : subfolders)
            groupAndSortFiles(subfolder);
    }

    public void generateReport(File folder) {
        HashMap<String, Integer> types = new HashMap<>();
        countFiles(folder, types);

        System.out.println("\n====================================");
        System.out.println("     REPOSITORY ANALYSIS REPORT");
        System.out.println("====================================");
        System.out.println("Repository: " + folder.getName());
        System.out.println("\n---------- FILE TYPE SUMMARY ----------");

        for (String ext : types.keySet())
            System.out.println(ext + " Files: " + types.get(ext));

        System.out.println("\n====================================");
        System.out.println("       ANALYSIS COMPLETED");
        System.out.println("====================================");
    }

    public void countFiles(File folder, HashMap<String, Integer> types) {
        File[] files = folder.listFiles();
        if (files == null) return;

        for (File item : files) {
            if (item.isDirectory()) {
                if (!skipFolder(item.getName()))
                    countFiles(item, types);

            } else if (item.isFile()) {
                String name = item.getName();
                int dot = name.lastIndexOf(".");
                String ext = dot != -1
                        ? name.substring(dot).toLowerCase()
                        : "No Extension";

                if (types.containsKey(ext))
                    types.put(ext, types.get(ext) + 1);
                else
                    types.put(ext, 1);
            }
        }
    }
}
