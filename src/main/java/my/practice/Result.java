package my.practice;

public sealed interface Result permits Success, Failure {
    String result();
}
record Success () implements Result{
    @Override
    public String result() {
        return "Success.";
    }
}
record Failure () implements Result{
    @Override
    public String result() {
        return "Failure.";
    }
}