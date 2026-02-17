package edu.ban7.demoe32425.controller;

import edu.ban7.demoe32425.dao.ProductDao;
import edu.ban7.demoe32425.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;


@RestController
@CrossOrigin
public class ProductController {

    @Autowired
    private ProductDao productDao;

    @GetMapping("/product/list")
    public List<Product> getAll() {

        return productDao.findAll();

    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> get(@PathVariable int id) {

        Optional<Product> optionalProduct = productDao.findById(id);

        if(optionalProduct.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(optionalProduct.get(), HttpStatus.OK);
    }

    @PostMapping("/product")
    public ResponseEntity<Product> save(@RequestBody Product newProduct) {
        productDao.save(newProduct);
        return new ResponseEntity<>(newProduct, HttpStatus.CREATED);
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable int id) {

        Optional<Product> optionalProduct = productDao.findById(id);

        if(optionalProduct.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        productDao.deleteById(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

    @PutMapping("/product/{id}")
    public ResponseEntity<Product> update(
            @PathVariable int id,
            @RequestBody Product modifiedProduct) {

        modifiedProduct.setId(id);

        Optional<Product> optionalProduct = productDao.findById(id);

        if(optionalProduct.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        productDao.save(modifiedProduct);

        return new ResponseEntity<>(modifiedProduct, HttpStatus.OK);

    }


}
