import java.time.LocalDateTime;
import java.util.*;

class Person implements Identifiable, Nameable{
    private int id;
    private String name;

    public Person() {
    }

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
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
}

class Student extends Person {
    private Set<String> skills = new HashSet<>();
    private Set<String> enrolledCourses = new HashSet<>();

    public Student() {
        super();
    }

    public Student(int id, String name) {
        super(id, name);
    }


    public Student(int id, String name, Set<String> skills, Set<String> enrolledCourses) {
        super(id, name);
        this.skills = skills;
        this.enrolledCourses = enrolledCourses;
    }

    public Set<String> getSkills() {
        return skills;
    }

    public void setSkills(Set<String> skills) {
        this.skills = skills;
    }

    public Set<String> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(Set<String> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }
}

class Trainer extends Person {
    private Set<String> expertise = new HashSet<>();

    public Trainer() {
        super();
    }

    public Trainer(int id, String name) {
        super(id, name);
    }

    public Trainer(int id, String name, Set<String> expertise) {
        super(id, name);
        this.expertise = expertise;
    }

    public Set<String> getExpertise() {
        return expertise;
    }

    public void setExpertise(Set<String> expertise) {
        this.expertise = expertise;
    }
}

abstract class Course implements Nameable {
    private String courseCode;
    private String title;
    private int capacity;
    private List<Module> modules = new ArrayList<>();
    private TreeMap<LocalDateTime,Session> schedule = new TreeMap<>();

    public Course() {
    }

    public Course(String courseCode, String title, int capacity) {
        this.courseCode = courseCode;
        this.title = title;
        this.capacity = capacity;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getName() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public List<Module> getModules() {
        return modules;
    }

    public void addModule(Module module) {
        this.modules.add(module);
    }

    public TreeMap<LocalDateTime, Session> getSchedule() {
        return schedule;
    }

    public void addSession(LocalDateTime dateTime, Session session) {
        this.schedule.put(dateTime, session);
    }
}

class OnlineCourse extends Course {
    private String platform;

    public OnlineCourse() {
        super();
    }

    public OnlineCourse(String courseCode, String title, int capacity, String platform) {
        super(courseCode, title, capacity);
        this.platform = platform;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }
}

class InPersonCourse extends Course {
    private String room;

    public InPersonCourse() {
        super();
    }

    public InPersonCourse(String courseCode, String title, int capacity, String room) {
        super(courseCode, title, capacity);
        this.room = room;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }
}

class Module {
    private String title;
    private int duration;

    public Module() {
    }

    public Module(String title, int duration) {
        this.title = title;
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}

class Session {
    private LocalDateTime dateTime;
    private String topic;

    public Session() {
    }

    public Session(LocalDateTime dateTime, String topic) {
        this.dateTime = dateTime;
        this.topic = topic;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }
}

class Enrollment {
    private int studentId;
    private String courseCode;
    private String status;
    private int grade;

    public Enrollment() {
    }

    public Enrollment(int studentId, String courseCode, String status, int grade) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.status = status;
        this.grade = grade;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }
}

interface Identifiable {
    int getId();
}

interface Nameable {
    String getName();
}

class CourseNotFoundException extends Exception {
    public CourseNotFoundException(String message) {
        super(message);
    }
}

class CapacityExceededException extends Exception {
    public CapacityExceededException(String message) {
        super(message);
    }
}

class DuplicateEnrollmentException extends Exception {
    public DuplicateEnrollmentException(String message) {
        super(message);
    }
}

class InvalidGradeException extends Exception {
    public InvalidGradeException(String message) {
        super(message);
    }
}

class TrainingManagementSystem {
    private Map<Integer, Student> students = new HashMap<>();
    private Map<Integer, Trainer> trainers = new HashMap<>();
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Set<Enrollment>> enrollments = new HashMap<>();

    public void registerStudent(Student student) {
        students.put(student.getId(), student);
    }

    public void registerTrainer(Trainer trainer) {
        trainers.put(trainer.getId(), trainer);
    }

    public void addCourse(Course course) {
        courses.put(course.getCourseCode(), course);
        enrollments.put(course.getCourseCode(), new HashSet<>());
    }


    public void enrollStudent(int studentId, String courseCode)
            throws CourseNotFoundException, DuplicateEnrollmentException, CapacityExceededException {

        Course course = courses.get(courseCode);

        if (course == null) {
            throw new CourseNotFoundException("Course " + courseCode + " does not exist.");
        }

        Set<Enrollment> courseEnrollments = enrollments.get(courseCode);
        for (Enrollment e : courseEnrollments) {
            if (e.getStudentId() == studentId) {
                throw new DuplicateEnrollmentException("Student is already enrolled in " + courseCode);
            }
        }

        if (courseEnrollments.size() >= course.getCapacity()) {
            throw new CapacityExceededException("Course capacity reached for " + courseCode);
        }

        Enrollment newEnrollment = new Enrollment(studentId, courseCode, "Enrolled", 0);
        courseEnrollments.add(newEnrollment);

        Student student = students.get(studentId);
        student.getEnrolledCourses().add(courseCode);
    }

    public void assignGrade(int studentId, String courseCode, int grade) throws InvalidGradeException {
        if (grade < 0 || grade > 100) {
            throw new InvalidGradeException("Grade must be between 0 and 100");
        }

        Set<Enrollment> courseEnrollments = enrollments.get(courseCode);
        if (courseEnrollments == null) {
            return;
        }

        for (Enrollment e : courseEnrollments) {
            if (e.getStudentId() == studentId) {
                e.setGrade(grade);
                return;
            }
        }
    }


}

public class Main {
    public static void main(String[] args) {
        TrainingManagementSystem tms = new TrainingManagementSystem();

        Student s1 = new Student(1, "Asif");
        Student s2 = new Student(2, "Reena");
        Student s3 = new Student(3, "Zara");

        tms.registerStudent(s1);
        tms.registerStudent(s2);
        tms.registerStudent(s3);

        Course javaCourse = new OnlineCourse("C101", "Java Bootcamp", 2, "Zoom");
        tms.addCourse(javaCourse);

        javaCourse.addModule(new Module("OOP", 120));
        javaCourse.addModule(new Module("Collections", 180));

        javaCourse.addSession(LocalDateTime.of(2025, 1, 10, 10, 0),
                new Session(LocalDateTime.of(2025, 1, 10, 10, 0), "Introduction"));

        javaCourse.addSession(LocalDateTime.of(2025, 1, 12, 10, 0),
                new Session(LocalDateTime.of(2025, 1, 12, 10, 0), "OOP"));

        try {
            tms.enrollStudent(1, "C101");
            tms.enrollStudent(2, "C101");
            // This third enrollment should throw CapacityExceededException
            tms.enrollStudent(3, "C101");
        } catch (Exception e) {
            System.out.println("Enrollment Error: " + e.getMessage());
        }

        try {
            tms.assignGrade(1, "C101", 95);
            tms.assignGrade(2, "C101", 88);
        } catch (Exception e) {
            System.out.println("Grade Error: " + e.getMessage());
        }
    }
}
