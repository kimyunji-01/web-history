package ex04.anno;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME) //실행시점
@Target(ElementType.METHOD) //메소드 위에 둔다 => 위치
public @interface RequestMapping {
    String value(); //어노테이션의 속성값 (value만 사용시 키값 생략가능 디폴트값)
}
