
abstract class RobotModule {

    final int moduleId;


    RobotModule(int moduleId) {
        this.moduleId = moduleId;
    }

   
    void initialize() {
        System.out.println("Module Initialized");
        System.out.println("Module ID: " + moduleId);
    }

    abstract void execute();
}


class Navigation extends RobotModule {

    Navigation(int moduleId) {
        super(moduleId);
    }

    @Override
    void execute() {
        System.out.println("Robot Navigation Started");
    }
}


class ObjectDetection extends RobotModule {

    ObjectDetection(int moduleId) {
        super(moduleId);
    }

    @Override
    void execute() {
        System.out.println("Object Detection Started");
    }
}


class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int moduleId) {
        super(moduleId);
    }

    @Override
    void execute() {
        System.out.println("Obstacle Avoidance Started");
    }
}


class RobotDemo {

    public static void main(String[] args) {

        Navigation n = new Navigation(101);

        ObjectDetection o = new ObjectDetection(102);

        ObstacleAvoidance a = new ObstacleAvoidance(103);

        System.out.println("NAVIGATION MODULE");
        n.initialize();
        n.execute();

        System.out.println();

        System.out.println("OBJECT DETECTION MODULE");
        o.initialize();
        o.execute();

        System.out.println();

        System.out.println("OBSTACLE AVOIDANCE MODULE");
        a.initialize();
        a.execute();
    }
}
