package com.navigator.dependency;
import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
public class classdependencichack {
    public void cl_anal(File file){
        File[] file_list= file.listFiles();
        if(file_list==null){
            return;
        }
        for(File file1: file_list){
             if(file1.isDirectory()){
                cl_anal(file1);
            }
            else if(file1.isFile() && file1.getName().endsWith(".java")){
                class_name(file1);
            }
        }
    }
    private void class_name( File file1 ){
        
        String cl_name= file1.getName().replace(".java","");
        int count= 0;
        
        try{
            FileReader fr = new FileReader(file1);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while(line!=null){
                line=line.trim();
                if(line.startsWith("import com.navigator.")){    
                    String dependency= line.substring(line.lastIndexOf(".")+1);
                    dependency = dependency.replace(";","");
                    count++;
                    System.out.println(count+" ) "+cl_name + "--->"+dependency);
                }
                
                line=br.readLine();
            }
            
            br.close();
        }
        catch(IOException e){
            System.out.println("file reading error !");
        }
    }
}
