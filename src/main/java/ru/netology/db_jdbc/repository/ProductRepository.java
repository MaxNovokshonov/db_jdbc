package ru.netology.db_jdbc.repository;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class ProductRepository {

    @Autowired
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    private String sql;

    @PostConstruct
    public void init() {
        this.sql = read("find_products_by_name.sql");
    }

    public String getProductName(String name) {
        Map<String, Object> params = Collections.singletonMap("name", name);

        List<String> productNames = namedParameterJdbcTemplate.query(
                sql,
                params,
                (rs, rowNum) -> rs.getString("product_name")
        );

        return productNames.isEmpty() ? null : productNames.getFirst();
    }

    private static String read(String scriptFileName) {
        try (InputStream is = new ClassPathResource(scriptFileName).getInputStream();
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            return reader.lines().collect(Collectors.joining("\n"));
        } catch (IOException e) {
            throw new RuntimeException("Не удалось прочитать файл: " + scriptFileName, e);
        }
    }
}
