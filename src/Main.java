public class Main {

    public static void main(String[] args) {

        Simulation sim = new Simulation(TrafficLight.RED);

        for (int i = 0; i < 6; i++) {
            System.out.println(sim);
            sim.changeColor();
        }
    }
}
