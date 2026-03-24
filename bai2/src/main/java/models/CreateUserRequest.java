package models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateUserRequest {
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("job")
    private String job;
    
    // Constructor mặc định cho Jackson
    public CreateUserRequest() {}
    
    // Constructor với tham số
    public CreateUserRequest(String name, String job) {
        this.name = name;
        this.job = job;
    }
    
    // Getters và Setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getJob() {
        return job;
    }
    
    public void setJob(String job) {
        this.job = job;
    }
    
    @Override
    public String toString() {
        return "CreateUserRequest{" +
                "name='" + name + '\'' +
                ", job='" + job + '\'' +
                '}';
    }
}