package com.example.footballcrudapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Schema(description = "DTO for updating team manager")
public class UpdateManagerDTO {

    @NotBlank(message = "Manager name is required")
    @Schema(description = "New manager name", example = "Carlo Ancelotti", required = true)
    private String managerName;

    public UpdateManagerDTO(String managerName) {
        this.managerName = managerName;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }
}
