package org.demo.cache.pojo;

import lombok.Data;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Data
public class Student {
    private Long id;
    private String name;
    private Date birthday;
    private Boolean inSchool;
    private Double totalScore;
    private byte[] otherInfo;
    private List<CourseAndScoreInfo> courseAndScoreInfoList;
    private Map<String, Teacher> teacherMap;

    @Data
    public static class CourseAndScoreInfo {
        private String name;
        private Double score;
    }
}
