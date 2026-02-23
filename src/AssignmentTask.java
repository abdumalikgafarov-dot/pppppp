public class AssignmentTask {
    private String title;
    private Course course;
    private int EstimatedHours;
    private int DaysUntilDue;
    private boolean completed;

    public AssignmentTask(String title, Course course,
                          int estimatedHours, int DaysUntilDue) {
        this.title = title;
        this.course = course;
        this.EstimatedHours = estimatedHours;
        this.DaysUntilDue = DaysUntilDue;
        this.completed = false;
    }
    public String getTitle(){
        return title;
    }
    public Course getCourse(){
        return course;
    }
    public int getEstimatedHours(){
        return EstimatedHours;
    }
    public int getDaysUntilDue(){
        return DaysUntilDue;
    }
    public boolean isCompleted() {
        return completed;
    }
    public void markCompleted(){
        completed=true;
    }
    public boolean isUrgent() {
        return DaysUntilDue <= 2 && !completed;
    }
    @Override
    public String toString(){
        return "AssignmentTask{title='" + title +
                "', course='" + course.getName() +
                "', estHours=" + EstimatedHours +
                ", dueIn=" + DaysUntilDue +
                ", completed=" + completed + "}";
    }

}
