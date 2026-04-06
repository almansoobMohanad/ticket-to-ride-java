package Map;

public record City(String name) {

    @Override
    public String toString() {
        return name;
    }
}
