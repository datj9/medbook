package com.medbook.bridge;

sealed interface Result {
    record Ok(String value) implements Result {}
    record Err(String message) implements Result {}
    record Pending(String message) implements Result {}
}

class Res {
    static String show(com.medbook.bridge.Result r) {
        return switch (r) {
            case Result.Ok ok-> ok.value();
            case Result.Err err -> err.message();
            case Result.Pending pending -> pending.message();
        };
    }
}

