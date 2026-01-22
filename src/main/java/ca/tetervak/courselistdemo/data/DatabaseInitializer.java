package ca.tetervak.courselistdemo.data;

import ca.tetervak.courselistdemo.model.Course;
import ca.tetervak.courselistdemo.model.CourseData;
import ca.tetervak.courselistdemo.repository.CourseRepository;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;

@Component
@Slf4j
public class DatabaseInitializer {

    @Value("classpath:data/course-data.json")
    private Resource resourceFile;

    private final ObjectMapper objectMapper;
    private final CourseRepository courseRepository;

    public DatabaseInitializer(
            ObjectMapper objectMapper,
            CourseRepository courseRepository
    ) {
        this.objectMapper = objectMapper;
        this.courseRepository = courseRepository;
    }

    @PostConstruct
    public void readJsonFileAndSaveToDatabase() throws IOException {
        CourseData data = objectMapper.readValue(resourceFile.getInputStream(), CourseData.class);
        List<Course> courses = data.getCourses();
        log.debug("loaded {} courses", courses.size());
        courseRepository.saveAll(courses);
    }
}
