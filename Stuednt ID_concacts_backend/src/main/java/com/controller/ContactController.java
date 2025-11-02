package com.controller;

import com.entity.Contact;
import com.service.IContactService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
@CrossOrigin(origins = "*") // 允许跨域访问
public class ContactController {

    @Autowired
    private IContactService contactService;

    @GetMapping
    public Result getContacts(@RequestParam Long userId) {
        List<Contact> contacts = contactService.getContactsByUserId(userId);
        return Result.success("查询成功", contacts);
    }

    @PostMapping("/add")
    public Result addContact(@RequestBody Contact contact) {
        return contactService.addContact(contact);
    }

    @PostMapping("/update")
    public Result updateContact(@RequestBody Contact contact) {
        return contactService.updateContact(contact);
    }

    @PostMapping("/delete")
    public Result deleteContact(@RequestParam Long id) {
        return contactService.deleteContact(id);
    }

    @GetMapping("/search")
    public Result searchContacts(@RequestParam Long userId, @RequestParam String keyword) {
        List<Contact> contacts = contactService.searchContacts(userId, keyword);
        return Result.success("搜索成功", contacts);
    }
}
