package com.alexanderdoma.thymeleafproject.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.alexanderdoma.thymeleafproject.config.Connector;
import com.alexanderdoma.thymeleafproject.exceptions.ProductException;
import com.alexanderdoma.thymeleafproject.model.Product;

public class ProductDAO {
	
	Connector objConnector;
	
	private final String insert = "INSERT INTO products (name, sku) VALUES (?,?)";
	private final String deleteBySku = "DELETE FROM products WHERE sku = ?";
	private final String updateBySku = "UPDATE products SET name = ?, sku = ? WHERE sku = ?";
	private final String getBySku = "SELECT * FROM products where sku = ?";
	private final String getById = "SELECT * FROM products where id = ?";
	private final String getIdentifiers = "SELECT id FROM products;";
	
	public void insert(Product obj) throws ProductException {
		objConnector = new Connector();
		
		try (Connection conn = objConnector.getConnection()) {
			try (PreparedStatement ps = conn.prepareStatement(insert)){
				ps.setString(1, obj.getName());
				ps.setString(2, obj.getSku());
				ps.execute();
			}
			
		} catch (SQLException e) {
			throw new ProductException("Error to insert product: " + e.getMessage(), e.getCause());
		} 
	}
	
	public void deleteBySku(String sku) throws ProductException {
		objConnector = new Connector();

		try (Connection conn = objConnector.getConnection()) {
			try (PreparedStatement ps = conn.prepareStatement(deleteBySku)) {
				ps.setString(1, sku);
				ps.execute();
			}

		} catch (SQLException e) {
			throw new ProductException("Error to delete product: " + e.getMessage(), e.getCause());
		}
	}
	
	public void updateBySku(String sku, Product updatedProduct) throws ProductException {
		objConnector = new Connector();

		try (Connection conn = objConnector.getConnection()) {
			try (PreparedStatement ps = conn.prepareStatement(updateBySku)) {
				ps.setString(1, updatedProduct.getName());
				ps.setString(2, updatedProduct.getSku());
				ps.setString(3, sku);
				ps.execute();
			}

		} catch (SQLException e) {
			throw new ProductException("Error to update product: " + e.getMessage(), e.getCause());
		}
	}
	
	public Product getBySku(String sku) throws ProductException {
		objConnector = new Connector();
		
		try (Connection conn = objConnector.getConnection()) {
			try (PreparedStatement ps = conn.prepareStatement(getBySku)) {
				ps.setString(1, sku);
				try (ResultSet rs = ps.executeQuery()) {
					rs.next();
					return getProduct(rs);
				}
			}
			
		} catch (SQLException e) {
			throw new ProductException("Error to find product: " + e.getMessage(), e.getCause());
		}
	}
	
	public Product getById(int id) throws ProductException {
		objConnector = new Connector();

		try (Connection conn = objConnector.getConnection()) {
			try (PreparedStatement ps = conn.prepareStatement(getById)) {
				ps.setInt(1, id);
				try (ResultSet rs = ps.executeQuery()) {
					rs.next();
					return getProduct(rs);
				}
			}

		} catch (SQLException e) {
			throw new ProductException("Error to find product: " + e.getMessage(), e.getCause());
		}
	}
	
	public List<Integer> getIdentifiers() throws ProductException {
		objConnector = new Connector();
		List<Integer> listOfIdentifiers = new ArrayList<Integer>();
		
		try (Connection conn = objConnector.getConnection()) {
			try (PreparedStatement ps = conn.prepareStatement(getIdentifiers)) {
				try (ResultSet rs = ps.executeQuery()) {
					while (rs.next()) {
						listOfIdentifiers.add(rs.getInt("id"));
					}
					return listOfIdentifiers;
				}
			}
		} catch (SQLException e) {
			throw new ProductException("Error to get identifiers: " + e.getMessage(), e.getCause());
		}
	}
	
	private Product getProduct(ResultSet rs) throws SQLException {
		return new Product(rs.getInt("id"),
						   rs.getString("name"),
						   rs.getString("sku")
						  );
	}
}
