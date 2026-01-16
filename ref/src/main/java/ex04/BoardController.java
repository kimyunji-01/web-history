package ex04;

import ex04.anno.RequestMapping;
import ex04.anno.RestController;

@RestController
public class BoardController {

    @RequestMapping("/insert") //어노테이션의 속성값 (value만 사용시 키값 생략가능 디폴트값)
    public void insert(){
        System.out.println("insert호출됨");
    }
    @RequestMapping(value = "/delete")
    public void delete(){
        System.out.println("delete호출됨");
    }
    @RequestMapping(value = "/update")
    public void update(){
        System.out.println("update호출됨");
    }
    @RequestMapping(value = "/select")
    public String select(){
        System.out.println("select호출됨");
        return "apple";
    }

}
