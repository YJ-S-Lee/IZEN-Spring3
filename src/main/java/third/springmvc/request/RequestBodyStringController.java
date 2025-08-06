package third.springmvc.request;

import jakarta.servlet.ServletInputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.stereotype.Controller;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.nio.charset.StandardCharsets;

@Controller
@Slf4j
public class RequestBodyStringController {

    @PostMapping("/response-body-string-v1")
    public void requestBodyString(HttpServletRequest request, HttpServletResponse response) throws IOException {
        ServletInputStream inputStream = request.getInputStream();
        String messageBody = StreamUtils.copyToString(inputStream, StandardCharsets.UTF_8);

        log.info("message = {} ", messageBody);
        response.getWriter().write("ok");
    }

    // InputStream(Reader) : HTTP 요청 메시지 바디의 내용을 직접 조회
    // OutputStream(Writer) : HTTP 응답 메시지 바디에 직접 결과 출력
    @PostMapping("/response-body-string-v2")
    public void requestBodyStringv2(InputStream inputStream, Writer responseWriter) throws IOException {
        String messageBody = StreamUtils.copyToString(inputStream, StandardCharsets.UTF_8);

        log.info("message = {} ", messageBody);
        responseWriter.write("ok");
    }

    @PostMapping("/response-body-string-v3")
    public HttpEntity<String> requestBodyStringv3(HttpEntity<String> httpEntity) throws IOException {
        String messageBody = httpEntity.getBody();

        log.info("message = {} ", messageBody);
        return new HttpEntity<>("ok");
    }

    @PostMapping("/response-body-string-v4")
    @ResponseBody
    public String requestBodyStringv4(@RequestBody String messageBody) throws IOException {

        log.info("message = {} ", messageBody);
        return "ok";
    }

}