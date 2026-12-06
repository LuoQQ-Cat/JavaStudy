
import java.util.Scanner;

public class A004 {
    //学生类,姓名，分数
    public static class Student{
        private String name;
        private int[] scores;

        public double getAvg() {
            return avg;
        }

        public void setAvg(double avg) {
            this.avg = avg;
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

        private double avg;

    }



    //接受一堆student,按分数从高到低打印
    public static class ScoreBoard{
        //求平均分
        public void avg(Student[] studentList){
            for (int i = 0; i < studentList.length; i++) {
                double sum = 0;
                for (int j = 0; j <studentList[i].scores.length ; j++) {
                    sum+=studentList[i].scores[j];
                }
                if (studentList[i].scores.length == 0){
                    studentList[i].avg = -1;
                    continue;
                }
                studentList[i].avg = sum/studentList[i].scores.length;

            }
        }
        public void sort(Student[] studentList){
           //手搓的冒泡排序
            for (int i = 0; i <studentList.length-1 ; i++) {
                for (int j = 0; j <studentList.length-i-1 ; j++) {
                    if (studentList[j].avg<studentList[j+1].avg){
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
                   System.out.printf("%s 平均分 %.1f%n", studentList[i].getName(), studentList[i].getAvg());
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
            studentList[i] = new Student();
            String line = scanner.nextLine();
            String[] parts = line.trim().split("\\s+");
            studentList[i].setName(parts[0]) ;
             studentList[i].scores = new int[parts.length-1];
            for (int j = 1; j < parts.length; j++) {
                studentList[i].scores[j-1] = Integer.parseInt(parts[j]);

            }

        }

        //求平均并排序
        ScoreBoard scoreBoard = new ScoreBoard();

        scoreBoard.avg(studentList);

        scoreBoard.sort(studentList);
        scoreBoard.print(studentList);
    }
}
