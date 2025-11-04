public class Thesis<A extends Student, B extends Person> implements Comparable<Thesis<A,B>> {
    private String topic;
    private A student;
    private B supervisor;

    public Thesis(String topic, A student, B supervisor) {
        this.topic = topic;
        this.student = student;
        this.supervisor = supervisor;
    }
    public String getTopic() {
        return topic;
    }
    public void setTopic(String topic) {
        topic = topic;
    }
    public A getStudent() {
        return student;
    }
    public void setStudent(A student) {
        this.student = student;
    }
    public B getSupervisor() {
        return supervisor;
    }
    public void setSupervisor(B supervisor) {
        this.supervisor = supervisor;
    }
    @Override
    public int compareTo(Thesis<A,B> o) {
        return this.getTopic().compareTo(o.getTopic());
    }
    @Override
    public String toString() {
        return "Topic: " + topic + "\n" +
                "   Student: " + student.getFullName() + "\n" +
                "   Supervisor: " + supervisor.getFullName() + "\n";
    }
}
