package com.example.demo;

import org.springframework.batch.infrastructure.item.support.AbstractItemCountingItemStreamItemReader;
import org.springframework.stereotype.Component;

@Component
public class FooReader extends AbstractItemCountingItemStreamItemReader<Foo> {
    public FooReader() {
        setName("fooReader");
        setMaxItemCount(10000);
    }

    @Override
    protected Foo doRead() {
        return new Foo();
    }

    @Override
    protected void doOpen() {

    }

    @Override
    protected void doClose() {

    }
}
