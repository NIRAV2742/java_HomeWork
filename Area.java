class Area {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage:");
            System.out.println("For Circle: java Area circle <radius>");
            System.out.println("For Rectangle: java Area rectangle <length> <breadth>");
            return;
        }

        String shape = args[0].toLowerCase();

        switch (shape) {
            case "circle":
                if (args.length != 2) {
                    System.out.println("Please provide radius for circle.");
                    return;
                }
                double radius = Double.parseDouble(args[1]);
                double circleArea = Math.PI * radius * radius;
                System.out.println("Area of Circle = " + circleArea);
                break;

            case "rectangle":
                if (args.length != 3) {
                    System.out.println("Please provide length and breadth for rectangle.");
                    return;
                }
                double length = Double.parseDouble(args[1]);
                double breadth = Double.parseDouble(args[2]);
                double rectArea = length * breadth;
                System.out.println("Area of Rectangle = " + rectArea);
                break;

            default:
                System.out.println("Unknown shape. Use 'circle' or 'rectangle'.");
        }
    }
}
