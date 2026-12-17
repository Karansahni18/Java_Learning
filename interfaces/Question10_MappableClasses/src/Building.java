public class Building implements Mappable{

    private String name;
    private String usage;
    private String location;

    public Building(String name, String usage, String location) {
        this.name = name;
        this.usage = usage;
        this.location = location;
    }

    @Override
    public String getLabel() {
        return "Building";
    }

    @Override
    public String map() {
        return """
                {
                   "type": "%s",
                    "name": "%s",
                    "usage": "%s",
                    "location": "%s" 
                }""".formatted(getLabel(),
                name, usage, location);
    }
}
