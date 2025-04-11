package com.techelevator;

public class HomeworkAssignment {
    // Add the instance variables
    private int earnedMarks;
    private int possibleMarks;
    private String submitterName;

    public int getPossibleMarks() {
        return possibleMarks;
    }

    public String getSubmitterName() {
        return submitterName;
    }

    public int getEarnedMarks() {
        return earnedMarks;
    }

    public void setEarnedMarks(int earnedMarks) {
        this.earnedMarks = earnedMarks;
    }

    public String getLetterGrade(){
        double gradeValue = (double)earnedMarks / (double)possibleMarks; // `letterGrade` is a derived attribute that's calculated using `earnedMarks` and `possibleMarks`
        if(gradeValue >= .90){
            return "A";
        }else if(gradeValue >= .80){
            return "B";
        }else if(gradeValue >= .70){
            return "C";
        }else if(gradeValue >= .60){
            return "D";
        }else{
            return "F";
        }

    }

    public HomeworkAssignment(int possibleMarks , String submitterName) {
        this.possibleMarks = possibleMarks;
        this.submitterName = submitterName;
    }

    public HomeworkAssignment(){}

}
