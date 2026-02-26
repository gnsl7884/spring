package com.kh.spring.member.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller // ComponentScan에 의해 bean객체로 등록시키게하는 속성

public class MemberController {
	@Autowired // 의존성주입
	private MemberService mService // = new MemberServiceImpl();
	
	/*
	 * Spring DI(Dependency Injection)
	 *  - 의존성 주입
	 *  - 어플리케이션을 구성하는 객체를 개발자가 직접 생성하는게 아닌, 스프링이 생성한
	 *  객체(bean)를 주입받아서 생성하는 방식
	 *  - new연산자를 직접 사용하지 않고, Autowird 어노테이션을 통해 주입받는다.
	 */
	
	@RequestMapping(value = "/member/login", method= RequestMethod.GET)
	public String loginMember() {
		return "member/login";
	}
	
	
//	@RequestMapping(value = "/member/login", method= RequestMethod.POST)
//	public String login(HttpServletRequest req) {
//		System.out.println(req.getParameter("userId"));	
//		System.out.println(req.getParameter("userPwd"));	
//		return "home";
//	}
	public String login(@RequestParam(value="userId", defaultValue="mkm")) {
		
	}
}
