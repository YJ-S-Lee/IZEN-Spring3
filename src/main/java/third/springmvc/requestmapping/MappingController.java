package third.springmvc.requestmapping;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
public class MappingController {

    private Logger log = LoggerFactory.getLogger(getClass());

//    * 기본 요청
//    * 둘다 허용 /hello-basic, /hello-basic/
//    * HTTP 메서드 모두 허용 GET, HEAD, POST, PUT, PATCH, DELETE

//    @RequestMapping("/hello-basic")
    @RequestMapping({"/hello-basic","/hello-go"})  //다중매핑가능
    public String helloBasic(){
        log.info("helloBasic");
        return "ok";
    }

    @RequestMapping(value = "/mapping-get-v1", method= RequestMethod.GET)
    public String mappingGetV1(){
        log.info("mappingGetV1");
        return "ok";
    }

//    편리한 축약 애노테이션
//    @GetMapping, @PostMapping, @PutMapping, @DeleteMapping, @PatchMapping

    @GetMapping("/mapping-get-v2")
    public String mappingGetV2() {
    log.info("mapping-get-v2");
    return "ok";
    }

//    경로변수, PathVariable, 변수명이 같으면 생략 가능
//    http://localhost:8080/mapping/userA
    @GetMapping("/mapping/{userId}")
    public String mappingPath(@PathVariable String userId){
        log.info("mappingPath userId= {} ", userId);
        return "ok";
    }

//    http://localhost:8080/mapping/users/userA/orders/100
    @GetMapping("/mapping/users/{userId}/orders/{orderId}")
    public String mappingMultiPath(@PathVariable String userId, @PathVariable Long orderId){
        log.info("mappingPath userId={}, orderId={}", userId, orderId);
        return "ok";
}

//    파라미터로 추가 매핑
//    params="mode"
//    params="!mode"
//    params="mode=debug"
//    params="mode!=debug" (! = )
//    params = {"mode=debug","data=good"}

//    http://localhost:8080/mapping-param?mode=debug

    @GetMapping(value = "/mapping-param", params = "mode=debug")
    public String mappingParam() {
        log.info("mappingParam");
        return "ok";
    }

//    특정 헤더로 추가 매핑
//    headers="mode",
//    headers="!mode",
//    headers="mode=debug",
//    headers="mode!=debug" (! = )

    @GetMapping(value = "/mapping-header", headers = "mode=debug")
    public String mappingHeader() {
        log.info("mappingHeader");
        return "ok";
    }

//    http://localhost:8080/mapping-consume

//    Content-Type 헤더 기반 추가 매핑 Media Type
//    consumes="application/json"  JSON 형식의 요청만 받을 수 있음,
//    MediaType.APPLICATION_JSON_VALUE
//    consumes="!application/json"
//    consumes="application/*"
//    consumes="*\/*"  JSON, XML, plain text 등 모든 Content-Type을 가진 요청을 받을 수 있습니다.

    @PostMapping(value = "/mapping-consume", consumes = "application/json")
    public String mappingConsumes() {
        log.info("mappingConsumes");
        return "ok";
    }

    //Accept 헤더 기반 Media Type
    //produces = "text/html"
    //produces = "text/*"

//    http://localhost:8080/mapping-produce

//    @PostMapping(value = "/mapping-produce", produces = MediaType.TEXT_HTML_VALUE)
    @PostMapping(value = "/mapping-produce", produces = "text/html")
    public String mappingProduces() {
        log.info("mappingProduces");
        return "ok";
    }
}
