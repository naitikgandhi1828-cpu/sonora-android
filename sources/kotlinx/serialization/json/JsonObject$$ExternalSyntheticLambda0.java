package kotlinx.serialization.json;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl;
import coil.network.HttpException;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.ArtworkShape;
import com.sonora.player.settings.FontStyle;
import com.sonora.player.settings.PowerMode;
import com.sonora.player.settings.RepeatMode;
import com.sonora.player.settings.ShuffleMode;
import com.sonora.player.settings.VisualizerStyle;
import com.sonora.player.tags.online.CoverCandidate;
import com.sonora.player.ui.common.Haptics;
import com.sonora.player.ui.common.Toasts$$ExternalSyntheticLambda0;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.internal.StringOpsKt;
import sh.calvin.reorderable.ReorderableLazyListKt$toLazyCollectionItemInfo$1;
import sh.calvin.reorderable.Scroller$ScrollInfo$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public final /* synthetic */ class JsonObject$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ JsonObject$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [kotlinx.serialization.json.JsonElementSerializersKt$defer$1] */
    /* JADX WARN: Type inference failed for: r0v13, types: [kotlinx.serialization.json.JsonElementSerializersKt$defer$1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [kotlinx.serialization.json.JsonElementSerializersKt$defer$1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [kotlinx.serialization.json.JsonElementSerializersKt$defer$1] */
    /* JADX WARN: Type inference failed for: r0v9, types: [kotlinx.serialization.json.JsonElementSerializersKt$defer$1] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Map.Entry entry = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(entry, "<destruct>");
                String str = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                StringBuilder sb = new StringBuilder();
                StringOpsKt.printQuoted(sb, str);
                sb.append(':');
                sb.append(jsonElement);
                String sb2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                return sb2;
            case 1:
                return Integer.valueOf(((Integer) obj).intValue() / 4);
            case 2:
                return Integer.valueOf(((Integer) obj).intValue() / 4);
            case 3:
                ArtworkShape it = (ArtworkShape) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                App.getSettings().artworkShape$delegate.setValue(AppSettings.$$delegatedProperties[91], it);
                Haptics.perform(4);
                return Unit.INSTANCE;
            case 4:
                ArtworkShape it2 = (ArtworkShape) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                int ordinal = it2.ordinal();
                if (ordinal == 0) {
                    return "app";
                }
                if (ordinal == 1) {
                    return "square";
                }
                if (ordinal == 2) {
                    return "circle";
                }
                if (ordinal == 3) {
                    return "record.circle";
                }
                throw new HttpException();
            case OffsetKt.Right /* 5 */:
                ArtworkShape it3 = (ArtworkShape) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                return it3.label;
            case OffsetKt.End /* 6 */:
                ShuffleMode it4 = (ShuffleMode) obj;
                Intrinsics.checkNotNullParameter(it4, "it");
                return it4.label;
            case 7:
                RepeatMode it5 = (RepeatMode) obj;
                Intrinsics.checkNotNullParameter(it5, "it");
                return it5.label;
            case 8:
                return ((Boolean) obj).booleanValue() ? "Dark" : "Light";
            case OffsetKt.Start /* 9 */:
                PowerMode it6 = (PowerMode) obj;
                Intrinsics.checkNotNullParameter(it6, "it");
                return it6.label;
            case OffsetKt.Left /* 10 */:
                FontStyle it7 = (FontStyle) obj;
                Intrinsics.checkNotNullParameter(it7, "it");
                return it7.label;
            case 11:
                ArtworkShape it8 = (ArtworkShape) obj;
                Intrinsics.checkNotNullParameter(it8, "it");
                int ordinal2 = it8.ordinal();
                if (ordinal2 == 0) {
                    return "app";
                }
                if (ordinal2 == 1) {
                    return "square";
                }
                if (ordinal2 == 2) {
                    return "circle";
                }
                if (ordinal2 == 3) {
                    return "record.circle";
                }
                throw new HttpException();
            case 12:
                ArtworkShape it9 = (ArtworkShape) obj;
                Intrinsics.checkNotNullParameter(it9, "it");
                return it9.label;
            case 13:
                VisualizerStyle it10 = (VisualizerStyle) obj;
                Intrinsics.checkNotNullParameter(it10, "it");
                return it10.label;
            case 14:
                CoverCandidate it11 = (CoverCandidate) obj;
                Intrinsics.checkNotNullParameter(it11, "it");
                return it11.id;
            case OffsetKt.Horizontal /* 15 */:
                Intrinsics.checkNotNullParameter((LazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl) obj, "<this>");
                int i = LazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl.maxLineSpan;
                if (i > 0) {
                    return new GridItemSpan(i);
                }
                throw new IllegalArgumentException("The span value should be higher than 0");
            case 16:
                Long l = (Long) obj;
                l.longValue();
                return l;
            case 17:
                CoroutineContext.Element element = (CoroutineContext.Element) obj;
                if (element instanceof CoroutineDispatcher) {
                    return (CoroutineDispatcher) element;
                }
                return null;
            case 18:
                Intrinsics.checkNotNullParameter((ClassSerialDescriptorBuilder) obj, "<this>");
                return Unit.INSTANCE;
            case 19:
                ClassSerialDescriptorBuilder buildSerialDescriptor = (ClassSerialDescriptorBuilder) obj;
                Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
                final Toasts$$ExternalSyntheticLambda0 toasts$$ExternalSyntheticLambda0 = new Toasts$$ExternalSyntheticLambda0(26);
                ClassSerialDescriptorBuilder.element$default(buildSerialDescriptor, "JsonPrimitive", new SerialDescriptor(toasts$$ExternalSyntheticLambda0) { // from class: kotlinx.serialization.json.JsonElementSerializersKt$defer$1
                    public final SynchronizedLazyImpl original$delegate;

                    {
                        this.original$delegate = ResultKt.lazy(toasts$$ExternalSyntheticLambda0);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final List getAnnotations() {
                        return EmptyList.INSTANCE;
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final List getElementAnnotations(int i2) {
                        return getOriginal().getElementAnnotations(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final SerialDescriptor getElementDescriptor(int i2) {
                        return getOriginal().getElementDescriptor(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final int getElementIndex(String name) {
                        Intrinsics.checkNotNullParameter(name, "name");
                        return getOriginal().getElementIndex(name);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final String getElementName(int i2) {
                        return getOriginal().getElementName(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final int getElementsCount() {
                        return getOriginal().getElementsCount();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final Lifecycles getKind() {
                        return getOriginal().getKind();
                    }

                    public final SerialDescriptor getOriginal() {
                        return (SerialDescriptor) this.original$delegate.getValue();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final String getSerialName() {
                        return getOriginal().getSerialName();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean isElementOptional(int i2) {
                        return getOriginal().isElementOptional(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean isInline() {
                        return false;
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean isNullable() {
                        return false;
                    }
                });
                final Toasts$$ExternalSyntheticLambda0 toasts$$ExternalSyntheticLambda02 = new Toasts$$ExternalSyntheticLambda0(27);
                ClassSerialDescriptorBuilder.element$default(buildSerialDescriptor, "JsonNull", new SerialDescriptor(toasts$$ExternalSyntheticLambda02) { // from class: kotlinx.serialization.json.JsonElementSerializersKt$defer$1
                    public final SynchronizedLazyImpl original$delegate;

                    {
                        this.original$delegate = ResultKt.lazy(toasts$$ExternalSyntheticLambda02);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final List getAnnotations() {
                        return EmptyList.INSTANCE;
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final List getElementAnnotations(int i2) {
                        return getOriginal().getElementAnnotations(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final SerialDescriptor getElementDescriptor(int i2) {
                        return getOriginal().getElementDescriptor(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final int getElementIndex(String name) {
                        Intrinsics.checkNotNullParameter(name, "name");
                        return getOriginal().getElementIndex(name);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final String getElementName(int i2) {
                        return getOriginal().getElementName(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final int getElementsCount() {
                        return getOriginal().getElementsCount();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final Lifecycles getKind() {
                        return getOriginal().getKind();
                    }

                    public final SerialDescriptor getOriginal() {
                        return (SerialDescriptor) this.original$delegate.getValue();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final String getSerialName() {
                        return getOriginal().getSerialName();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean isElementOptional(int i2) {
                        return getOriginal().isElementOptional(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean isInline() {
                        return false;
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean isNullable() {
                        return false;
                    }
                });
                final Toasts$$ExternalSyntheticLambda0 toasts$$ExternalSyntheticLambda03 = new Toasts$$ExternalSyntheticLambda0(28);
                ClassSerialDescriptorBuilder.element$default(buildSerialDescriptor, "JsonLiteral", new SerialDescriptor(toasts$$ExternalSyntheticLambda03) { // from class: kotlinx.serialization.json.JsonElementSerializersKt$defer$1
                    public final SynchronizedLazyImpl original$delegate;

                    {
                        this.original$delegate = ResultKt.lazy(toasts$$ExternalSyntheticLambda03);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final List getAnnotations() {
                        return EmptyList.INSTANCE;
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final List getElementAnnotations(int i2) {
                        return getOriginal().getElementAnnotations(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final SerialDescriptor getElementDescriptor(int i2) {
                        return getOriginal().getElementDescriptor(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final int getElementIndex(String name) {
                        Intrinsics.checkNotNullParameter(name, "name");
                        return getOriginal().getElementIndex(name);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final String getElementName(int i2) {
                        return getOriginal().getElementName(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final int getElementsCount() {
                        return getOriginal().getElementsCount();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final Lifecycles getKind() {
                        return getOriginal().getKind();
                    }

                    public final SerialDescriptor getOriginal() {
                        return (SerialDescriptor) this.original$delegate.getValue();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final String getSerialName() {
                        return getOriginal().getSerialName();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean isElementOptional(int i2) {
                        return getOriginal().isElementOptional(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean isInline() {
                        return false;
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean isNullable() {
                        return false;
                    }
                });
                final Toasts$$ExternalSyntheticLambda0 toasts$$ExternalSyntheticLambda04 = new Toasts$$ExternalSyntheticLambda0(29);
                ClassSerialDescriptorBuilder.element$default(buildSerialDescriptor, "JsonObject", new SerialDescriptor(toasts$$ExternalSyntheticLambda04) { // from class: kotlinx.serialization.json.JsonElementSerializersKt$defer$1
                    public final SynchronizedLazyImpl original$delegate;

                    {
                        this.original$delegate = ResultKt.lazy(toasts$$ExternalSyntheticLambda04);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final List getAnnotations() {
                        return EmptyList.INSTANCE;
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final List getElementAnnotations(int i2) {
                        return getOriginal().getElementAnnotations(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final SerialDescriptor getElementDescriptor(int i2) {
                        return getOriginal().getElementDescriptor(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final int getElementIndex(String name) {
                        Intrinsics.checkNotNullParameter(name, "name");
                        return getOriginal().getElementIndex(name);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final String getElementName(int i2) {
                        return getOriginal().getElementName(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final int getElementsCount() {
                        return getOriginal().getElementsCount();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final Lifecycles getKind() {
                        return getOriginal().getKind();
                    }

                    public final SerialDescriptor getOriginal() {
                        return (SerialDescriptor) this.original$delegate.getValue();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final String getSerialName() {
                        return getOriginal().getSerialName();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean isElementOptional(int i2) {
                        return getOriginal().isElementOptional(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean isInline() {
                        return false;
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean isNullable() {
                        return false;
                    }
                });
                final Scroller$ScrollInfo$$ExternalSyntheticLambda0 scroller$ScrollInfo$$ExternalSyntheticLambda0 = new Scroller$ScrollInfo$$ExternalSyntheticLambda0(1);
                ClassSerialDescriptorBuilder.element$default(buildSerialDescriptor, "JsonArray", new SerialDescriptor(scroller$ScrollInfo$$ExternalSyntheticLambda0) { // from class: kotlinx.serialization.json.JsonElementSerializersKt$defer$1
                    public final SynchronizedLazyImpl original$delegate;

                    {
                        this.original$delegate = ResultKt.lazy(scroller$ScrollInfo$$ExternalSyntheticLambda0);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final List getAnnotations() {
                        return EmptyList.INSTANCE;
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final List getElementAnnotations(int i2) {
                        return getOriginal().getElementAnnotations(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final SerialDescriptor getElementDescriptor(int i2) {
                        return getOriginal().getElementDescriptor(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final int getElementIndex(String name) {
                        Intrinsics.checkNotNullParameter(name, "name");
                        return getOriginal().getElementIndex(name);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final String getElementName(int i2) {
                        return getOriginal().getElementName(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final int getElementsCount() {
                        return getOriginal().getElementsCount();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final Lifecycles getKind() {
                        return getOriginal().getKind();
                    }

                    public final SerialDescriptor getOriginal() {
                        return (SerialDescriptor) this.original$delegate.getValue();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final String getSerialName() {
                        return getOriginal().getSerialName();
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean isElementOptional(int i2) {
                        return getOriginal().isElementOptional(i2);
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean isInline() {
                        return false;
                    }

                    @Override // kotlinx.serialization.descriptors.SerialDescriptor
                    public final boolean isNullable() {
                        return false;
                    }
                });
                return Unit.INSTANCE;
            default:
                Intrinsics.checkNotNullParameter((ReorderableLazyListKt$toLazyCollectionItemInfo$1) obj, "it");
                return Boolean.TRUE;
        }
    }
}
