package ch05.Scanner;

import java.util.Scanner;

// 완성본은 ch05.Scanner.ScannerSolve.java로 작성하세요.
public class ScannerSolve {
    public static void main(String[] args) {
        System.out.println("=== [문제 1] Scanner로 두 수의 합계와 평균 출력 ===");
        Scanner scanner = new Scanner(System.in);

        // [문제 1] 사용자에게 이름(문자열), 국어 점수(정수), 영어 점수(정수)를 입력받아
        // 이름, 총점, 평균(소수 첫째 자리)을 출력하세요.
        // 힌트: nextLine(), nextInt(), System.out.printf()를 활용하세요.
        // 예상 출력 (입력 예: 하루, 90, 85):
        // 하루님의 총점: 175, 평균: 87.5

        // 이곳에 코드를 작성하세요.
        System.out.print("이름: ");
        String name = scanner.nextLine();

        System.out.print("국어 점수: ");
        int korScore = scanner.nextInt();

        System.out.print("영어 점수: ");
        int engScore = scanner.nextInt();

        int sum = korScore + engScore;
        double avg = (double) sum / 2;
        // int/int 할 경우 결과도 int 로 나오게 됨 -> 둘 중에 하나를 double 로 설정해줘야 함. 나머지 자동으로 형 변환
        // (double)sum / 2 or sum / 2.0

        System.out.printf("%s님의 총점 : %d, 평균: %.1f", name, sum, avg);

        scanner.close();
    }
}
