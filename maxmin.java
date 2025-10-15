import java.util.Scanner;

public class maxmin {   // ← 클래스 이름 변경됨
    // 재귀호출을 이용한 최대공약수 함수
    static int gcd(int m, int n) {
        if (n == 0) {     // 종료 조건: 나머지가 0이면 m이 최대공약수
            return m;
        } else {
            return gcd(n, m % n);   // 재귀 호출
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("두 수를 입력하세요: ");
        int m = sc.nextInt();
        int n = sc.nextInt();

        int result = gcd(m, n);
        System.out.println("두 수의 최대공약수는 " + result + "입니다.");
    }
}
