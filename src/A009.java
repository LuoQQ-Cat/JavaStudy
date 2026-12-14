import java.util.Scanner;

class Student {                       // 父类
    private String name;
    private int[] scores;

    Student(String name, int[] scores) {
        this.name = name;
        this.scores = scores;
    }
    String getName() { return name; }

    String getType() {return "学生";}

    void printInfo(){
        System.out.printf("%s %s 排名分 %.1f%n",name,getType(),rankScore());
    }

    double getAverage() {
        if (scores.length == 0) {
            return -1;                  // 没成绩：给个哨兵值，降序排序时自然排到最后
        }
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        return sum / (double) scores.length;
    }

    double rankScore() {              // 基类的默认实现
        return getAverage();
    }
}

class Undergraduate extends Student {    // ① 填 extends
    Undergraduate(String name, int[] scores) {
        super(name, scores);           // ② 调父类构造器
    }
    @Override
    String getType(){return "本科";}
    // 先故意不写 rankScore，看你调的时候会不会自动用父类的
}

class Graduate extends Student {
    private int researchScore;

    Graduate(String name, int[] scores, int researchScore) {
        super(name, scores);           // ③ 同样
        this.researchScore = researchScore;
    }

    @Override                             // ④ 填注解名
    double rankScore() {
        return getAverage()* 0.6 + researchScore* 0.4;   // ⑤ 平均分、科研分
    }
    @Override
    String getType(){return "研究生";}
}

class ScoreBoard {
    private Student[] students;
    // ① 构造器接住数组
    ScoreBoard(Student[] students){
        this.students = students;
    }
    // ② void sort()：冒泡，比较 students[j].rankScore() 和
    // students[j+1].rankScore()
    void sort(){
        for (int i = 0; i <students.length-1 ; i++) {
            for (int j = 0; j < students.length-1-i; j++) {
                if (students[j].rankScore()<students[j+1].rankScore()){
                    Student temp = students[j];
                    students[j] = students[j+1];
                    students[j+1] = temp;

                }
            }
        }
    }

    // ③ void print()：遍历，对每个对象调 printInfo()
    void  print(Student[] students){
        for(Student student:students ){
            student.printInfo();
        }
    }
}

public class A009 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n==0){
            System.out.println("没有学生数据");
            return;
        }
        scanner.nextLine();
        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine();
            String[] parts = line.trim().split("\\s+");
            String name = parts[1];

            if (parts[0].equals("本科")) {
                int[] scores = new int[parts.length - 2];
                for (int j = 2; j < parts.length; j++) {

                    scores[j-2] = Integer.parseInt(parts[j]);
                }
                students[i] = new Undergraduate(name, scores);
            } else if (parts[0].equals("研究生")) {
                int research = Integer.parseInt(parts[2]);
                int[] scores = new int[parts.length - 3];     // 减 3，不是减 2
                for (int j = 3; j < parts.length; j++) {      // 从 3 开始，别在里面 j++
                    scores[j - 3] = Integer.parseInt(parts[j]);
                }
                students[i] = new Graduate(name, scores, research);
            }
        }
        ScoreBoard students1 = new ScoreBoard(students);
        students1.sort();
        students1.print(students);





    }
}
