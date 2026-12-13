class Student {                       // 父类
    private String name;
    private int[] scores;

    Student(String name, int[] scores) {
        this.name = name;
        this.scores = scores;
    }
    String getName() { return name; }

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
}

public class A009 {
    public static void main(String[] args) {
        Student a = new Undergraduate("张三", new int[]{90, 85, 78});
        Student b = new Graduate("李四", new int[]{85, 90, 78}, 88);
        System.out.println(a.getName() + " " + a.rankScore());
        System.out.println(b.getName() + " " + b.rankScore());
    }
}