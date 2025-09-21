public class BoxWeight extends Box {
    private float weight;

    public BoxWeight() {
        super();
        this.weight = 0;
    }

    public BoxWeight(float width, float height, float depth, float weight) {
        super(width, height, depth);
        this.weight = weight;
    }

    public BoxWeight(BoxWeight other) {
        super(other);
        this.weight = other.weight;
    }

    public float getWeight() {
        return weight;
    }

    public void setWeight(float weight) {
        this.weight = weight;
    }

    public void displayWeight() {
        System.out.println("Weight of the box is: " + weight);
    }
}
