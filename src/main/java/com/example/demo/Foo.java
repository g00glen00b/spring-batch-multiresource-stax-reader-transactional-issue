package com.example.demo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.batch.infrastructure.item.ItemCountAware;

@Getter
@XmlRootElement(name = "foo")
@XmlType(name = "", propOrder = { "itemCount" })
@NoArgsConstructor
public class Foo implements ItemCountAware {
    private int itemCount;

    @Override
    @XmlElement(name = "count")
    public void setItemCount(int count) {
        this.itemCount = count;
    }
}
