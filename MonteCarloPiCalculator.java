import java.util.Random;

/**
 * A Monte Carlo based pi calculator.
 * nbrOfPoints must be divisible by nbrOfCores.
 */
public class MonteCarloPiCalculator {
    private static final int nbrOfPoints = 10_000_000;
    private static final int nbrOfCores = 4;
    
    private static volatile long totalNbrInside = 0;

    public static void main(String[] args) {
        try {
            double piApprox = 4 * nbrInsideQuarterUnitCircle() / (double) nbrOfPoints;
            System.out.println(piApprox);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static long nbrInsideQuarterUnitCircle() throws InterruptedException {

        Random rand = new Random();
        Thread[] threads = new Thread[nbrOfCores];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                    long nbrInside = 0;
                    for (int j = 0; j < nbrOfPoints/nbrOfCores; j++) {
                        double x = rand.nextDouble();
                        double y = rand.nextDouble();
                        if (Math.hypot(x, y) < 1) {
                            nbrInside++;
                        }
                    }
                    totalNbrInside += nbrInside;
                });
            threads[i].start();
        }
        
        for (Thread t : threads) {
            t.join();
        }
        
        return totalNbrInside;
    }

}