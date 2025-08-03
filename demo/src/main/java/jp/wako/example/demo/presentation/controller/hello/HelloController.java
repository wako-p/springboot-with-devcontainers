package jp.wako.example.demo.presentation.controller.hello;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import jp.wako.example.demo.presentation.controller.hello.viewmodel.HelloVM;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
@RequestMapping("/hello")
public class HelloController {
    @GetMapping
    public String index(final @ModelAttribute HelloVM vm) {
        vm.setMessage("Hello SpringBoot!!!");
        return "hello/index";
    }
}
