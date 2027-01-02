package com.sonora.player.drive;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.size.Dimension;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.StringSerializer;

/* loaded from: classes.dex */
public final class DriveFolderRef {
    public final String id;
    public final Kind kind;
    public final String name;
    public final List pathComponents;
    public static final Companion Companion = new Companion();
    public static final KSerializer[] $childSerializers = {Kind.Companion.serializer(), null, null, new ArrayListSerializer(StringSerializer.INSTANCE)};
    public static final DriveFolderRef myDrive = new DriveFolderRef(Kind.folder, "root", "My Drive", EmptyList.INSTANCE);
    public static final DriveFolderRef sharedWithMe = new DriveFolderRef(Kind.sharedWithMe, "sharedWithMe", "Shared with me", Dimension.listOf("Shared with me"));

    public final class Companion {
        public final KSerializer serializer() {
            return DriveFolderRef$$serializer.INSTANCE;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public final class Kind {
        public static final /* synthetic */ Kind[] $VALUES;
        public static final Object $cachedSerializer$delegate;
        public static final Companion Companion;
        public static final Kind folder;
        public static final Kind sharedWithMe;

        public final class Companion {
            /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
            public final KSerializer serializer() {
                return (KSerializer) Kind.$cachedSerializer$delegate.getValue();
            }
        }

        static {
            Kind kind = new Kind("folder", 0);
            folder = kind;
            Kind kind2 = new Kind("sharedWithMe", 1);
            sharedWithMe = kind2;
            $VALUES = new Kind[]{kind, kind2};
            Companion = new Companion();
            $cachedSerializer$delegate = ResultKt.lazy(LazyThreadSafetyMode.PUBLICATION, new App$$ExternalSyntheticLambda3(9));
        }

        public static Kind valueOf(String str) {
            return (Kind) Enum.valueOf(Kind.class, str);
        }

        public static Kind[] values() {
            return (Kind[]) $VALUES.clone();
        }
    }

    public /* synthetic */ DriveFolderRef(int i, Kind kind, String str, String str2, List list) {
        if (15 != (i & 15)) {
            EnumsKt.throwMissingFieldException(i, 15, DriveFolderRef$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.kind = kind;
        this.id = str;
        this.name = str2;
        this.pathComponents = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveFolderRef)) {
            return false;
        }
        DriveFolderRef driveFolderRef = (DriveFolderRef) obj;
        return this.kind == driveFolderRef.kind && Intrinsics.areEqual(this.id, driveFolderRef.id) && Intrinsics.areEqual(this.name, driveFolderRef.name) && Intrinsics.areEqual(this.pathComponents, driveFolderRef.pathComponents);
    }

    public final String getDisplayPath() {
        if (this.kind == Kind.sharedWithMe) {
            return this.name;
        }
        List list = this.pathComponents;
        if (!Intrinsics.areEqual(CollectionsKt.firstOrNull(list), sharedWithMe.name)) {
            list = CollectionsKt.plus((Collection) Dimension.listOf("My Drive"), (Iterable) list);
        }
        return CollectionsKt.joinToString$default(list, " › ", null, null, null, 62);
    }

    public final int hashCode() {
        return this.pathComponents.hashCode() + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.kind.hashCode() * 31, 31, this.id), 31, this.name);
    }

    public final String toString() {
        return "DriveFolderRef(kind=" + this.kind + ", id=" + this.id + ", name=" + this.name + ", pathComponents=" + this.pathComponents + ")";
    }

    public DriveFolderRef(Kind kind, String id, String name, List pathComponents) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(pathComponents, "pathComponents");
        this.kind = kind;
        this.id = id;
        this.name = name;
        this.pathComponents = pathComponents;
    }
}
