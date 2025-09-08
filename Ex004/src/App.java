import java.util.LinkedList;

public class App {
    public static void main(String[] args) throws Exception {
        LinkedList<Integer> nums = new LinkedList<>();
        nums.addLast(2);
        nums.addLast(5);
        nums.addLast(15);
        nums.addLast(7);
        nums.addLast(4);
        nums.addLast(20);

        int sum = 0;
        int sum1 = 0;
        int evenNumbers = 0;
        for(int i = 0; i < nums.size(); i++){
            if (nums.get(i) > 10){
                System.out.println("Number greater than ten: " + nums.get(i));
                sum++;
            } 
            sum1 += nums.get(i);
            if (nums.get(i) % 2 ==0){
                evenNumbers++;
            }
        }
        System.out.println("Numbers greater than ten: " + sum);
        System.out.println("Sum of all numbers : " + sum1);
        System.out.println("Even numbers: "+ evenNumbers);

    }
}
