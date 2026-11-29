package com.navigator.dependency;
import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class importanalyzer {
    public void analyze_import_files(File file){
        File[] file_arr=file.listFiles();
        if(file_arr==null){
            return;
        }
        for(File files: file_arr){
            if(files.isDirectory()){
                analyze_import_files(files);
            }
            else if(files.isFile() && files.getName().endsWith(".java")){
                read(files);
            }
        }       
    }
    private void read(File files){
        System.out.println("\n.....................");
        System.out.println("File name : "+files.getName());
        System.out.println(".....................");
        int count= 0;
        try{
            FileReader f = new FileReader(files);
            BufferedReader r = new BufferedReader(f);
            String line = r.readLine();
            while(line!=null){
                line=line.trim();
                if(line.startsWith("import ")){   
                    count++;
                    System.out.println(count+". "+line);
                }
                line=r.readLine();
            }
            if(count==0){
                System.out.println("Import file was not found!");
            }
            r.close();
        }
        catch(IOException e){
            System.out.println("file reading error !");
        }
    }
}
