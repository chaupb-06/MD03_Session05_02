package ra.edu.java.hwss0501.model.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CourseResponse {
    private Long id;
    private String title;
    private String description;
}
