package com.github.raphaellith.maths;

/**
 * A generic pair record to hold two related objects.
 *
 * @param <T1> The type of the first element.
 * @param <T2> The type of the second element.
 */
public record Pair<T1, T2>(T1 first, T2 second) { }
