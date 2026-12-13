
import java.util.Scanner;

public class A004 {
    //学生类,姓名，分数
    public static class Student{
        private String name;
        private int[] scores;


        public Student (String name ,int[] scores){
            this.name = name;
            this.scores = scores;

        }

        //求平均分
        public double getAverage() {
            if (scores.length == 0) {
                return -1;                  // 没成绩：给个哨兵值，降序排序时自然排到最后
            }
            int sum = 0;
            for (int i = 0; i < scores.length; i++) {
                sum += scores[i];
            }
            return sum / (double) scores.length;   // 注意 (double)，不然是整数除法，84.33 会变 84
        }

        public int[] getScores() {
            return scores;
        }

        public void setScores(int[] scores) {
            this.scores = scores;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }



    }



    //接受一堆student,按分数从高到低打印
    public static class ScoreBoard{

        public void sort(Student[] studentList){
           //手搓的冒泡排序
            for (int i = 0; i <studentList.length-1 ; i++) {
                for (int j = 0; j <studentList.length-i-1 ; j++) {
                    if (studentList[j].getAverage()<studentList[j+1].getAverage()){
                        Student temp = studentList[j];
                        studentList[j] = studentList[j+1];
                        studentList[j+1] = temp;
                    }
                }
            }
        }
       public void print(Student[] studentList){
           for (int i = 0; i < studentList.length; i++) {
               if (studentList[i].getScores().length == 0) {
                   System.out.println(studentList[i].getName() + " 无成绩");
               } else {
                   System.out.printf("%s 平均分 %.1f%n", studentList[i].getName(), studentList[i].getAverage());
               }
           }
        }
    }


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        if (num == 0){
            System.out.println("没有学生数据");
            return;
        }
        scanner.nextLine();
        Student[] studentList = new Student[num];
        //实例化学生数组
        for (int i = 0; i <num ; i++) {

            String line = scanner.nextLine();
            String[] parts = line.trim().split("\\s+");
            String name = parts[0];
            int[] scores = new int[parts.length-1];
            for (int j = 1; j <parts.length ; j++) {
                scores[j-1] = Integer.parseInt(parts[j]);
            }
            studentList[i] = new Student(name,scores);



        }

        //求平均并排序
        ScoreBoard scoreBoard = new ScoreBoard();
        scoreBoard.sort(studentList);
        scoreBoard.print(studentList);
    }
}
