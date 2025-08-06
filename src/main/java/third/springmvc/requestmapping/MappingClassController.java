package third.springmvc.requestmapping;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mapping/users")
public class MappingClassController {
//    요청 매핑 - API 예시

//    http://localhost:8080/mapping/users
    @GetMapping
    public String user(){
        return "get users";
    }

    //회원등록(post)

    //회원조회(Get)

    //회원수정(Patch)

    //회원삭제(Delete)
}
