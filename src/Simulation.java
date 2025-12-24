public class Simulation {

    private TrafficLight currentLight;

    public Simulation(TrafficLight startLight) {
        currentLight = startLight;
    }

    public void changeColor() {
        switch (currentLight) {
            case RED:
                currentLight = TrafficLight.YELLOW;
                break;

            case YELLOW:
                currentLight = TrafficLight.GREEN;
                break;

            case GREEN:
                currentLight = TrafficLight.RED;
                break;
        }
    }

    @Override
    public String toString() {
        return "Traffic light is: " + currentLight;
    }
}
