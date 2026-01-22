package com.example.products.Service;

import com.example.products.DTO.ProductDTO;
import com.example.products.Entity.ProductEntity;
import com.example.products.Repository.ProductRepository;
import com.example.products.Util.FileUpload;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {
    //데이터베이스에 자료관리
    private final ProductRepository productRepository;
    //파일업로드
    private final FileUpload fileUpload;
    //변환
    private final ModelMapper modelMapper;

    @Value("${paging.pageItem-limit}")
    int pageLimit =20;

    //1. 목록
    public Page<ProductDTO> list(Pageable pageable) {
        int currentPage = pageable.getPageNumber()-1;
        Pageable page = PageRequest.of(
                currentPage, pageLimit,
                Sort.by(Sort.Direction.DESC, "product")//상품명으로 오름차순
        );
        Page<ProductEntity> productEntities = productRepository.findAll(page);

        Page<ProductDTO> productDTOS = productEntities.map(
                data -> modelMapper.map(data, ProductDTO.class));

        return productDTOS;
    }

    //2. 개별조회(id를 받아서 해당데이터를 조회한 후 DTO로 변환해서 전달
    public ProductDTO read(Long pid) {
        Optional<ProductEntity> productEntity = productRepository.findById(pid);

        ProductDTO productDTO = modelMapper.map(productEntity, ProductDTO.class);
        return productDTO;
    }

    //3. 삽입(DTO와 파일을 받아서 , 파일을 저장하고 새로운 파일명을 DTO에 저장해서 Entity 변환후 저장
    public void insert(ProductDTO productDTO, MultipartFile imgFile) {
        //파일업로드
        String newFileName = fileUpload.uploadFile(imgFile);//하드에 이미지를 저장
        if(newFileName.isEmpty()) {//파일명이 존재하면(파일성공)
            productDTO.setImg(newFileName);//저장된 파일명을 저장
        }
        ProductEntity productEntity = modelMapper.map(productDTO, ProductEntity.class);

        productRepository.save(productEntity);

    }


    //4. 수정
    //수정할 DTO와 파일을 받아서 수정할 데이터를 조회, 새로운 파일을 저장, 새로운 파일이 있으며
    //기존파일 삭제후 새이름으로 DTO를 저장해서 Entity변환후 저장
    public void update(ProductDTO productDTO, MultipartFile imgFile) {
        //조회해서 없으면 작업중단,
        productRepository.findById(productDTO.getPid()).orElseThrow();
        //.orElseThrow(); 메소드에 예외처리

        String newFileName = fileUpload.uploadFile(imgFile);
        if( !newFileName.isEmpty() ){//새로운 파일을 저장했으면
            fileUpload.deleteFile(productDTO.getImg());
            productDTO.setImg(newFileName);//저장할 새로운 파일명을 저장
        }
        ProductEntity product = modelMapper.map(productDTO, ProductEntity.class);

        productRepository.save(product);//저장
    }

    //5. 삭제(삭제할 id를 받아서 조회해서, 저장된 파일을 삭제하고, id에 해당하는 데이터를 삭제)
    public void delete(Long pid) {
        ProductEntity productEntity = productRepository.findById(pid).orElseThrow();

        fileUpload.deleteFile(productEntity.getImg());//파일삭제
        productRepository.deleteById(pid);//데이터베이스에서 데이터삭제
    }


}
