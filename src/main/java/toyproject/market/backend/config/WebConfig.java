package toyproject.market.backend.config;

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
public class WebConfig implements WebMvcConfigurer {

    private final LoginCheckInterceptor loginCheckInterceptor;
    private final AdminCheckInterceptor adminCheckInterceptor;

    public WebConfig(LoginCheckInterceptor loginCheckInterceptor, AdminCheckInterceptor adminCheckInterceptor) {
        this.loginCheckInterceptor = loginCheckInterceptor;
        this.adminCheckInterceptor = adminCheckInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginCheckInterceptor)
                .order(1)
                .addPathPatterns("/**")
                // "/api/**", "/api/logout" 제외 상태!
                .excludePathPatterns(
                        //테스트용
                        "/", "/login", "/logout", "/members/new",
                        //api
                        "/api/login",  "/api/members/new", "/api/items", "/api/members/getMembers",
                        //admin
                        "/admin/new", "/admin/**", "/admin/items", "/api/items",
                        //etc
                        "/css/**", "/js/**", "/images/**", "/uploads/**", "/swagger-ui/**", "/v3/**");


        registry.addInterceptor(adminCheckInterceptor)
                .order(2)
                .addPathPatterns("/admin/**")
                // "/admin/**" 제외 상태!
                .excludePathPatterns(
                        "/admin/new", "/admin/items", "/admin/login", "/api/**",
                        //etc
                        "/images/**", "/uploads/**", "/swagger-ui/**", "/v3/**");

    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/images/**")
                .addResourceLocations("file:" + System.getProperty("user.dir") + "/upload/images/");
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:3000", "https://market-toy-project-production.up.railway.app")
                .allowedMethods("*")
                .allowCredentials(true);
    }


}