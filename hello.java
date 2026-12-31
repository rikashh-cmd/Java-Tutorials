public class StudentRecord {
    public static void main(String[] args) {
        String record = "S0001,Nimal,67,76";
        String[] fields = record.split(",");

        String summary = String.format(
            "ID: %s | Name: %-10s | Marks: %s, %s",
            fields[0], fields[1], fields[2], fields[3]
        );

        System.out.println(summary);
    }
}