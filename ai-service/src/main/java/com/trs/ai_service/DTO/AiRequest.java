
package com.trs.ai_service.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AiRequest {

    private String source;

    private String destination;

    private String date;

    @NotBlank(message = "Question cannot be empty")
    private String query;
}
