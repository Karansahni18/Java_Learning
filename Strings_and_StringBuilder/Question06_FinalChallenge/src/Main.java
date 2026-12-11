public class Main {

    public static void main(String[] args) {

        String studentData =
                "Karan,22,8.75,Java Python SQL";

        // TODO
        String[] s =  studentData.split(",");

        String name = s[0];
        String age = s[1];
        String cgpa = s[2];
        String skills = s[3];

        String textBlock = """
                name   : %s
                age    : %s
                cgpa   : %s
                skills : %s%n""".formatted(name,age,cgpa,skills);
        System.out.println(textBlock);

        System.out.println("Skills : " + skills.replace(" ", ", "));

        StringBuilder report = new StringBuilder();
        // dont know task 4


        report.append("========== Student Report ==========\n");
        report.append("Name   : ").append(name).append("\n");
        report.append("Age    : ").append(age).append("\n");
        report.append("CGPA   : ").append(cgpa).append("\n");
        report.append("Skills : ").append(skills).append("\n");
        report.append("====================================");
        System.out.println(report);
        report.insert(
                report.indexOf("Skills"),
                "Excellent Student\n");
        System.out.println(report);
        report.replace(report.indexOf("Excellent") , report.indexOf("Excellent") + 9,
                "Outstanding");
        System.out.println(report);
        int start = report.indexOf("Outstanding Student");
        int end = report.indexOf("\n", start);

        report.delete(start, end + 1);
        System.out.println(report);

    }
}