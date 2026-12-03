package restapi.org.istad.b02m2restapi.exception;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class RestErrorResponse<T> {
    private String message;
    private String status;
    private LocalDateTime timestamp;
    private T details;
}
