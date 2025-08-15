package starterProject.starter.Service.User;

import starterProject.starter.Dto.Response.Drug.DrugResponse;
import starterProject.starter.Dto.Response.User.UserResponse;

import java.util.List;

public interface DrugService {
    List<DrugResponse> searchDrugs(String searchKey, int page, int limit);
    List<DrugResponse> getAllDrugs();
}
