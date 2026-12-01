public class Sum {
    public static void main(String[] args) {
        int ans = Digitsum(16931);
        System.out.println(ans);
        // int ans = sum(5);
        // System.out.println(ans);
    }
    static int sum(int n){
        if ( n <= 1 ){
            return 1;
        }
        return n + sum( n - 1 );
    }
    static int Digitsum(int n){
        if ( n == 0 ){
            return 0;
        }
        return (n % 10) + Digitsum(n / 10);
    }
}
