/*@ Allison Holt
@ 11/19/2026
@ Week 14: Assignment 12A */

public class Book {
    private String bookid;
    private String bookname;

    public Book(String bookid, String bookname){
        this.bookid = bookid;
        this.bookname = bookname;

    }
    //need the setters below bc want to update books ID or name after its created, also if later add rules-putting that check inside the setter automatically protects both new Book objects and later updates.
    public void setBookid(String bookid) {
        this.bookid = bookid;
    }
    public void setBookname(String bookname) {
        this.bookname = bookname;
    }
    //getters
    public String getBookid() {
        return bookid;
    }
    public String getBookname() {
        return bookname;
    }
    void displayDetails(){
        System.out.println("Book ID is " +bookid+" Book name is "+bookname);
    }
    public static void main(String Args[]){
        Book b1=new Book("B4","Catcher in the Rye");
        Book b2=new Book("C6","Yesteryear");
        //Book b3=null;
        /* b3.setBookid("dictionary"); invoking the setter method doesnt work on a null object.  There object can't be modified bc it doesnt exist.  The error is "Exception in thread "main" java.lang.NullPointerException: Cannot invoke "Book.setBookid(String)" because "b3" is null
        at Book.main(Book.java:27)"
         */
         Book b3=new Book("C34","dictionary");
         b3.setBookid("C52");
         b3.setBookname("Whistler");
         Book[] bookArray=new Book[3];
         bookArray[0]=b1;
         bookArray[1]=b2;
         bookArray[2]=b3;
         for (Book book: bookArray){
            book.displayDetails();
         }

    }

}
