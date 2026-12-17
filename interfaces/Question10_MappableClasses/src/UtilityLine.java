public class UtilityLine implements Mappable {

    private String name;
    private String type;
    private String location;

    public UtilityLine(String name, String type, String location) {
        this.name = name;
        this.type = type;
        this.location = location;
    }

    @Override
    public String getLabel() {
        return "UtilityLine";
    }

    @Override
    public String map() {
        return """
                {
                   "type": "%s",
                    "name": "%s",
                    "utilityType": "%s",
                    "location": "%s" 
                }""".formatted(getLabel(),
                name, type, location);
    }
}
