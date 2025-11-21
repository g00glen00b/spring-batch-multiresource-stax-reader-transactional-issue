package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.file.MultiResourceItemWriter;
import org.springframework.batch.infrastructure.item.file.builder.MultiResourceItemWriterBuilder;
import org.springframework.batch.infrastructure.item.xml.StaxEventItemWriter;
import org.springframework.batch.infrastructure.item.xml.builder.StaxEventItemWriterBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.oxm.Marshaller;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

import java.util.Objects;

@Configuration
@RequiredArgsConstructor
public class FooConfiguration {
    private final JobRepository jobRepository;

    @Bean
    public Job fooJob() {
        return new JobBuilder("fooJob", jobRepository)
            .start(fooStep(null, null))
            .build();
    }

    @Bean
    public Step fooStep(@Nullable FooReader fooReader, @Nullable MultiResourceItemWriter<Foo> multiFooWriter) {
        return new StepBuilder("fooStep", jobRepository)
            .<Foo, Foo>chunk(1000)
            .reader(Objects.requireNonNull(fooReader))
            .writer(Objects.requireNonNull(multiFooWriter))
            .build();
    }

    @Bean
    public MultiResourceItemWriter<Foo> multiFooWriter() {
        return new MultiResourceItemWriterBuilder<Foo>()
            .name("multiFooWriter")
            .delegate(fooWriter())
            .itemCountLimitPerResource(100)
            .resourceSuffixCreator(index -> "-" + index + ".xml")
            .resource(new FileSystemResource("foo/foo"))
            .build();
    }

    @Bean
    public StaxEventItemWriter<Foo> fooWriter() {
        return new StaxEventItemWriterBuilder<Foo>()
            .name("fooWriter")
            .marshaller(marshaller())
            .rootTagName("foos")
            // This is necessary as of Spring Batch 6 even though it's overriden within MultiResourceItemWriter
            .resource(new FileSystemResource("foo/foo.xml"))
            // Uncommenting this makes it work
            // .transactional(false)
            .build();
    }

    @Bean
    public Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setPackagesToScan(DemoApplication.class.getPackageName());
        return marshaller;
    }
}
