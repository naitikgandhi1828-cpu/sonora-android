package com.google.common.base;

/* loaded from: classes.dex */
public final class CharMatcher$None extends CharMatcher$FastMatcher {
    public static final CharMatcher$None INSTANCE = new CharMatcher$None();

    @Override // com.google.common.base.CharMatcher$FastMatcher
    public final boolean matches(char c) {
        return false;
    }

    public final String toString() {
        return "CharMatcher.none()";
    }
}
