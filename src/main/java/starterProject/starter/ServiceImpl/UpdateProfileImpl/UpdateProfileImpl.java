package starterProject.starter.ServiceImpl.UpdateProfileImpl;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import starterProject.starter.Dto.Request.User.EditProfileRequest;
import starterProject.starter.Dto.Response.Answer.AnswerResponse;
import starterProject.starter.Entity.Answer.AnswerEntity;
import starterProject.starter.Entity.User.UserEntity;
import starterProject.starter.Repository.UserRepository;
import starterProject.starter.Service.User.CloudinaryService;
import starterProject.starter.Service.User.UpdateProfileService;
import starterProject.starter.exception.ResourceNotFoundException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@AllArgsConstructor
@Service
public class UpdateProfileImpl implements UpdateProfileService {

    private final UserRepository userRepository;
    private final CloudinaryService cloudinaryService;

    @Override
    public ResponseEntity<?> updateProfile(EditProfileRequest editProfileRequest, String userUuid) {
        UserEntity user = userRepository.findByUserUuid(userUuid)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        user.setEmail(editProfileRequest.getEmail());
        user.setFirstName(editProfileRequest.getFirstName());
        user.setFatherName(editProfileRequest.getFatherName());

        MultipartFile file = editProfileRequest.getProfilePicture();
        if (file != null && !file.isEmpty()) {
            try {
                String imageUrl = cloudinaryService.uploadFile(file);
                user.setProfilePicture(imageUrl); // Save Cloudinary public URL
            } catch (IOException e) {
                throw new RuntimeException("Failed to upload file to Cloudinary: " + e.getMessage(), e);
            }
        }

        userRepository.save(user);
        return ResponseEntity.ok("User updated successfully with profile image");
    }
}
