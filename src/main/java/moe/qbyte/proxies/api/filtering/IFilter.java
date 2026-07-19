package moe.qbyte.proxies.api.filtering;

import org.jspecify.annotations.NonNull;

public interface IFilter<T> {
    boolean test(@NonNull T stack);
}
