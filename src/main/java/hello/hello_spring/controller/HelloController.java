package hello.hello_spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController
{
    @GetMapping("hello")
    public String hello(Model model)
    {
        model.addAttribute("data", "hello!!");
        return "hello";
    }

    @GetMapping("hello-mvc")
    public String helloMvc(@RequestParam("name") String name, Model model)
    {
        model.addAttribute("name", name);
        return "hello-template";
    }

    @GetMapping("hello-string")
    @ResponseBody //html이 아닌 http head 영역과 body 영역의 return 값을 직접 넣는다는 의미.
    public String helloString(@RequestParam("name") String name)
    {
        return "hello " + name; //hello spring
    }

    //ResponseBody 선언 후 객체를 넘기면 default로 json으로 만들어줘 표출?된다 -> 즉 tomcat에 url 쳐보면 {key : value} 나온다. -> ex) {name:spring!!!}
    @GetMapping("hello-api")
    @ResponseBody
    public Hello helloApi(@RequestParam("name") String name)
    {
        Hello hello = new Hello();
        hello.setName(name);

        return hello;
    }

    private static class Hello
    {
        private String name;

        public String getName()
        {
            return name;
        }

        public void setName(String name)
        {
            this.name = name;
        }
    }
}
