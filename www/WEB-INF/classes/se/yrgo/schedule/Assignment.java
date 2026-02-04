package se.yrgo.schedule;

/**
 * Represents an assignment for at substitute teacher,
 * with information on the date of the assignment (including
 * start time), the teacher's name and the school of the
 * assignment (the school where the teacher should teach).
 */
public class Assignment {
    private final Substitute teacher;
    private final String date;
    private final School school;

    /**
     * Creates a new Assignment
     *
     * @param teacher This assignment's teacher's name
     * @param date    The date of this Assignment
     * @param school  The school of this Assignment
     */

    public Assignment(Substitute teacher, String date, School school) {
        this.teacher = teacher;
        this.date = date;
        this.school = school;
    }

    /**
     * Returns this Assignment's teacher's name
     *
     * @return This Assignment's teacher's name
     */

    public Substitute getTeacher() {
        return teacher;
    }

    /**
     * Returns the date of this Assignment
     *
     * @return The date of this Assignment
     */
    public String getDate() {
        return date;
    }

    /**
     * Returns this Assignment's school
     *
     * @return This Assignment's school
     */

    public School getSchool() {
        return school;
    }

    /**
     * This Assignment, represented as a String
     *
     * @return This Assignment represented as a String
     */
    @Override
    public String toString() {
        return date + " (" + teacher.getName() + ")" + " at " + school.getName() + ", " + school.getAddress();
    }
}
