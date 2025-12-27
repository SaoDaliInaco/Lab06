/**
 * -----------------------------------------------------
 * Class Name : Subject
 * Description : Represents a subject in Year 2 program
 * Author : Inaco
 * Created Date : 2025-01-26
 * -----------------------------------------------------
 */
public class Subject {

    // Constant (allowed global variable)
    public static final int MAX_CREDIT = 5;

    // Attributes (private – best practice)
    private String subjectCode;
    private String subjectName;
    private int credit;

    // Constructor
    public Subject(String subjectCode, String subjectName, int credit) {
        this.subjectCode = subjectCode;
        setName(subjectName); // reuse validation
        this.credit = credit;
    }

    // Getter methods
    public String getSubjectCode() {
        return subjectCode;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public int getCredit() {
        return credit;
    }

    // Setter with exception (Task 3)
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Subject name cannot be null or empty.");
        }
        this.subjectName = name;
    }
}
