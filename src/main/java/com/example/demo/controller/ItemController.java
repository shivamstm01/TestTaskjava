package com.example.demo.controller;

import com.example.demo.entity.ItemsMst;

import com.example.demo.service.ItemService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/items")
public class ItemController {

    @Autowired
    private ItemService itemService;


    @GetMapping
    public List<ItemsMst> getAllItems() {
        return itemService.getAllItems();
    }


    // @PostMapping
    // public ItemsMst saveItem(@RequestBody ItemsMst item){
    //     return itemService.saveitem(item);
    // }

    @PostMapping
    public ItemsMst saveItem(@RequestBody(required = false) ItemsMst item){
        if (item == null) {
         item=new ItemsMst();
        item.setItemCd("ITEM01");
        item.setItemName("Paracetamol");
        item.setShortName("PCM");
        item.setPharmacpNm("Paracetamol");
        item.setItemTpCd("MED");
        item.setItSubTpCd("TABLET");
        item.setUomCd("TAB");
        
        
    }
      return itemService.saveitem(item);


    }

    
}
