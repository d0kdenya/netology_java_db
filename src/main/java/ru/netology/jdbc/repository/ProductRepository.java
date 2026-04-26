package ru.netology.jdbc.repository;

import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class ProductRepository {

	private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
	private final String productNameByCustomerNameQuery;

	public ProductRepository(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
		this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
		this.productNameByCustomerNameQuery = read("sql/select_product_name.sql");
	}

	public String getProductName(String name) {
		return namedParameterJdbcTemplate.queryForObject(
				productNameByCustomerNameQuery,
				Map.of("name", name),
				String.class
		);
	}

	private static String read(String scriptFileName) {
		try (InputStream is = new ClassPathResource(scriptFileName).getInputStream();
			 BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is))) {
			return bufferedReader.lines().collect(Collectors.joining("\n"));
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}
}
