public class Park implements Mappable {

    private String name;
    private String location;
    private double area;

    public Park(String name, String location, double area) {
        this.name = name;
        this.location = location;
        this.area = area;
    }


    @Override
    public String getLabel() {
        return getClass().getSimpleName();
    }

    @Override
    public String map() {
        return """
                {
                   "type": "%s",
                    "name": "%s",
                    "location": "%s",
                    "area": "%.2f" 
                }""".formatted(getLabel(),
                name,location , area);
    }
}
