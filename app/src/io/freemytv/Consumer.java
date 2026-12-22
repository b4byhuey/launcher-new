package io.freemytv;

/** Consumer is API 24+. */
interface Consumer<T> {
    void accept(T value);
}
