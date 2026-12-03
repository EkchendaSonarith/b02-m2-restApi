package restapi.org.istad.b02m2restapi.mapper;

import restapi.org.istad.b02m2restapi.dto.UserResponse;
import restapi.org.istad.b02m2restapi.model.User;
import org.mapstruct.Mapper;
@Mapper (componentModel = "spring")
public interface UserMapper {

    // What is source?
    // What is target?
    UserResponse mapUserToUserResponse(User user);

}