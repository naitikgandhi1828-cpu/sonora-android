package kotlinx.serialization.descriptors;

import java.util.ArrayList;
import java.util.HashSet;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementSerializersKt$defer$1;

/* loaded from: classes.dex */
public final class ClassSerialDescriptorBuilder {
    public final ArrayList elementAnnotations;
    public final ArrayList elementDescriptors;
    public final ArrayList elementNames;
    public final ArrayList elementOptionality;
    public final String serialName;
    public final HashSet uniqueNames;

    public ClassSerialDescriptorBuilder(String serialName) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.serialName = serialName;
        this.elementNames = new ArrayList();
        this.uniqueNames = new HashSet();
        this.elementDescriptors = new ArrayList();
        this.elementAnnotations = new ArrayList();
        this.elementOptionality = new ArrayList();
    }

    public static void element$default(ClassSerialDescriptorBuilder classSerialDescriptorBuilder, String str, JsonElementSerializersKt$defer$1 jsonElementSerializersKt$defer$1) {
        EmptyList emptyList = EmptyList.INSTANCE;
        classSerialDescriptorBuilder.getClass();
        if (classSerialDescriptorBuilder.uniqueNames.add(str)) {
            classSerialDescriptorBuilder.elementNames.add(str);
            classSerialDescriptorBuilder.elementDescriptors.add(jsonElementSerializersKt$defer$1);
            classSerialDescriptorBuilder.elementAnnotations.add(emptyList);
            classSerialDescriptorBuilder.elementOptionality.add(false);
            return;
        }
        throw new IllegalArgumentException(("Element with name '" + str + "' is already registered in " + classSerialDescriptorBuilder.serialName).toString());
    }
}
