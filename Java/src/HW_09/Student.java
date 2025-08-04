package HW_09;

public class Student {

        private int id;
        private String name;
        private String major;
        private int year;
        private double gpa;

        public Student(int id, String name, String major, int year, double gpa) {
                this.id = id;
                this.name = name;
                this.major = major;
                this.year = year;
                this.gpa = gpa;
        }

        public int getId() {
                return id;
        }

        public void setId(int id) {
                this.id = id;
        }

        public String getName() {
                return name;
        }

        public void setName(String name) {
                this.name = name;
        }

        public String getMajor() {
                return major;
        }

        public void setMajor(String major) {
                this.major = major;
        }

        public int getYear() {
                return year;
        }

        public void setYear(int year) {
                this.year = year;
        }

        public double getGpa() {
                return gpa;
        }

        public void setGpa(double gpa) {
                this.gpa = gpa;
        }
}
