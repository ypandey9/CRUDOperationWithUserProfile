package com.dt.user_profile_submission.service;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class MasterDataService {
    public List<String> getCountries() {
        return List.of("India", "USA", "UK", "Germany");
    }
    public List<String> getLanguages() {
        return List.of("English", "Hindi", "French", "German");
    }
    public List<String> getSkills() {
        return List.of("Java", "Spring Boot", "React", "SQL", "Python", "C++");
    }
}

