package starterProject.starter.Dto.Response.Request.Question;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import starterProject.starter.Enums.Gender;
import starterProject.starter.Enums.Question.PatientType;
import starterProject.starter.Enums.Question.QuestionStatus;

@Data
public class QuestionRequest {
    @NotBlank
    @Size(min = 10,max = 200)
    private String description;

    private QuestionStatus questionStatus;
    private int patientAge;
    private PatientType patientType;
    @NotNull(message = " gender can't be null")
    private Gender patientGender;

    private float weight;
    @NotBlank
    private String diagnosis;
    @NotBlank
    private String currentMedication;

    private String concurrentMedication;

    private String allergies;

    private String otherInformation;
    @NotBlank
    private String responseUrgency;
    @NotBlank
    private String userUuid;

}
