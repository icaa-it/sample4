public class Student {
    private final int student_id;
    private final String first_name;
    private final String last_name;

    // Private constructor - only accessible by the Builder
    private Student(Builder builder) {
        this.student_id = builder.student_id;
        this.first_name = builder.first_name;
        this.last_name = builder.last_name;
    }

    // Getters
    public int getStudentId() { return student_id; }
    public String getFirstName() { return first_name; }
    public String getLastName() { return last_name; }

    // Static Builder Class
    public static class Builder {
        private int student_id;
        private String first_name;
        private String last_name;

        public Builder setStudentId(int student_id) {
            this.student_id = student_id;
            return this;
        }

        public Builder setFirstName(String first_name) {
            this.first_name = first_name;
            return this;
        }

        public Builder setLastName(String last_name) {
            this.last_name = last_name;
            return this;
        }

        public Student build() {
            return new Student(this);
        }
    }
}