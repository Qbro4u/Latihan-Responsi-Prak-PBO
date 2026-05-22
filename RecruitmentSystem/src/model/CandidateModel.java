package model;

public class CandidateModel {
    private int id;
    private String name;
    private String path;
    private double writingScore;
    private double codingScore;
    private double interviewScore;
    private double finalScore;
    private String status;
    
    public CandidateModel(String name, String path, double writingScore, 
                          double codingScore, double interviewScore) {
        this.name = name;
        this.path = path;
        this.writingScore = writingScore;
        this.codingScore = codingScore;
        this.interviewScore = interviewScore;
        calculateFinalScore();
        determineStatus();
    }
    
    public CandidateModel(int id, String name, String path, double writingScore, 
                          double codingScore, double interviewScore, double finalScore, String status) {
        this.id = id;
        this.name = name;
        this.path = path;
        this.writingScore = writingScore;
        this.codingScore = codingScore;
        this.interviewScore = interviewScore;
        this.finalScore = finalScore;
        this.status = status;
    }
    
    private void calculateFinalScore() {
        this.finalScore = (writingScore + codingScore + interviewScore) / 3;
    }
    
    private void determineStatus() {
        this.status = (finalScore >= 85) ? "DITERIMA" : "TIDAK DITERIMA";
    }
    
    public void recalculate() {
        calculateFinalScore();
        determineStatus();
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
    public double getWritingScore() { return writingScore; }
    public void setWritingScore(double writingScore) { 
        this.writingScore = writingScore; 
        recalculate();
    }
    public double getCodingScore() { return codingScore; }
    public void setCodingScore(double codingScore) { 
        this.codingScore = codingScore; 
        recalculate();
    }
    public double getInterviewScore() { return interviewScore; }
    public void setInterviewScore(double interviewScore) { 
        this.interviewScore = interviewScore; 
        recalculate();
    }
    public double getFinalScore() { return finalScore; }
    public String getStatus() { return status; }
}