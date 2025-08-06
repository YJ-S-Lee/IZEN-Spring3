package third.springmvc.request;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import third.springmvc.HelloData;

import java.io.IOException;
import java.util.Map;

@Controller
@Slf4j
public class RequestParamController {

    @RequestMapping("/request-param-v1")
    public void requestParamV1(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {
        String username = request.getParameter("username");
        int age = Integer.parseInt(request.getParameter("age"));

        log.info("username={}, age={}", username, age);
        response.getWriter().write("ok");
    }

//    http://localhost:8080/request-param-v1?username=hello&age=20
//    http://localhost:8080/hello-form.html

    @ResponseBody
    @RequestMapping("/request-param-v2")
    public String requestParamV2(@RequestParam("username") String memberName,
                                 @RequestParam("age") int memberAge){
        log.info("username={}, age={}", memberName, memberAge);
        return "ok";
    }
//    @ResponseBody : View 조회를 무시하고, HTTP message body에 직접 해당 내용 입력
//    @RequestParam 사용 : 파라미터 이름으로 바인딩
//    http://localhost:8080/request-param-v2?username=hello&age=20

//    @RequestParam 사용
//HTTP 파라미터 이름이 변수 이름과 같으면 @RequestParam(name="xx") 생략 가능

    @ResponseBody
    @RequestMapping("/request-param-v3")
    public String requestParamV3(@RequestParam String username,
                                 @RequestParam int age){
        log.info("username={}, age={}", username, age);
        return "ok";
    }

//String, int 등의 단순 타입이면 @RequestParam 도 생략 가능
    @ResponseBody
    @RequestMapping("/request-param-v4")
    public String requestParamV4(String username, int age){
        log.info("username={}, age={}", username, age);
        return "ok";
    }


    @ResponseBody
    @RequestMapping("/request-param-required")
    public String requestParamRequired(
            @RequestParam(value = "username", required = true) String memberName,
            @RequestParam(value = "age", required = false) Integer memberAge){
        log.info("username={}, age={}", memberName, memberAge);
        return "ok";
    }

//    int age -> null을 int에 입력하는 것은 불가능, 따라서 Integer 변경해야 함
    //http://localhost:8080/request-param-required?username=hello


//    defaultValue 사용
@ResponseBody
@RequestMapping("/request-param-default")
public String requestParamDefault(
        @RequestParam(value = "username", required = true, defaultValue = "guest") String memberName,
        @RequestParam(value = "age", required = false, defaultValue = "-1") int memberAge){
    log.info("username={}, age={}", memberName, memberAge);
    return "ok";
}

//    http://localhost:8080/request-param-default
//    http://localhost:8080/request-param-default?username=hello
//    http://localhost:8080/request-param-default?age=20

//    @RequestParam Map, MultiValueMap
//    Map(key=value)
//MultiValueMap(key=[value1, value2, ...]) ex) (key=userIds, value=[id1, id2])
@ResponseBody
@RequestMapping("/request-param-map")
public String requestParamMap(@RequestParam Map<String, String> paramMap){
    log.info("username={}, age={}", paramMap.get("username"), paramMap.get("age"));
    return "ok";
}
//    http://localhost:8080/request-param-map?username=hello&age=20
//    http://localhost:8080/request-param-multimap?username=hello&username=song&age=20&age=30

    @ResponseBody
    @RequestMapping("/request-param-multimap")
    public String requestParamMap(@RequestParam MultiValueMap<String, String> paramMap){
        log.info("username={}, age={}", paramMap.get("username"), paramMap.get("age"));
        log.info("username={}, age={}", paramMap.getFirst("username"), paramMap.getFirst("age"));
        return "ok";
    }

//    http://localhost:8080/model-attribute-v1?username=hello&age=20
    @ResponseBody
    @RequestMapping("/model-attribute-v1")
    public String modelAttributeV1(@ModelAttribute HelloData helloData){
        log.info("username={}, age={}", helloData.getUsername(), helloData.getAge());
        return "ok";
    }

    @ResponseBody
    @RequestMapping("/model-attribute-v2")
    public String modelAttributeV2(HelloData helloData){
        log.info("username={}, age={}", helloData.getUsername(), helloData.getAge());
        return "ok";
    }


}