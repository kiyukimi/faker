package com.example.faker.service;
import com.github.javafaker.Faker;
import org.springframework.stereotype.Service;
import java.util.Locale;
@Service
public class FakerService {
    private final Faker faker = new Faker(Locale.CHINA); // 指定中文数据
    // 生成随机用户信息
    public String generateUser() {
        return String.format("""
            姓名：%s 
            电话：%s 
            邮箱：%s 
            地址：%s""",
                faker.name().fullName(),
                faker.phoneNumber().cellPhone(),
                faker.internet().emailAddress(),
                faker.address().fullAddress()
        );
    }

    // 生成随机公司信息
    public String generateCompany() {
        return String.format("""
            公司名：%s 
            行业：%s 
            口号：%s""",
                faker.company().name(),
                faker.company().industry(),
                faker.company().catchPhrase()
        );
    }
}