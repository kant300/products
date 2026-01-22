package com.example.products;

import com.example.products.Entity.ProductEntity;
import com.example.products.Repository.ProductRepository;
import org.jeasy.random.EasyRandom;
import org.jeasy.random.EasyRandomParameters;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.stream.IntStream;

import static org.jeasy.random.FieldPredicates.named;

//스프링부트 테스트용 클래스
//테스트 클래스는 클래스를 자동생성이 불가능=>autowired
@SpringBootTest
class ProductsApplicationTests {
    //테스트를 진행할 클래스를 수동으로 지정(Repository->Service->Controller)
    @Autowired
    private ProductRepository productRepository;

    @Test
    void insert() {
        //excludeField(제외할 필드명), stringLengthRange(생성할 문자열의 길이)
        EasyRandomParameters params = new EasyRandomParameters()
                .excludeField(named("pid"))
                .excludeField(named("img"))
                .stringLengthRange(5,30)
                .collectionSizeRange(1,1);

        EasyRandom easyRandom = new EasyRandom(params);
        //IntStream.range(0,생성할 갯수)
        List<ProductEntity> productEntities = IntStream.range(0,10)
                .mapToObj(i->easyRandom.nextObject(ProductEntity.class))
                .toList();

        productRepository.saveAll(productEntities);
    }


    @Test
    void contextLoads() {
    }


}
