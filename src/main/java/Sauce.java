class Sauce {

    private final String name;
    private final String sharpness;

    public Sauce(String name, String sharpness) {

        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название соуса не может быть пустым");
        }

        if (!(sharpness.equals("очень острый") ||
                sharpness.equals("острый") ||
                sharpness.equals("не острый")))
            throw new IllegalArgumentException("Необходимо указать остроту: очень острый, острый или не острый");
        this.sharpness = sharpness;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getSharpness() {
        return sharpness;
    }

    public String getDescription() {
        return "Соус " + name + ": " + sharpness;
    }

    public String toString() {
        return getDescription();
    }
}
