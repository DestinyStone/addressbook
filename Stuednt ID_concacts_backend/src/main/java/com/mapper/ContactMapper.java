package com.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.entity.Contact;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface ContactMapper extends BaseMapper<Contact> {

    @Select("SELECT * FROM contact WHERE user_id = #{userId} AND deleted = 0")
    List<Contact> selectByUserId(Long userId);

    @Select("SELECT * FROM contact WHERE user_id = #{userId} AND " +
            "(name LIKE '%' || #{keyword} || '%' OR " +
            "phone LIKE '%' || #{keyword} || '%' OR " +
            "email LIKE '%' || #{keyword} || '%' OR " +
            "address LIKE '%' || #{keyword} || '%') AND deleted = 0")
    List<Contact> searchContacts(Long userId, String keyword);
}
