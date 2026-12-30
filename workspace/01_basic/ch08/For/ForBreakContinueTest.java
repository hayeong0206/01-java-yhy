package ch08.For;

public class ForBreakContinueTest {
    public static void main(String[] args) {
        // continue를 이용한 홀수 합계
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            // 짝수일때 sum을 누적하지 않는다.
            if(i % 2 == 0){
                continue; // 밑에 남아있는 코드를 수행하지 않고 다음 반복 사이클로 진행
            }
            sum += i;
        }

        System.out.println("1~100 홀수 합계: "+ sum);

        //1~100 합계
        sum = 0;
        int num =1;
        while(true){
            sum += num;
            num++;
            if(num > 100){
                break; // while문 중단
            }
        }

        System.out.println("1~100 합계: "+ sum);
    }
}
