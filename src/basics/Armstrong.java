package basics;

public class Armstrong {
	
    public static void main(String[] args) {
    	
        int n = 153;
        int digits = String.valueOf(n).length();
        int sum = 0;
        for (int t = n; t > 0; t /= 10) {
            sum += (int) Math.pow(t % 10, digits);
        }
        System.out.println(sum == n ? "Armstrong" : "Not Armstrong");
    }
}
