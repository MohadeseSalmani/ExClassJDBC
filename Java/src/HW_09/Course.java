package HW_09;

    public class Course {
        private int id;
        private String title;
        private String department;
        private int credits;

        public Course(int id, int credits, String department, String title) {
            this.id = id;
            this.credits = credits;
            this.department = department;
            this.title = title;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getDepartment() {
            return department;
        }

        public void setDepartment(String department) {
            this.department = department;
        }

        public int getCredits() {
            return credits;
        }

        public void setCredits(int credits) {
            this.credits = credits;
        }
    }
