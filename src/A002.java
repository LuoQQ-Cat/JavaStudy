import java.util.Scanner;

public class A002 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       int num = init_num(scanner);
       int[] list = init_list(scanner,num);
       sort(num,list);
       print(list);





    }
//    输入人数
    public static int init_num(Scanner scanner){

        int num;
        while (true){
            if (scanner.hasNextInt()){

               num = scanner.nextInt();
                if (num<=0){
                    System.out.println("原地重输");

                    continue;
                }
                break;
            }else {
                System.out.println("原地重输");
                scanner.next();
            }


        }
        return  num;
    }
//   初始化分数数组
    public static int[] init_list(Scanner scanner,int num){


        int[] scores = new int[num];
        for (int i = 0; i < num; i++) {
            while (true){
                if (scanner.hasNextInt()){
                    scores[i] = scanner.nextInt();
                    if (scores[i]<0||scores[i]>100){
                        System.out.println("原地重输");

                        continue;
                    }
                    break;
                }else {
                    System.out.println("原地重输");
                    scanner.next();
                }


            }

        }
        return scores;
    }
//   分数数组进行排序
    public static void sort(int num,int[] list){
        for (int i = 0; i < num-1; i++) {
            for (int j = 0; j < num-i-1; j++) {
                if (list[j]>list[j+1]){
                    int temp = list[j];
                    list[j] = list[j+1];
                    list[j+1] = temp;
                }

            }
        }

    }
//   打印结果
    public static void print(int[] list){
        int sum = 0;
        int count = 0;
        for(int score:list){
            sum+=score;
            if (score>=60){
                count++;
            }
        }
        System.out.print("平均分：");
        System.out.printf("%.2f",(double)sum/list.length );
        System.out.println();
        System.out.println("最高分："+list[list.length-1]);
        System.out.println("最低分："+list[0]);
        System.out.print("及格率：");
        System.out.printf("%.1f%%",(double)count/list.length*100);
        System.out.println();
        System.out.print("降序：");
        for (int i = list.length-1; i >= 0; i--) {
            System.out.print(list[i]+" ");
        }
        System.out.println();
    }
}
