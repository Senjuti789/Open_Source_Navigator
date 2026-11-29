package com.navigator.dependency;
import java.util.HashMap;
import java.util.ArrayList;
public class dep_graph{
     private HashMap<String , ArrayList<String>> graph= new HashMap<>();
     public void addcl(String clname){
        if(!graph.containsKey(clname)){
            graph.put(clname, new ArrayList<String>());
        }

     }
     public void adddep(String clname,String dep){
         addcl(clname);
         addcl(dep);
         ArrayList<String>list= graph.get(clname);
         if(!list.contains(dep)){
            list.add(dep);
         }
     }
     public void showgraph(){
        System.out.println("\n........................");
        System.out.println("Class Dependency Graph");
        System.out.println(".........................");
        for (String clname : graph.keySet()) {

            System.out.println("\nClass: " + clname);

            ArrayList<String> list = graph.get(clname);

            if (list.isEmpty()) {

                System.out.println("No Dependencies");

            } else {

                for (String dependency : list) {

                    System.out.println("  ---> " + dependency);
                }
            }
        }
        System.out.println("\n................................");
        System.out.println("       Graph dependency compled.      ");
        System.out.println(".................................");
    }    
}