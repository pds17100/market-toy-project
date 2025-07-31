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
/*        registry.addInterceptor(loginCheckInterceptor)
                .order(1)
                .addPathPatterns("/**")
                .excludePathPatterns("/", "/members/new", "/login", "/logout", "/css/**", "/js/**", "/api/login",
                        "/api/members/new" ,"/admin/new", "/admin/**", "/api/logout", "/images/**", "/uploads/**",
                        "/admin/items", "/api/**", "/swagger-ui/**", "/v3/**");


        registry.addInterceptor(adminCheckInterceptor)
                .order(2)
                .addPathPatterns("/admin/**")
                .excludePathPatterns("/admin/new", "/admin/**","/admin/items", "/images/**", "/uploads/**", "/api/**",
                        "/swagger-ui/**", "/v3/**", "/login");*/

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