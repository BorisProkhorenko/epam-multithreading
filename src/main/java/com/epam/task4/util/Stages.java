package com.epam.task4.util;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.stream.Collectors;

public class Stages {

    private Stages() {}

    public static <T> CompletionStage<List<T>> sequence(List<? extends CompletionStage<? extends T>> stages) {
        CompletableFuture<?>[] all = stages.stream()
                .map(CompletionStage::toCompletableFuture)
                .toArray(CompletableFuture[]::new);

        return CompletableFuture.allOf(all).thenApply(v ->
                stages.stream()
                        .map(CompletionStage::toCompletableFuture)
                        .map(CompletableFuture::join)
                        .collect(Collectors.toList()));
    }
}
