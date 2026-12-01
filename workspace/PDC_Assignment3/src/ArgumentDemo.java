import mpi.MPI;

public class ArgumentDemo {

    public static void main(String[] args)
            throws Exception {

        String[] appArgs = MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();

        if (appArgs.length != 2) {

            if (rank == 0) {
                System.out.println(
                    "Usage: ArgumentDemo <base> <multiplier>"
                );
            }

            MPI.Finalize();
            return;
        }

        int base = Integer.parseInt(appArgs[0]);
        int multiplier = Integer.parseInt(appArgs[1]);

        int result = (base + rank) * multiplier;

        System.out.println(
            "Rank: " + rank
            + " | Base: " + base
            + " | Multiplier: " + multiplier
            + " | Result: " + result
        );

        MPI.Finalize();
    }
}