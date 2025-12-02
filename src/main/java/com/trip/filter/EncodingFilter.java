package com.trip.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;

/**
 * 모든 요청에 대해 문자 인코딩을 UTF-8로 설정하는 필터 클래스
 * @author jsg
 * @version 1.0
 * @since 2025.10.24
 */
//톰캣이 관리함
public class EncodingFilter implements Filter {
	
	@Override
	public void init(FilterConfig filterConfig) throws ServletException {
		//System.out.println("필터 생성");
	
	}
	
	@Override
	public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
			throws IOException, ServletException {
		//System.out.println("필터 동작");
		//모든페이지에 공통된 코드는 여기서 구현하면 한번만 작성하면됨.
		//System.out.println(((HttpServletRequest)req).getRequestURI());
		req.setCharacterEncoding("UTF-8");
		resp.setCharacterEncoding("UTF-8");
		
		
		//마지막 > 다음필터 or 서블릿 호출해야됨 > web.xml에서 구현한대로 순서가 정해져있음 (현재는 필터가 하나만 있어서 서블릿으로 넘어감)
		chain.doFilter(req, resp);
		
	}

	@Override
	public void destroy() {
		//System.out.println("필터 소멸");
	}
	
	
}
