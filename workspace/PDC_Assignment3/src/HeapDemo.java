import mpi.MPI;

public class HeapDemo {

    public static void main(String[] args)
            throws Exception {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();

        Runtime runtime = Runtime.getRuntime();

        long totalMemory =
                runtime.totalMemory() / (1024 * 1024);

        long maxMemory =
                runtime.maxMemory() / (1024 * 1024);

        long freeMemory =
                runtime.freeMemory() / (1024 * 1024);

        System.out.println(
            "Rank: " + rank
            + " | Allocated Heap: " + totalMemory + " MB"
            + " | Maximum Heap: " + maxMemory + " MB"
            + " | Free Heap: " + freeMemory + " MB"
        );

        MPI.Finalize();
    }
}