
    public class Staff extends Person {
        public Staff(String name, int steps, double sleep, double water) {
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