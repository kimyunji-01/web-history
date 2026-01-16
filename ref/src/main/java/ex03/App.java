package ex03;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class App {
    public static void main(String[] args) {
        //1.키보드 입력 자리
        String uri = "/select";

        //2.다른사람이 만든 코드
        BoardController con = new BoardController();

        //1. 동적 클래스 분석 (실행시에 하고 있으니 동적)
        Method[] method = BoardController.class.getDeclaredMethods();
        for (Method m : method){
                RequestMapping rm = m.getDeclaredAnnotation(RequestMapping.class);
                 if (rm.value().equals(uri)){
                     try {
                        Object res = m.invoke(con); //BoardController 파일의 insert함수를 여기서 호출
                         System.out.println("응답 버퍼 : "+res);
                     } catch (IllegalAccessException e) {
                         throw new RuntimeException(e);
                     } catch (InvocationTargetException e) {
                         throw new RuntimeException(e);
                     }
                 }
//            System.out.println(rm);
//            System.out.println(m.getName());
//            System.out.println("------------------");
         }
        }
    }

