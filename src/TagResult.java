public class TagResult {

    private String tag;
    private int frequency;

    public TagResult(String tag, int frequency) {
        this.tag = tag;
        this.frequency = frequency;
    }

    public String getTag() {
        return tag;
    }

    public int getFrequency() {
        return frequency;
    }

    @Override
    public String toString() {
        return tag + " : " + frequency;
    }
}
