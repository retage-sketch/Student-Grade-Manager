public class Student {


    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;
    static int studentCount;

    public Student(int id, String name) {
        this(id,name,0.0,0.0);

    }
    public Student(int id, String name, double mathGrade, double scienceGrade){
        this.id =id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;

    }


    public static int getStudentCount() {
        return studentCount;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public void setScienceGrade(double scienceGrade) {
        if (scienceGrade < 0 || scienceGrade > 100)
            System.out.println(" invalid grade ");
       else
           this.scienceGrade = scienceGrade;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public void setMathGrade(double mathGrade) {
        if (mathGrade < 0 || mathGrade > 100)
            System.out.println(" invalid grade ");
       else
           this.mathGrade = mathGrade;
    }
    public double getAverage(){

        double average = (mathGrade + scienceGrade)/2;
        return average;
}
    public String getStatus () {
    if (getAverage() >= 60)
        return "pass";
    else
        return "fail";
}

public void displayInfo(){
        System.out.println("name: "+name);
        System.out.println("ID: "+id);
        System.out.println(" math grade: "+mathGrade);
        System.out.println("science grade: "+scienceGrade);
        System.out.println("average: "+getAverage());
        System.out.println(" status: "+getStatus());
    }


}// class