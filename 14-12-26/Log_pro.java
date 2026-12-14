import java.util.Arrays;

class Log_pro {

    public static void main(String[] args) {

        double[] samples = {10.5, 20.5, 30.5, 40.5};

        int start = 1;
        int end = 6;

        if (start < 0 || start > end || start > samples.length) {
            throw new IllegalArgumentException("Invalid range");
        }

        double[] result = Arrays.copyOfRange(samples, start, end);

        System.out.println(Arrays.toString(result));
    }
}