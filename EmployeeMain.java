public class EmployeeMain {
   
        private int empid;
        private String ename;
        private int salary;
        public EmployeeMain(){//EmployeeMain is a class (a blueprint), it defines the structure, fields (empid, ename, salary)%methods for employees
            this.empid=0;
            this.ename="Unknown";
            this.salary=5000;
        }
        public EmployeeMain(int empid, String ename, int salary){//the parameters in the parentheses (int empid) "shadow" or hide the class level fields (private int empid) bc they share the exact same name within that scope
            this.empid=empid;//tells java "Assign the value of the incoming parameter (ie primitive variable)-empid to the instance variable belonging to this specific object being created."
            this.ename=ename;
            this.salary=salary;
        }
        public String toString(){//toString is a method 
            return empid+""+ename+" " +salary;
        }
        public static void main(String[] Args){
        EmployeeMain e1=new EmployeeMain();//e1 and e2 are the object (instances) created from the EmployeeMain class
        EmployeeMain e2=new EmployeeMain(1, " Bob", 120000);
        System.out.println(e1);
        System.out.println(e2);
}   
 
}
