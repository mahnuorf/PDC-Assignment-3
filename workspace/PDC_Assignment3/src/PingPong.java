import mpi.MPI;

public class PingPong {

    public static void main(String[] args)
            throws Exception {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        if (size != 2) {

            if (rank == 0) {
                System.out.println(
                    "Error: Exactly two processes required."
                );
            }

            MPI.Finalize();
            return;
        }

        int[] counter = new int[1];
        counter[0] = 0;

        if (rank == 0) {

            while (counter[0] < 10) {

                System.out.println(
                    "Process 0 sends: " + counter[0]
                );

                MPI.COMM_WORLD.Send(
                    counter, 0, 1, MPI.INT, 1, 100
                );

                MPI.COMM_WORLD.Recv(
                    counter, 0, 1, MPI.INT, 1, 101
                );

                System.out.println(
                    "Process 0 receives: " + counter[0]
                );
            }

        } else if (rank == 1) {

            while (counter[0] < 10) {

                MPI.COMM_WORLD.Recv(
                    counter, 0, 1, MPI.INT, 0, 100
                );

                System.out.println(
                    "Process 1 receives: " + counter[0]
                );

                counter[0]++;

                System.out.println(
                    "Process 1 sends: " + counter[0]
                );

                MPI.COMM_WORLD.Send(
                    counter, 0, 1, MPI.INT, 0, 101
                );
            }
        }

        System.out.println(
            "Process " + rank
            + " finished with counter: " + counter[0]
        );

        MPI.Finalize();
    }
}