/* @ Allison Holt
@ 11/26/2026
Week 14, Assignment 12B
 */
import java.util.ArrayList;
class Course {
    int code;
    int credits;
    
//constructor
    public Course(int code, int credits){
        this.code=code;
        this.credits=credits;
    }
//getters and setters
public int getCode() {
        return code;
    }

    public int getCredits() {
        return credits;
    }

public void setCode(int code) {
        this.code = code;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }
    // need a toString function because otherwise we'll print the location in memory and we want to print the value
    public String toString(){
        return "Code: " +code+" Credits:"+credits;
    }

public class ArrayListLab {
    public static void main(String Args[]) {
        // Step 1: Create the ArrayList
        ArrayList<Course> list = new ArrayList<>();
        // Step 2: Add objects
        Course introToOOP=new Course(254, 4);
        Course pythonProgramming=new Course(117,4);
        Course probabilityForComputing=new Course(400,4);
        list.add(introToOOP);
        list.add(pythonProgramming);
        list.add(probabilityForComputing);
        // Step 3: Print size
       int ArrayListSize=list.size();
        System.out.println("The array list size is "+ArrayListSize);

        // Step 4: Use get() to retrieve one item , only need the attributes of the item.  we dont care about the object being created to store the attributes
        System.out.println("Index 1 is " +list.get(1));
     
        //Step 5: Loop and print each object.  
        for (Course course:list){
            System.out.println(course.toString());
         }
         
        // Step 6: Remove one object using the remove() method
        list.remove(1);
     //System.out.println(list);verifying that removing index 1 object worked
        // Step 7: Loop again to show updated list
     
        for (Course course:list){
            System.out.println(course.toString());
         }
 
}
}
}
