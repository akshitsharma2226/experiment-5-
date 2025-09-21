public class BoxWeightDemo {
    public static void main(String[] args) {
        BoxWeight box1 = new BoxWeight();
        box1.displayVolume();
        box1.displayWeight();

        BoxWeight box2 = new BoxWeight(2.5f, 3.0f, 4.0f, 10.5f);
        box2.displayVolume();
        box2.displayWeight();

        BoxWeight box3 = new BoxWeight(box2);
        box3.displayVolume();
        box3.displayWeight();

        box3.setWidth(5.0f);
        box3.setHeight(6.0f);
        box3.setDepth(7.0f);
        box3.setWeight(20.0f);
        System.out.println("akshit sharma 24csu363");
        System.out.println("\nAfter modifying box3:");
        box3.displayVolume();
        box3.displayWeight();
    }
}
