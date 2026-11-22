import java.util.*;
//import java.util.stream.Collectors;
//        List<Integer>  list2 = Arrays.stream(list).boxed().collect(Collectors.toList());
//        Collections.sort(list2,Collections.reverseOrder());

public class A001 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int std_num = scanner.nextInt();
        int sum = 0;
        int max_score = Integer.MIN_VALUE;
        int min_score = Integer.MAX_VALUE;
        int sign = 0;
        int[] list = new int[std_num];
        for (int i = 0; i < std_num; i++) {
            int score = scanner.nextInt();
            list[i] = score;
            sum+=score;
            if (score>max_score){
                max_score = score;
            }
            if (score < min_score){
                min_score = score;
            }
            if (score >= 60){
                sign++;
            }
        }
        double avg = (double) sum/std_num;
        double percentage  = (double) sign/std_num;
        for (int i = 0; i < std_num; i++) {
            for (int j = 0;j<std_num-1-i;j++){
                if (list[j]>list[j+1]){
                    int temp = list[j];
                    list[j] = list[j+1];
                    list[j+1] = temp;
                }
            }
        }
        System.out.print("平均分：");
        System.out.printf("%.2f",avg);
        System.out.println();
        System.out.println("最高分："+max_score);
        System.out.println("最低分："+min_score);
        System.out.print("及格率：");
        System.out.printf("%.1f%%",percentage*100);
        System.out.println();
        System.out.print("降序：");
        for (int i = std_num-1; i >= 0; i--) {
            System.out.print(list[i]+" ");
        }









    }


}
