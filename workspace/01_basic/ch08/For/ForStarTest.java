package ch08.For;

public class ForStarTest {
    public static void main(String[] args) {
        star1();
        System.out.println();
        star2();
        System.out.println();
        star3();
        System.out.println();
        star4();



    }
    // *****
    // *****
    // *****
    // *****
    // *****
    static void star1() {

        for( int i = 0; i < 5; i++ ) {
            for( int j = 0; j < 5; j++ ) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // *
    // **
    // ***
    // ****
    // *****
    static void star2() {

        for( int i = 0; i < 5; i++ ) {
            for( int j = 0; j < i+1; j++ ) {
                System.out.print("*");
            }
            System.out.println();
        }

    }

    // *****
    // ****
    // ***
    // **
    // *
    static void star3() {

        for( int i = 0; i < 5; i++ ) {
            for( int j = 0; j < 5-i; j++ ) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    //     *
    //    **
    //   ***
    //  ****
    // *****
    static void star4() {

        for( int i = 0; i < 5; i++ ) {
            for( int j = 0; j <4-i; j++ ) {
                System.out.print(" "); // 스페이스 4, 3, 2, 1, 0
            }
            for( int j = 0; j < i+1; j++ ) {
                System.out.print("*"); // * 1, 2, 3, 4, 5
            }
            System.out.println();
        }

    }

}
