package com.example.demo.service;

import com.example.demo.entity.ItemsMst;

import com.example.demo.repository.ItemMstRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;


@Service

public class ItemService {

    @Autowired
    private ItemMstRepository repository;

    public List<ItemsMst> getAllItems() {
        return repository.findAll();
    }

    public ItemsMst saveitem(ItemsMst item){
        return repository.save(item);
    }
    
}
