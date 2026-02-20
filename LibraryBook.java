public class LibraryBook {
    private String bookTitle;
    private String author;
    private int pages;

    public LibraryBook(String bookTitle, String author, int pages){
        this.bookTitle="Unknown";
        this.author="Unknown";
        this.pages=1;
    }

    public String getBookTitle(){
        return this.bookTitle;
    }

    public String getAuthor(){
        return this.author;
    }

    public int getPages(){
        return this.pages;
    }

    public void setBookTitle(){
        this.bookTitle=bookTitle;
    }

    public void setAuthor(){
        this.author=author;
    }

    public void setPages(){
        if (pages>0){
            this.pages=pages;
        }
    }

    public boolean isThick(){
        if (getPages()>500){
            return true;
        } else{
            return false;
        }
    }


}
class LibraryBookTest{
    public static void main(String[] args){
        LibraryBook Test1= new LibraryBook("Iymon", "Shayx Muhammad Sodiq", 300);
        LibraryBook Test2= new LibraryBook("Men", "Fotih Duman", -3);

        Test1.isThick();
        Test2.setPages();
    }

}
