public class Patient {
    private String id;
    private String name;
    private int age;
    private int severity;
    public Patient(String id, String name, int age, int severity) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.severity = severity;
    }
    public Patient(Patient other) {
        this.id = other.id;
        this.name = other.name;
        this.age = other.age;
        this.severity = other.severity;
    }
    public String getId()       { return id; }
    public String getName()     { return name; }
    public int    getAge()      { return age; }
    public int    getSeverity() { return severity; }
    public void setName(String name)         { this.name = name; }
    public void setAge(int age)              { this.age = age; }
    public void setSeverity(int severity)    { this.severity = severity; }
    @Override
    public String toString() {
        String level;
        switch (severity) {
            case 1: level = "CRITICAL";  break;
            case 2: level = "SEVERE";    break;
            case 3: level = "MODERATE";  break;
            case 4: level = "MILD";      break;
            default: level = "MINOR";   break;
        }
        return String.format("[ID: %s | Name: %-15s | Age: %2d | Severity: %d (%s)]",
                id, name, age, severity, level);
    }
}