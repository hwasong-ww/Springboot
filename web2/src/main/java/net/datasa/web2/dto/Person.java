package net.datasa.web2.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 회원정보 저장 DTO
 */


@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Person {
    /**
     * 회원아이디
     */
    String id;
    /**
     * 회원비빔번호
     */
    String password;
    /**
     * 회원이름
     */
    String name;
    String phone;



}
