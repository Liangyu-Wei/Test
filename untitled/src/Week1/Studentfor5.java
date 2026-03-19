package Week1;

public class Studentfor5 {
    private String firstName;
    private String lastName;
    private String email;
    private int groupNumber;

    public Studentfor5(String firstName, String lastName, String email, int groupNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.groupNumber = groupNumber;
    }

    public int getGroupNumber() {
        return groupNumber;
    }

    public boolean less(Studentfor5 other) {
        if (other == null) {
            throw new IllegalArgumentException("other student is null");
        }
        return this.groupNumber < other.groupNumber;
    }

    @Override
    public String toString() {
        return String.format("Student{first='%s', last='%s', email='%s', group=%d}",
                firstName, lastName, email, groupNumber);
    }
}
