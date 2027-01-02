package androidx.compose.ui.text.font;

import androidx.collection.internal.Lock;
import androidx.loader.app.LoaderManagerImpl;

/* loaded from: classes.dex */
public abstract class FontFamilyResolverKt {
    public static final LoaderManagerImpl GlobalTypefaceRequestCache = new LoaderManagerImpl(18);

    static {
        new Lock(9);
    }
}
