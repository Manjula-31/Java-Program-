
abstract class RobotModule {
    final int moduleId;

    RobotModule(int id) {
        moduleId = id;
    }

    void initialize() {
        System.out.println("Module Initialized: " + moduleId);
    }

    abstract void executeOperation();
}

class Navigation extends RobotModule {

    Navigation(int id) {
        super(id);
    }

    @Override
    void executeOperation() {
        System.out.println("Robot Navigation Started");
    }
}

class ObjectDetection extends RobotModule {

    ObjectDetection(int id) {
        super(id);
    }

    @Override
    void executeOperation() {
        System.out.println("Object Detection Started");
    }
}

class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int id) {
        super(id);
    }

    @Override
    void executeOperation() {
        System.out.println("Obstacle Avoidance Activated");
    }
}

public class RobotControl {
    public static void main(String[] args) {

        RobotModule r;

        r = new Navigation(101);
        r.initialize();
        r.executeOperation();

        System.out.println();

        r = new ObjectDetection(102);
        r.initialize();
        r.executeOperation();

        System.out.println();

        r = new ObstacleAvoidance(103);
        r.initialize();
        r.executeOperation();
    }
}
