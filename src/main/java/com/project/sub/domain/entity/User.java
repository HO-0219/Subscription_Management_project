package com.project.sub.domain.entity;


public class User {
    private String user_email; // 유저 이메일
    private String pw; //유저 패스워드
    private String user_name;// 유저 이름
    private String phone; // 유저 번호

}

//USER Table
//user_code number pk
//user_email	vc2(100) unique	 이메일 (로그인 id 대용)
//user_pw	va2 255	비번
//user_name  va2 50   이름
//phone	 va2 20 	연락처
//create_at date 가입
//update_at date 수정일
