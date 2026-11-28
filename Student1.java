public class Student1 {
    int roll_no;
    String name;
    

    public Student1(int roll_no,String name){//constructor to make the Student1 object (will define 3 below)
        this.roll_no=roll_no;
        this.name=name;
    }
    public void displayDetails{
        System.out.println("Roll_no="+roll_no+"name="+name);
    }
       public static void main(String[] Args){
            Student1 s1= new Student1(101,"Alice");
            Student1 s2= new Student1(102,"Bob");
            Student1 s3= new Student1(103,"Sam");
            Student1 [] studArray={s1,s2,s3};
            System.out.println(studArray[0]);
           for (int i=0;i<studArray.length; i++){
            studArray[i].displayDetails();
              }

}
