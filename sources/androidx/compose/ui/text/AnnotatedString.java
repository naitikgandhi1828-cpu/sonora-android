package androidx.compose.ui.text;

import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.loader.app.LoaderManagerImpl;
import coil.util.Collections;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AnnotatedString implements CharSequence {
    public final List annotations;
    public final List paragraphStylesOrNull;
    public final List spanStylesOrNull;
    public final String text;

    static {
        LoaderManagerImpl loaderManagerImpl = SaversKt.AnnotationRangeListSaver;
    }

    public AnnotatedString(String str, List list, List list2, List list3) {
        this.text = str;
        this.spanStylesOrNull = list;
        this.paragraphStylesOrNull = list2;
        this.annotations = list3;
        if (list2 != null) {
            List sortedWith = CollectionsKt.sortedWith(list2, new AnnotatedString$special$$inlined$sortedBy$1());
            int size = sortedWith.size();
            int i = -1;
            int i2 = 0;
            while (i2 < size) {
                Range range = (Range) sortedWith.get(i2);
                if (range.start < i) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap");
                }
                int length = this.text.length();
                int i3 = range.end;
                if (i3 > length) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + range.start + ", " + i3 + ") is out of boundary").toString());
                }
                i2++;
                i = i3;
            }
        }
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.text.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnnotatedString)) {
            return false;
        }
        AnnotatedString annotatedString = (AnnotatedString) obj;
        return Intrinsics.areEqual(this.text, annotatedString.text) && Intrinsics.areEqual(this.spanStylesOrNull, annotatedString.spanStylesOrNull) && Intrinsics.areEqual(this.paragraphStylesOrNull, annotatedString.paragraphStylesOrNull) && Intrinsics.areEqual(this.annotations, annotatedString.annotations);
    }

    public final List getSpanStyles() {
        List list = this.spanStylesOrNull;
        return list == null ? EmptyList.INSTANCE : list;
    }

    public final int hashCode() {
        int hashCode = this.text.hashCode() * 31;
        List list = this.spanStylesOrNull;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.paragraphStylesOrNull;
        int hashCode3 = (hashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.annotations;
        return hashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.text.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.text;
    }

    @Override // java.lang.CharSequence
    public final AnnotatedString subSequence(int i, int i2) {
        if (i > i2) {
            throw new IllegalArgumentException(("start (" + i + ") should be less or equal to end (" + i2 + ')').toString());
        }
        String str = this.text;
        if (i == 0 && i2 == str.length()) {
            return this;
        }
        String substring = str.substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return new AnnotatedString(substring, AnnotatedStringKt.access$filterRanges(i, i2, this.spanStylesOrNull), AnnotatedStringKt.access$filterRanges(i, i2, this.paragraphStylesOrNull), AnnotatedStringKt.access$filterRanges(i, i2, this.annotations));
    }

    public final class Builder implements Appendable {
        public final ArrayList annotations;
        public final ArrayList paragraphStyles;
        public final ArrayList spanStyles;
        public final StringBuilder text;

        public final class MutableRange {
            public final int end;
            public final Object item;
            public final int start;
            public final String tag;

            public /* synthetic */ MutableRange(int i, int i2, Object obj) {
                this(obj, i, i2, "");
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MutableRange)) {
                    return false;
                }
                MutableRange mutableRange = (MutableRange) obj;
                return Intrinsics.areEqual(this.item, mutableRange.item) && this.start == mutableRange.start && this.end == mutableRange.end && Intrinsics.areEqual(this.tag, mutableRange.tag);
            }

            public final int hashCode() {
                Object obj = this.item;
                return this.tag.hashCode() + Transition$$ExternalSyntheticOutline0.m(this.end, Transition$$ExternalSyntheticOutline0.m(this.start, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
            }

            public final Range toRange(int i) {
                int i2 = this.end;
                if (i2 != Integer.MIN_VALUE) {
                    i = i2;
                }
                if (i == Integer.MIN_VALUE) {
                    throw new IllegalStateException("Item.end should be set first");
                }
                return new Range(this.item, this.start, i, this.tag);
            }

            public final String toString() {
                return "MutableRange(item=" + this.item + ", start=" + this.start + ", end=" + this.end + ", tag=" + this.tag + ')';
            }

            public MutableRange(Object obj, int i, int i2, String str) {
                this.item = obj;
                this.start = i;
                this.end = i2;
                this.tag = str;
            }
        }

        public Builder() {
            this.text = new StringBuilder(16);
            this.spanStyles = new ArrayList();
            this.paragraphStyles = new ArrayList();
            this.annotations = new ArrayList();
            new ArrayList();
        }

        public final void addStyle(SpanStyle spanStyle, int i, int i2) {
            this.spanStyles.add(new MutableRange(i, i2, spanStyle));
        }

        @Override // java.lang.Appendable
        public final Appendable append(CharSequence charSequence) {
            if (charSequence instanceof AnnotatedString) {
                append((AnnotatedString) charSequence);
            } else {
                this.text.append(charSequence);
            }
            return this;
        }

        public final AnnotatedString toAnnotatedString() {
            StringBuilder sb = this.text;
            String sb2 = sb.toString();
            ArrayList arrayList = this.spanStyles;
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.add(((MutableRange) arrayList.get(i)).toRange(sb.length()));
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            ArrayList arrayList3 = this.paragraphStyles;
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size2 = arrayList3.size();
            for (int i2 = 0; i2 < size2; i2++) {
                arrayList4.add(((MutableRange) arrayList3.get(i2)).toRange(sb.length()));
            }
            if (arrayList4.isEmpty()) {
                arrayList4 = null;
            }
            ArrayList arrayList5 = this.annotations;
            ArrayList arrayList6 = new ArrayList(arrayList5.size());
            int size3 = arrayList5.size();
            for (int i3 = 0; i3 < size3; i3++) {
                arrayList6.add(((MutableRange) arrayList5.get(i3)).toRange(sb.length()));
            }
            return new AnnotatedString(sb2, arrayList2, arrayList4, arrayList6.isEmpty() ? null : arrayList6);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v3, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r13v4, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r13v5 */
        /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r4v10 */
        /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
        @Override // java.lang.Appendable
        public final Appendable append(CharSequence charSequence, int i, int i2) {
            ?? r4;
            ?? r13;
            boolean z = charSequence instanceof AnnotatedString;
            StringBuilder sb = this.text;
            if (z) {
                AnnotatedString annotatedString = (AnnotatedString) charSequence;
                int length = sb.length();
                sb.append((CharSequence) annotatedString.text, i, i2);
                List localSpanStyles = AnnotatedStringKt.getLocalSpanStyles(annotatedString, i, i2);
                if (localSpanStyles != null) {
                    int size = localSpanStyles.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        Range range = (Range) localSpanStyles.get(i3);
                        addStyle((SpanStyle) range.item, range.start + length, range.end + length);
                    }
                }
                List list = null;
                String str = annotatedString.text;
                if (i == i2 || (r4 = annotatedString.paragraphStylesOrNull) == 0) {
                    r4 = 0;
                } else if (i != 0 || i2 < str.length()) {
                    ArrayList arrayList = new ArrayList(r4.size());
                    int size2 = r4.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        Object obj = r4.get(i4);
                        Range range2 = (Range) obj;
                        if (AnnotatedStringKt.intersect(i, i2, range2.start, range2.end)) {
                            arrayList.add(obj);
                        }
                    }
                    r4 = new ArrayList(arrayList.size());
                    int size3 = arrayList.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        Range range3 = (Range) arrayList.get(i5);
                        r4.add(new Range(Collections.coerceIn(range3.start, i, i2) - i, Collections.coerceIn(range3.end, i, i2) - i, range3.item));
                    }
                }
                if (r4 != 0) {
                    int size4 = r4.size();
                    for (int i6 = 0; i6 < size4; i6++) {
                        Range range4 = (Range) r4.get(i6);
                        this.paragraphStyles.add(new MutableRange(range4.start + length, range4.end + length, (ParagraphStyle) range4.item));
                    }
                }
                if (i != i2 && (r13 = annotatedString.annotations) != 0) {
                    if (i != 0 || i2 < str.length()) {
                        ArrayList arrayList2 = new ArrayList(r13.size());
                        int size5 = r13.size();
                        for (int i7 = 0; i7 < size5; i7++) {
                            Object obj2 = r13.get(i7);
                            Range range5 = (Range) obj2;
                            if (AnnotatedStringKt.intersect(i, i2, range5.start, range5.end)) {
                                arrayList2.add(obj2);
                            }
                        }
                        r13 = new ArrayList(arrayList2.size());
                        int size6 = arrayList2.size();
                        for (int i8 = 0; i8 < size6; i8++) {
                            Range range6 = (Range) arrayList2.get(i8);
                            r13.add(new Range(range6.item, Collections.coerceIn(range6.start, i, i2) - i, Collections.coerceIn(range6.end, i, i2) - i, range6.tag));
                        }
                    }
                    list = r13;
                }
                if (list != null) {
                    int size7 = list.size();
                    for (int i9 = 0; i9 < size7; i9++) {
                        Range range7 = (Range) list.get(i9);
                        this.annotations.add(new MutableRange(range7.item, range7.start + length, range7.end + length, range7.tag));
                    }
                }
            } else {
                sb.append(charSequence, i, i2);
            }
            return this;
        }

        public Builder(AnnotatedString annotatedString) {
            this();
            append(annotatedString);
        }

        @Override // java.lang.Appendable
        public final Appendable append(char c) {
            this.text.append(c);
            return this;
        }

        public final void append(AnnotatedString annotatedString) {
            StringBuilder sb = this.text;
            int length = sb.length();
            sb.append(annotatedString.text);
            List list = annotatedString.spanStylesOrNull;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Range range = (Range) list.get(i);
                    addStyle((SpanStyle) range.item, range.start + length, range.end + length);
                }
            }
            List list2 = annotatedString.paragraphStylesOrNull;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Range range2 = (Range) list2.get(i2);
                    this.paragraphStyles.add(new MutableRange(range2.start + length, range2.end + length, (ParagraphStyle) range2.item));
                }
            }
            List list3 = annotatedString.annotations;
            if (list3 != null) {
                int size3 = list3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    Range range3 = (Range) list3.get(i3);
                    this.annotations.add(new MutableRange(range3.item, range3.start + length, range3.end + length, range3.tag));
                }
            }
        }
    }

    public final class Range {
        public final int end;
        public final Object item;
        public final int start;
        public final String tag;

        public Range(Object obj, int i, int i2, String str) {
            this.item = obj;
            this.start = i;
            this.end = i2;
            this.tag = str;
            if (i > i2) {
                throw new IllegalArgumentException("Reversed range is not supported");
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Range)) {
                return false;
            }
            Range range = (Range) obj;
            return Intrinsics.areEqual(this.item, range.item) && this.start == range.start && this.end == range.end && Intrinsics.areEqual(this.tag, range.tag);
        }

        public final int hashCode() {
            Object obj = this.item;
            return this.tag.hashCode() + Transition$$ExternalSyntheticOutline0.m(this.end, Transition$$ExternalSyntheticOutline0.m(this.start, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
        }

        public final String toString() {
            return "Range(item=" + this.item + ", start=" + this.start + ", end=" + this.end + ", tag=" + this.tag + ')';
        }

        public Range(int i, int i2, Object obj) {
            this(obj, i, i2, "");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.collections.EmptyList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AnnotatedString(String str, ArrayList arrayList, int i) {
        this(str, arrayList.isEmpty() ? null : arrayList, null, null);
        arrayList = (i & 2) != 0 ? EmptyList.INSTANCE : arrayList;
    }
}
