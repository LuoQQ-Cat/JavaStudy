import java.util.Scanner;

public class A008 {
    public static class Book{
        private String bookName;
        private int borrowNum;

        //构造方法
        public Book (String bookName,int borrowNum){
            this.bookName = bookName;
            this.borrowNum = borrowNum;
        }


        //get函数

        public String getBookName() {
            return bookName;
        }

        public int getBorrowNum() {
            return borrowNum;
        }


    }



    public static class Library{
        private Book[] books;


        //构造函数
        public Library(Book[] books){
            this.books = books;
        }

        //求最多借阅
        public static int max_bro(Book[] books){
            int max = -1;
            for (int i = 0; i <books.length ; i++) {
                if (max < books[i].getBorrowNum()){
                    max = books[i].getBorrowNum();
                }
            }
            return max;
        }
        //求最少借阅
        public static int min_bro(Book[] books){
            int min = Integer.MAX_VALUE;
            for (int i = 0; i <books.length ; i++) {
                if (min > books[i].getBorrowNum()){
                    min = books[i].getBorrowNum();
                }
            }
            return min;
        }

        //按借阅次数降序打印
        public static void print(Book[] books){
            for (int i = 0; i <books.length-1 ; i++) {
                for (int j = 0; j < books.length-1-i; j++) {
                    if (books[j].getBorrowNum()<books[j+1].getBorrowNum()){
                        Book temp = books[j];
                        books[j] = books[j+1];
                        books[j+1] = temp;
                    }
                }
            }
            System.out.println("按借阅次数降序：");
            for(Book book:books){

                   System.out.print(book.getBookName()+" ");
                   System.out.println(book.getBorrowNum());

            }
        }

        //平均借阅次数
        public static double getAvg(Book[] books){
            double sum = 0;
            for (int i = 0; i <books.length ; i++) {
                sum+=books[i].getBorrowNum();
            }
            return sum/books.length;
        }

        //借阅大于10的占比
        public static double calPecentage(Book[] books){
            double cnt = 0;
            for (Book book:books){
                if (book.getBorrowNum()>=10){
                    cnt++;
                }
            }
            return cnt/books.length*100;
        }

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        scanner.nextLine();
        Book[] books = new Book[num];
        if (num==0){
            System.out.println("没有书");
            return;
        }

        for (int i = 0; i < num; i++) {
            String nexline = scanner.nextLine();
            String[] parts = nexline.split(" ");
            String name = parts[0];
            int brrowNum = Integer.parseInt(parts[1]);
            books[i] = new Book(name,brrowNum);
        }
        Library library = new Library(books);
        library.print(books);
        System.out.printf("平均借阅为：%.1f%n",library.getAvg(books));
        System.out.println("最多 "+library.max_bro(books));
        System.out.println("最少 "+library.min_bro(books));
        System.out.printf("借阅>=10 占比 %.1f%%%n",library.calPecentage(books));



    }

}
