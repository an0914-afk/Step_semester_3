package string.assigment_problems;

public class M1ExamSeatDuplicationChecker {
    public static void checkDuplicateSeats(int[] seatNumbers) {
        boolean duplicateFound = false;

        for (int index = 0; index < seatNumbers.length; index++) {
            for (int nextIndex = index + 1; nextIndex < seatNumbers.length; nextIndex++) {
                if (seatNumbers[index] == seatNumbers[nextIndex]) {
                    boolean alreadyReported = false;
                    for (int previousIndex = 0; previousIndex < index; previousIndex++) {
                        if (seatNumbers[previousIndex] == seatNumbers[index]) {
                            alreadyReported = true;
                            break;
                        }
                    }
                    if (!alreadyReported) {
                        System.out.println("Duplicate Seat Number Found: " + seatNumbers[index]);
                        duplicateFound = true;
                    }
                    break;
                }
            }
        }

        if (!duplicateFound) {
            System.out.println("No Duplicate Seats Found");
        }
    }

    public static void main(String[] args) {
        int[] seatNumbers = {101, 102, 103, 102, 105};
        checkDuplicateSeats(seatNumbers);
    }
}
