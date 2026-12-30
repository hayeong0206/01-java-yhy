package ch08.For;

public class ForSolve {
    public static void main(String[] args) {
        int sum=0, oddSum=0, evenSum = 0;
        // 1-100 합계
        for(int i = 1; i<=100; i++){
            sum += i;
        }

        // 1-100 홀수 합계
        for(int i = 1; i<=100; i+=2){
            oddSum += i;
        }

        // 1-100 짝수 합계
        for(int i = 2; i<=100; i +=2){
            evenSum += i;
        }

        System.out.println("1~100의 합: "+ sum+ ", 1~100의 홀수 합: "+ oddSum + ", 1~100의 짝수 합: "+ evenSum);
    }
}