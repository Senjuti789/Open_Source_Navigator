package com.navigator.dependency;
import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
public class folderdependencyanalyzer {
    // Repository-এর সব Java File সংগ্রহ করা
    public void analyze_folder_dependency(File folder) {
        ArrayList<File> java_files = new ArrayList<>();
        collect_java_files(folder, java_files);
        System.out.println("\n================================");
        System.out.println("     FOLDER DEPENDENCY REPORT");
        System.out.println("================================");
        for (File source_file : java_files) {
            read_imports(source_file, java_files);
        }
        System.out.println("\n================================");
        System.out.println("    FOLDER ANALYSIS COMPLETED");
        System.out.println("================================");
    }
    // সব Folder থেকে Java File সংগ্রহ করা
    private void collect_java_files(File folder, ArrayList<File> java_files) {
        File[] file_list = folder.listFiles();
        if (file_list == null) {
            return;
        }
        for (File file : file_list) {
            if (file.isDirectory()) {
                collect_java_files(file, java_files);
            } else if (file.isFile()
                    && file.getName().endsWith(".java")) {
                java_files.add(file);
            }
        }
    }
    // একটি Java File-এর Import পরীক্ষা করা
    private void read_imports( File source_file, ArrayList<File> java_files) {
        int count = 0;
        try {
            FileReader fr = new FileReader(source_file);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while (line != null) {
                line = line.trim();
                if (line.startsWith("import com.navigator.")) {
                    String class_name =line.substring(line.lastIndexOf(".") + 1);
                    class_name = class_name.replace(";", "");
                    File dependency_file =
                            find_java_file(class_name, java_files);
                    if (dependency_file != null && !source_file.equals(dependency_file)) {
                        File source_folder =source_file.getParentFile();
                        File dependency_folder =dependency_file.getParentFile();
                        if (!source_folder.equals(dependency_folder)) {
                            count++;
                            System.out.println("\nRelationship " + count);
                            System.out.println("Source Folder: "+ source_folder.getName());
                            System.out.println("Source Folder Path: "+ source_folder.getPath());
                            System.out.println("Target Folder: " + dependency_folder.getName());
                            System.out.println("Target Folder Path: " + dependency_folder.getPath());
                            System.out.println("Source File: "+ source_file.getName());
                            System.out.println("Dependency File: " + dependency_file.getName());
                            System.out.println(source_folder.getName()+ " ---> " + dependency_folder.getName());
                        }
                    }
                }
                line = br.readLine();
            }
            br.close();
        } 
        catch (IOException e) {
            System.out.println("File Reading Error!");
        }
    }
    // Import করা Class-এর Java File খুঁজে বের করা
    private File find_java_file(
            String class_name, ArrayList<File> java_files) {
        for (File file : java_files) {
            if (file.getName().equals(class_name + ".java")) {
                return file;
            }
        }
        return null;
    }
}
