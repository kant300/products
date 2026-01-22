package com.example.products.Util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.util.UUID;

/* HTML에서 받은 파일을 저장, 삭제*/
@Component
public class FileUpload {
    @Value("${imgUploadLocation}") //c:/data/item
    private String uploadPath;

    public String uploadFile(MultipartFile imgFile) {
        //이미지 파일에서 이름을 읽어온다.
        String oriFileName = imgFile.getOriginalFilename(); //abc.jpg
        String newFileName = ""; //새파일명

        //파일이 존재하면
        if(oriFileName != null && oriFileName.length() != 0) {
            UUID uuid = UUID.randomUUID(); //난수로 이름을 만든다. sa32es-321s2
            //문자열의 뒤에서부터 .까지 추출(.jpg)
            String extension = oriFileName.substring(oriFileName.lastIndexOf("."));
            //새파일명(sa32es-321s2.jpg)
            String saveFileName = uuid.toString()+extension;
            //실질적인 저장위치(c:/data/item/sa32es-321s2.jpg)
            String uploadFullUrl = uploadPath + saveFileName;

            try {
                //원본을 읽어서 새파일에 쓰기
                FileOutputStream fos = new FileOutputStream(uploadFullUrl);
                fos.write(imgFile.getBytes()); //전체를 바이트단위로 읽어서 쓰기
                fos.close();
                newFileName = saveFileName; //저장한 파일이름을 저장
            } catch(Exception e) {

            }
        }
        return newFileName; //저장된 파일명을 서비스에 전달
    }

    /**서비스에서 전달받은 파일을 c:/data/item에서 삭제*/
    public void deleteFile(String fileName) {
        //삭제할 파일명을 전달 받았으면
        if(fileName != null && fileName.length() !=0) {
            String deleteFileName = uploadPath + fileName; //(c:/data/item/sa32es-321s2.jpg)

            try {
                File deleteFile = new File(deleteFileName);
                if(deleteFile.exists()) { //폴더에 파일이 존재하면
                    deleteFile.delete(); //파일삭제
                }
            } catch(Exception e) {

            }
        }
    }
}
