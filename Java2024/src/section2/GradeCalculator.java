package section2;

public class GradeCalculator {
    private int totalCredits,totalWeightedMarks;
    private String gradeInfo;

    public GradeCalculator(){
        totalCredits = 0;
        totalWeightedMarks = 0;
        gradeInfo = "";
    }

    public void addGrade(String moduleName,int moduleMark,int moduleCredits){
        gradeInfo = gradeInfo + "Module" + moduleName + '\t' + "Credits" + moduleCredits + '\t' + "Mark" + moduleMark + '\n';
        totalCredits += moduleCredits;
        totalWeightedMarks += moduleMark * moduleCredits;
    }

    public void addGrade (String allData) {
// Add using one string with Code Mark Credits
        String[] userdata = allData.split(" ");
        addGrade(userdata[0],
                Integer.parseInt(userdata[1]),
                Integer.parseInt(userdata[2]));
    }

    public int getCredits(){
        return totalCredits;
    }

    public String toString() {
        // return as String information on module
        return gradeInfo + "Your total marks over " + totalCredits + " credits is " + totalWeightedMarks + " with an average of " + totalWeightedMarks/totalCredits + "%";
    }


    public static void main(String[] args) {
        GradeCalculator gc = new GradeCalculator();
        gc.addGrade ("CS1AC16", 65, 20);
        gc.addGrade ("CS1PR16", 55, 20);
        gc.addGrade ("CS1FC16", 85, 20);
        gc.addGrade ("CS1MA16", 45, 20);
        gc.addGrade ("CS1SE16", 75, 20);
        gc.addGrade ("MA115", 60, 20);
        System.out.println(gc.toString());
    }



}
