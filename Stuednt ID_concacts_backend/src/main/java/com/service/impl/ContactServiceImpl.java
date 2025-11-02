package com.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.entity.Contact;
import com.mapper.ContactMapper;
import com.service.IContactService;
import com.util.Result;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class ContactServiceImpl extends ServiceImpl<ContactMapper, Contact> implements IContactService {

    @Override
    public List<Contact> getContactsByUserId(Long userId) {
        QueryWrapper<Contact> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId).eq("deleted", 0);
        return list(queryWrapper);
    }

    @Override
    public Result addContact(Contact contact) {
        // 验证参数
        if (!StringUtils.hasText(contact.getName()) || !StringUtils.hasText(contact.getPhone())) {
            return Result.error("姓名和电话不能为空");
        }

        if (contact.getUserId() == null) {
            return Result.error("用户ID不能为空");
        }

        // 保存联系人
        if (save(contact)) {
            return Result.success("添加成功", contact);
        } else {
            return Result.error("添加失败");
        }
    }

    @Override
    public Result updateContact(Contact contact) {
        // 验证参数
        if (contact.getId() == null) {
            return Result.error("联系人ID不能为空");
        }

        if (!StringUtils.hasText(contact.getName()) || !StringUtils.hasText(contact.getPhone())) {
            return Result.error("姓名和电话不能为空");
        }

        // 更新联系人
        if (updateById(contact)) {
            return Result.success("更新成功", contact);
        } else {
            return Result.error("更新失败");
        }
    }

    @Override
    public Result deleteContact(Long id) {
        if (removeById(id)) {
            return Result.success("删除成功");
        } else {
            return Result.error("删除失败");
        }
    }

    @Override
    public List<Contact> searchContacts(Long userId, String keyword) {
        return baseMapper.searchContacts(userId, keyword);
    }
}
