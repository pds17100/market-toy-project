package toyproject.market.backend.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import toyproject.market.backend.interceptor.AdminCheckInterceptor;
import toyproject.market.backend.interceptor.LoginCheckInterceptor;

/**
 * addPathPatterns : 인증이 필요한 경로
 * excludePathPatterns : 인증 없이 접근 가능한 경로
 */

@Configuration
@RequiredArgsConstructor
public class WebConfig implements WebMvcConfigurer {

    private final LoginCheckInterceptor loginCheckInterceptor;
    private final AdminCheckInterceptor adminCheckInterceptor;


    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginCheckInterceptor)
                .order(1)
                .addPathPatterns("/**")
                // "/api/**", "/api/logout" 제외 상태!
                // "/admin/**" 제외
                .excludePathPatterns(   //로그인 없이 접근 가능
                        //테스트용
                        "/", "/login", "/logout", "/members/new", "/members",
                        //api
                        "/api/login",  "/api/members/new", "/api/items/**", "/api/members/getMembers", "/api/search/**",
                        "/api/categories/**", "/api/auth/check", "/api/logout", "/api/title", "/api/payment/**",
                        "/api/cart",
                        //admin
                        "/admin/**",
                        //etc
                        "/css/**", "/js/**", "/images/**", "/title/**", "/uploads/**", "/swagger-ui/**", "/v3/**");


        registry.addInterceptor(adminCheckInterceptor)
                .order(2)
                .addPathPatterns("/admin/**")
                // "/admin/**" 제외 상태!
                .excludePathPatterns(
                        //테스트용
/*                        "/", "/login", "/logout", "/members/new",
                        //admin
                        "/admin/new", "/admin/items", "/admin/login", "/admin/title",
                        //api
                        "/api/**",*/
                        //etc
                        "/css/**", "/js/**", "/images/**", "/title/**", "/uploads/**", "/swagger-ui/**", "/v3/**");

    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/images/**")
                .addResourceLocations("file:" + System.getProperty("user.dir") + "/upload/images/");

        registry.addResourceHandler("/title/**")
                .addResourceLocations("file:" + System.getProperty("user.dir") + "/upload/title/");
    }

/*
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:3000", "https://market-toy-project-production.up.railway.app")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
*/



    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")  //모든 경로에 CORS 설정을 적용
                .allowedOrigins("http://localhost:3000")    //다른 도메인 허락
                .allowedMethods("*")    //메서드 허락
                .allowedHeaders("*")    //허용할 헤더 지정
                .allowCredentials(true);    //쿠키나 인증 정보를 포함한 요청을 허용
    }


}