package com.zandatsu.catsgram.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Follow {
    private String authorId;
    private String subId;
}
