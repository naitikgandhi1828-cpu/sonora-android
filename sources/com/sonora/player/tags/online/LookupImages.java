package com.sonora.player.tags.online;

import com.sonora.player.tags.online.TagLookupError;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public abstract class LookupImages {
    public static volatile CoroutineContextKt$$ExternalSyntheticLambda0 normalizer = new CoroutineContextKt$$ExternalSyntheticLambda0(2);

    public static TagLookupError getBadResponse() {
        return new TagLookupError(TagLookupError.Kind.badResponse);
    }

    public static TagLookupError getEmptyQuery() {
        return new TagLookupError(TagLookupError.Kind.emptyQuery);
    }

    public static TagLookupError getNoResults() {
        return new TagLookupError(TagLookupError.Kind.noResults);
    }
}
