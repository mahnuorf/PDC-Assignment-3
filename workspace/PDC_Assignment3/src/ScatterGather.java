import mpi.MPI;
import java.util.Arrays;

public class ScatterGather {

    public static void main(String[] args)
            throws Exception {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        if (size != 4) {

            if (rank == 0) {
                System.out.println(
                    "Error: Exactly four processes required."
                );
            }

            MPI.Finalize();
            return;
        }

        int unitSize = 4;

        int[] originalArray = new int[16];
        int[] localArray = new int[unitSize];
        int[] finalArray = new int[16];

        if (rank == 0) {

            for (int i = 0; i < 16; i++) {
                originalArray[i] = i + 1;
            }

            System.out.println(
                "Original Array: "
                + Arrays.toString(originalArray)
            );
        }

        MPI.COMM_WORLD.Scatter(
            originalArray,
            0,
            unitSize,
            MPI.INT,
            localArray,
            0,
            unitSize,
            MPI.INT,
            0
        );

        System.out.println(
            "Rank " + rank + " received: "
            + Arrays.toString(localArray)
        );

        for (int i = 0; i < unitSize; i++) {
            localArray[i] = localArray[i] * 2;
        }

        System.out.println(
            "Rank " + rank + " doubled: "
            + Arrays.toString(localArray)
        );

        MPI.COMM_WORLD.Gather(
            localArray,
            0,
            unitSize,
            MPI.INT,
            finalArray,
            0,
            unitSize,
            MPI.INT,
            0
        );

        if (rank == 0) {

            System.out.println(
                "Final Gathered Array: "
                + Arrays.toString(finalArray)
            );
        }

        MPI.Finalize();
    }
}