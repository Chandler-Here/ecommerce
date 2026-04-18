package com.toman.ecommerce.service;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.toman.ecommerce.dto.ProductDTO;
import com.toman.ecommerce.exception.ResourceNotFoundException;
import com.toman.ecommerce.model.Product;
import com.toman.ecommerce.repository.ProductRepository;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;

    public List<ProductDTO> getAllProducts() {

        return productRepository.findAll()
                                .stream()
                                .map(this::convertToDTO)
                                .collect(Collectors.toList());
    }

    public ProductDTO getProductById(Long id) {

        Product product = productRepository.findById(id)
                                            .orElseThrow(()-> 
                                                new ResourceNotFoundException("Product not found with this id : "+id));

        return convertToDTO(product);
        
    }

    public ProductDTO createProduct(ProductDTO productDto) {
        Product product = convertToEntity(productDto);
        Product saveProduct = productRepository.save(product);

        return convertToDTO(saveProduct);
    }

    public ProductDTO updateProduct(Long id, ProductDTO productDTO) {
        Product existing = productRepository.findById(id).
                        orElseThrow(()-> new ResourceNotFoundException("Product not found with this id : "+id));
        
        existing.setCategory(productDTO.getCategory());
        existing.setDescription(productDTO.getDescription());
        existing.setName(productDTO.getName());
        existing.setPrice(productDTO.getPrice());
        existing.setStock(productDTO.getStock());

        return convertToDTO(productRepository.save(existing));

    }   

    public void deleteProduct(Long id) {

        Product existing = productRepository.findById(id).
                            orElseThrow(()-> new ResourceNotFoundException("Product not found with this id : "+id));

        productRepository.delete(existing);
    }

    public ProductDTO convertToDTO(Product product){
        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setCategory(product.getCategory());
        dto.setDescription(product.getDescription());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setStock(product.getStock());
        return dto;
    }

    public Product convertToEntity(ProductDTO productDto){
        Product entity = new Product();
        entity.setId(productDto.getId());
        entity.setCategory(productDto.getCategory());
        entity.setDescription(productDto.getDescription());
        entity.setName(productDto.getName());
        entity.setPrice(productDto.getPrice());
        entity.setStock(productDto.getStock());
        return entity;
    }

    
}
