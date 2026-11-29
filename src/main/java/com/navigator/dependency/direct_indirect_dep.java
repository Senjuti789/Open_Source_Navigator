
package com.navigator.dependency;

import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

public class direct_indirect_dep {

    private HashMap<String, ArrayList<String>> graph = new HashMap<>();
    private HashMap<String, String> class_paths = new HashMap<>();

    public void ana_dep(File folder) {
        ArrayList<File> java_files = new ArrayList<>();
        java_files_collect(folder, java_files);

        for (File f : java_files) {
            String cl_name = f.getName().replace(".java", "");
            add_cl(cl_name);
            class_paths.put(cl_name, f.getAbsolutePath());
        }

        for (File source : java_files)
            import_files(source, java_files);

        print_derect_inderect();
    }

    private void java_files_collect(File folder, ArrayList<File> java_files) {
        File[] file_list = folder.listFiles();
        if (file_list == null) return;

        for (File f : file_list) {
            if (f.isDirectory())
                java_files_collect(f, java_files);
            else if (f.isFile() && f.getName().endsWith(".java"))
                java_files.add(f);
        }
    }

    private void add_cl(String cl_name) {
        if (!graph.containsKey(cl_name))
            graph.put(cl_name, new ArrayList<>());
    }

    private void import_files(File source, ArrayList<File> java_files) {
        String source_class = source.getName().replace(".java", "");

        try (BufferedReader br = new BufferedReader(new FileReader(source))) {
            String line;

            while ((line = br.readLine()) != null) {
                line = line.trim();

                if (line.startsWith("import com.navigator.")) {
                    String dep = line.substring(line.lastIndexOf(".") + 1).replace(";", "");

                    if (!dep.equals("*")) {
                        File dependency_file = find_java_file(dep, java_files);
                        if (dependency_file != null && !source.equals(dependency_file))
                            add_dependency(source_class, dep);
                    }
                }

                if (line.contains(" extends ")) {
                    String dep = line.split("extends")[1].trim().split("[ {]")[0];
                    if (find_java_file(dep, java_files) != null)
                        add_dependency(source_class, dep);
                }

                if (line.contains(" implements ")) {
                    String part = line.split("implements")[1].split("\\{")[0];

                    for (String dep : part.split(",")) {
                        dep = dep.trim();
                        if (find_java_file(dep, java_files) != null)
                            add_dependency(source_class, dep);
                    }
                }

                if (line.contains("new ")) {
                    String part = line.substring(line.indexOf("new ") + 4).trim();
                    String dep = part.split("[<( ]")[0];

                    if (find_java_file(dep, java_files) != null)
                        add_dependency(source_class, dep);
                }
            }
        } catch (IOException e) {
            System.out.println("File Reading Error!");
        }
    }

    private File find_java_file(String clname, ArrayList<File> java_files) {
        for (File file : java_files) {
            if (file.getName().equals(clname + ".java"))
                return file;
        }
        return null;
    }

    private void add_dependency(String source_class, String dependency_class) {
        add_cl(source_class);
        add_cl(dependency_class);

        ArrayList<String> list = graph.get(source_class);

        if (!list.contains(dependency_class))
            list.add(dependency_class);
    }

    private void print_derect_inderect() {
        System.out.println("\n...............................");
        System.out.println(" DIRECT & INDIRECT DEPENDENCY");
        System.out.println("..................................");

        int total_direct = 0, total_indirect = 0, no_dependency = 0;

        for (String source_class : graph.keySet()) {
            ArrayList<String> direct = graph.get(source_class);
            total_direct += direct.size();

            if (direct.isEmpty())
                no_dependency++;

            ArrayList<String> visited = new ArrayList<>();
            ArrayList<String> indirect = new ArrayList<>();
            visited.add(source_class);

            for (String dependency : direct)
                find_indirect(dependency, direct, visited, indirect);

            total_indirect += indirect.size();

            System.out.println("\nClass: " + source_class);
            System.out.println("Direct Dependencies: " + direct);

            for (String dep : direct) {
                System.out.println("Class: " + dep);
                System.out.println("Path: " + class_paths.get(dep));
            }

            System.out.println("Indirect Dependencies: " + indirect);

            for (String dep : indirect) {
                System.out.println("Class: " + dep);
                System.out.println("Path: " + class_paths.get(dep));
            }
        }

        System.out.println("\n========== DEPENDENCY SUMMARY ==========");
        System.out.println("Total Classes: " + graph.size());
        System.out.println("Total Direct Dependencies: " + total_direct);
        System.out.println("Total Indirect Dependencies: " + total_indirect);
        System.out.println("Classes with No Dependencies: " + no_dependency);
        System.out.println("Total Dependency Relationships: " + (total_direct + total_indirect));
        System.out.println("\n================================");
        System.out.println(" DEPENDENCY ANALYSIS COMPLETED");
        System.out.println("================================");
    }

    private void find_indirect(String current_class, ArrayList<String> direct,
                               ArrayList<String> visited, ArrayList<String> indirect) {

        if (visited.contains(current_class)) return;

        visited.add(current_class);

        if (!direct.contains(current_class) && !indirect.contains(current_class))
            indirect.add(current_class);

        ArrayList<String> next_dependencies = graph.get(current_class);
        if (next_dependencies == null) return;

        for (String dependency : next_dependencies)
            find_indirect(dependency, direct, visited, indirect);
    }
}
