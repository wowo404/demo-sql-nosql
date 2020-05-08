package com.opengroup.manufacture.common.facade.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;

@Getter
@Setter
@AllArgsConstructor
public class CheckAllElementsIsSameMap<K, V> extends HashMap<K, V> {

    private V originalValue;

    /**
     * 判断map中values是否全部相同并且不等于原始值
     * @return true 相同并且不等于原始值
     */
    public boolean isSameAndNotOriginal(){
        if (values().isEmpty()) {
            return false;
        }
        return values().stream().distinct().count() == 1 && !containsValue(originalValue);
    }
}
