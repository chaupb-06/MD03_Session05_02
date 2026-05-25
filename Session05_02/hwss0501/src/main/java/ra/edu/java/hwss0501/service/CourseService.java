package ra.edu.java.hwss0501.service;

import ra.edu.java.hwss0501.model.dto.response.CourseResponse;
import ra.edu.java.hwss0501.model.dto.response.PageResponse;
import ra.edu.java.hwss0501.model.entity.Course;

import java.util.List;

public interface CourseService {
    PageResponse<CourseResponse> getPageCourse(Integer page, Integer size, String sortBy, String orderBy);
    List<Course> insertListCourse(List<Course> list);
}
