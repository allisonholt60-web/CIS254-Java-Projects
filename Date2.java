

public class Date2 {
    private int year;
    private String month;
    private int day;

    public Date2(int year, String month, int day){
    this.year = year;
    this.month=month;
    this.day=day;
    }
    public Date2(){
    this.year =1977;
    this.month="January";
    this.day= 31;
    }
    public String toString(){
        return year +""+month+""+day;
    }
    public static void main (String[] Args){
        Date2 birthday= new Date2(1977 , "Febuary" , 1);
        System.out.println(birthday);
        Date2 Haloween= new Date2(2026 , "October" , 31);
        System.out.println("Haloween is"+(Haloween));
        Date2 test= new Date2();
        System.out.println("test is"+(test));


    }

}
