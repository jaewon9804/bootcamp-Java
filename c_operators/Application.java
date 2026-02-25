package com.wanted.c_operators;

public class Application {
    public static void main(String[] args) {
        // 연산자 테스트 데이터
        int a = 10;
        int b = 3;

        // + , - , * , % , /
        // 산술 연산
        // 문자열 연산은 문자열 합치기에 특히 유의해야한다.
        System.out.println("덧셈 :" + (a +b));
        System.out.println("나눗셈 :" + (a / b));
        System.out.println("나머지 :" + (a % b));

        // 비교 연산
        // 두 값을 비교하여 참(true), 거짓(false) 를 반환하는 연산자.
        // == , != , < , > , <= , >=

        boolean isGreater = a > b;
        System.out.println("isGreater = " + isGreater);

        // 논리 연산
        // 하나 이상의 "조건을 결합" 하여 최종적인 참 또는 거짓을 평가한다.
        // && (논리 AND) , || (논리 OR) , !(논리 NOT)
        boolean isTrue = true;
        boolean isFalse = false;

        System.out.println("둘 다 참인가? : " + (isTrue && isFalse));
        System.out.println("둘 중 하나가 거짓인가? : " + (isTrue || isFalse));
        System.out.println("NOT은 너가 거짓이라는 걸 부정한다 : " + !isFalse);

        // 증감 연산
        // 변수의 값을 1씩 증가 시키거나 감소시키는 연산자
        // ++(증가) , --(감소)
        //
        int age = 20;
        System.out.println("age = " + (++age));
        System.out.println("age = " + (age++));
        System.out.println("age = " + (age));





        // 문자 q는 아스키코드로 113번이므로  1+113 = 114
        // int inum3 = 1 + 'q';
        // System.out.println("inum3 = " + inum3);

        // 명시적 형변환을 통해 문자열 a를 아스키코드 97로 변환
        // char ch = 'a';
        // System.out.println((int) ch);

        // 데이터형을 아예 다른 형으로 변환시킬때는 암시적으로 불가능
        // byte asd = 97;
        // char bsa = asd;

        // 정수 97이 문자형으로 명시적 형변환을 통해 아스키코드97인 a로 변환
        // System.out.println((char) asd);

        // 리터럴에 상관없이 데이터형의 용량이 작은곳 -> 큰곳으로는 암시적 형변환 불가능
        // int pp = 1;
        // byte oo = pp;





    }
}
