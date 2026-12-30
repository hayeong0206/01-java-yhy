package ch08.For;

// 첫달에 1원을 받고 매달 두배씩 받을 때
// 3년째 되는 달에는 얼마를 받는가?
public class ForSalaryTest {
    public static void main(String[] args) {
        long salary = 1; // 월급

        for(int i = 1; i<36; i++){
            salary *= 2;
            System.out.println(i+ "개월차 급여: " + salary);
        }

        System.out.println("3년 째의 급여: " + salary);
    }
}
