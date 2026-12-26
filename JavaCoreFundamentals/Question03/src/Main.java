public class Main
{
    public static void main(String[] args)
    {

    }

    public static double calculatePercentage(double obtained, double total) {

        if(!Double.isFinite(obtained) || !Double.isFinite(total))
            return Double.NaN;

        if(total <= 0.0 || obtained < 0.0) return Double.NaN;

        return (obtained / total) * 100;
    }
}
