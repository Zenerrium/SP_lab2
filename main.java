public class Main {

    static class AnimalThread extends Thread {
        private final String animalName;
        private int priority; 
        private int meters = 0;
        public static final int DISTANCE = 100;
        public AnimalThread(String animalName, int priority) {
            super(animalName);
            this.animalName = animalName;
            this.priority = priority;
            setPriority(priority);
        }
        @Override
        public void run() {
            while (meters < DISTANCE) {
                meters++;

                double sum = 0;
                for (int i = 0; i < 1_000_000; i++) {
                    sum += Math.sqrt(i);
                }

                System.out.println(animalName + " пробежал: " + meters + " м (приоритет: " + getPriority() + ")");
            }
            System.out.println(animalName + " финишировал");
        }

        public int getMeters() {
            return meters;
        }
    }

    public static void main(String[] args) throws InterruptedException {

        System.out.println("1ый забег");

        AnimalThread rabbit1 = new AnimalThread("Кролик", Thread.MAX_PRIORITY);
        AnimalThread turtle1 = new AnimalThread("Черепаха", Thread.MIN_PRIORITY);

        rabbit1.start();
        turtle1.start();

        rabbit1.join();
        turtle1.join();

        System.out.println("Победитель 1го забега: " + (rabbit1.getMeters() >= AnimalThread.DISTANCE ? "Кролик" : "Черепаха"));
        System.out.println();

        System.out.println("2ой забег");

        AnimalThread rabbit = new AnimalThread("Кролик", Thread.NORM_PRIORITY);
        AnimalThread turtle = new AnimalThread("Черепаха", Thread.NORM_PRIORITY);

        rabbit.start();
        turtle.start();

        while (rabbit.isAlive() && turtle.isAlive()) {

            int rMeters = rabbit.getMeters();
            int tMeters = turtle.getMeters();

            if (tMeters < rMeters) {
                if (rabbit.getPriority() > Thread.MIN_PRIORITY)
                    rabbit.setPriority(rabbit.getPriority() - 1);
                if (turtle.getPriority() < Thread.MAX_PRIORITY)
                    turtle.setPriority(turtle.getPriority() + 1);

            } 
            else if (rMeters < tMeters) {
                if (turtle.getPriority() > Thread.MIN_PRIORITY)
                    turtle.setPriority(turtle.getPriority() - 1);
                if (rabbit.getPriority() < Thread.MAX_PRIORITY)
                    rabbit.setPriority(rabbit.getPriority() + 1);
            }

            Thread.sleep(50);
        }

        rabbit.join();
        turtle.join();
        System.out.println("забеги завершены");
    }
}
