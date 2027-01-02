package com.google.common.base;

import javax.annotation.CheckForNull;

/* loaded from: classes.dex */
public interface Function {
    Object apply(Object obj);

    boolean equals(@CheckForNull Object obj);
}
