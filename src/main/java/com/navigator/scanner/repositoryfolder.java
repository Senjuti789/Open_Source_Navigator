// import ব্যবহার করে Java-এর অন্য Package-এর Class ব্যবহার করা যায়
// File Class Java-এর java.io Package-এর মধ্যে আগে থেকেই তৈরি আছে
package com.navigator.scanner;
import java.io.File;
public class repositoryfolder {
      // Instance Variable: প্রতিটি Object-এর নিজস্ব folderpath থাকবে
    private String folderpath;
    public repositoryfolder(String folderpath){
        this.folderpath=folderpath;
    }
    public void showpath(){
        System.out.println("Folder Name : "+folderpath);
    }
     public boolean validfolderpath(){
        // File হলো Java-এর Built-in Class
        // new দিয়ে File Class থেকে Object তৈরি করছি
        // folder হলো সেই Object-এর Reference Variable
        // folderpath-এর মধ্যে আমাদের Local Repository-এর Path আছে
        File folder= new File(folderpath);
        // exists() পরীক্ষা করে Path সত্যিই আছে কি না
        // isDirectory() পরীক্ষা করে সেটি Folder কি না
        // && অর্থ AND: দুটি শর্তই সত্য হতে হবে
        if(folder.exists() && folder.isDirectory()){
              return true;
        }
        else{
            return false;
        }
     }
}
