package com.example.infrastructure.config;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

import javax.sql.DataSource;

/**
 * ========================================
 * MyBatis 설정 클래스
 * ========================================
 * 
 * MyBatis 관련 설정을 담당합니다.
 * 
 * 활성화 조건:
 * - application.yml에서 persistence.type=mybatis 설정 시 활성화
 * 
 * 주요 설정:
 * - SqlSessionFactory 빈 등록
 * - Mapper 인터페이스 스캔 경로 설정
 * - Mapper XML 파일 위치 설정
 * 
 * 사용 예시:
 * {@code
 *   # application.yml
 *   persistence:
 *     type: mybatis  # MyBatis 사용
 * }
 */
@Configuration
@ConditionalOnProperty(name = "persistence.type", havingValue = "mybatis")
@MapperScan(basePackages = "com.example.infrastructure.persistence.mybatis")
public class MyBatisConfig {

    /**
     * SqlSessionFactory 빈 등록
     * 
     * MyBatis의 핵심 컴포넌트로, SQL 세션을 생성합니다.
     * 
     * 설정 내용:
     * - DataSource 연결
     * - Mapper XML 파일 위치 지정
     * - 언더스코어 → 카멜케이스 자동 변환
     * 
     * @param dataSource 데이터소스
     * @return SqlSessionFactory 인스턴스
     * @throws Exception 설정 오류 시
     */
    @Bean
    public SqlSessionFactory sqlSessionFactory(DataSource dataSource) throws Exception {
        SqlSessionFactoryBean factoryBean = new SqlSessionFactoryBean();
        
        // 데이터소스 설정
        factoryBean.setDataSource(dataSource);
        
        // Mapper XML 파일 위치 설정
        factoryBean.setMapperLocations(
                new PathMatchingResourcePatternResolver()
                        .getResources("classpath:mapper/**/*.xml")
        );
        
        // MyBatis 설정
        org.apache.ibatis.session.Configuration configuration = 
                new org.apache.ibatis.session.Configuration();
        
        // 언더스코어 → 카멜케이스 자동 매핑 (예: user_name → userName)
        configuration.setMapUnderscoreToCamelCase(true);
        
        // NULL 파라미터 JDBC 타입 지정
        configuration.setJdbcTypeForNull(org.apache.ibatis.type.JdbcType.NULL);
        
        factoryBean.setConfiguration(configuration);
        
        return factoryBean.getObject();
    }

    /**
     * SqlSessionTemplate 빈 등록
     * 
     * SqlSession의 스레드 안전한 구현체입니다.
     * Spring의 트랜잭션 관리와 통합됩니다.
     * 
     * @param sqlSessionFactory SQL 세션 팩토리
     * @return SqlSessionTemplate 인스턴스
     */
    @Bean
    public SqlSessionTemplate sqlSessionTemplate(SqlSessionFactory sqlSessionFactory) {
        return new SqlSessionTemplate(sqlSessionFactory);
    }
}
