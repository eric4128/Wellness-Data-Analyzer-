public class Teacher extends Person {


    public Teacher(String name, int steps, double sleep, double water) {

        super(name, steps, sleep, water);
    }

    @Override
    public double calculateWellnessScore() {
        return 0;
    }

    @Override
    public String getRole() {
        return "";
    }

}