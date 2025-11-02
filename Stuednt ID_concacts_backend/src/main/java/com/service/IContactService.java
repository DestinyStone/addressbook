package com.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.entity.Contact;
import com.util.Result;

import java.util.List;

public interface IContactService extends IService<Contact> {

    List<Contact> getContactsByUserId(Long userId);

    Result addContact(Contact contact);

    Result updateContact(Contact contact);

    Result deleteContact(Long id);

    List<Contact> searchContacts(Long userId, String keyword);
}
