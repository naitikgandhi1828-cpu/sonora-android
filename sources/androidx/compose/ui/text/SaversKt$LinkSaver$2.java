package androidx.compose.ui.text;

import android.util.Log;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.Locale;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.intl.PlatformLocaleKt;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.extractor.ts.TsUtil;
import coil.network.HttpException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SaversKt$LinkSaver$2 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final SaversKt$LinkSaver$2 INSTANCE$1 = new SaversKt$LinkSaver$2(1, 1);
    public static final SaversKt$LinkSaver$2 INSTANCE$2 = new SaversKt$LinkSaver$2(1, 2);
    public static final SaversKt$LinkSaver$2 INSTANCE$3 = new SaversKt$LinkSaver$2(1, 3);
    public static final SaversKt$LinkSaver$2 INSTANCE$4 = new SaversKt$LinkSaver$2(1, 4);
    public static final SaversKt$LinkSaver$2 INSTANCE$5 = new SaversKt$LinkSaver$2(1, 5);
    public static final SaversKt$LinkSaver$2 INSTANCE$6 = new SaversKt$LinkSaver$2(1, 6);
    public static final SaversKt$LinkSaver$2 INSTANCE$7 = new SaversKt$LinkSaver$2(1, 7);
    public static final SaversKt$LinkSaver$2 INSTANCE = new SaversKt$LinkSaver$2(1, 0);
    public static final SaversKt$LinkSaver$2 INSTANCE$8 = new SaversKt$LinkSaver$2(1, 8);
    public static final SaversKt$LinkSaver$2 INSTANCE$9 = new SaversKt$LinkSaver$2(1, 9);
    public static final SaversKt$LinkSaver$2 INSTANCE$10 = new SaversKt$LinkSaver$2(1, 10);
    public static final SaversKt$LinkSaver$2 INSTANCE$11 = new SaversKt$LinkSaver$2(1, 11);
    public static final SaversKt$LinkSaver$2 INSTANCE$12 = new SaversKt$LinkSaver$2(1, 12);
    public static final SaversKt$LinkSaver$2 INSTANCE$13 = new SaversKt$LinkSaver$2(1, 13);
    public static final SaversKt$LinkSaver$2 INSTANCE$14 = new SaversKt$LinkSaver$2(1, 14);
    public static final SaversKt$LinkSaver$2 INSTANCE$15 = new SaversKt$LinkSaver$2(1, 15);
    public static final SaversKt$LinkSaver$2 INSTANCE$16 = new SaversKt$LinkSaver$2(1, 16);
    public static final SaversKt$LinkSaver$2 INSTANCE$17 = new SaversKt$LinkSaver$2(1, 17);
    public static final SaversKt$LinkSaver$2 INSTANCE$18 = new SaversKt$LinkSaver$2(1, 18);
    public static final SaversKt$LinkSaver$2 INSTANCE$19 = new SaversKt$LinkSaver$2(1, 19);
    public static final SaversKt$LinkSaver$2 INSTANCE$20 = new SaversKt$LinkSaver$2(1, 20);
    public static final SaversKt$LinkSaver$2 INSTANCE$21 = new SaversKt$LinkSaver$2(1, 21);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SaversKt$LinkSaver$2(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    /* JADX WARN: Type inference failed for: r10v5, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r11v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r3v31, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r3v39, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r3v62, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r4v40, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r5v24, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r5v31, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r6v13, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 0;
        TextLinkStyles textLinkStyles = null;
        r9 = null;
        SpanStyle spanStyle = null;
        r9 = null;
        TextUnit textUnit = null;
        r9 = null;
        Shadow shadow = null;
        r9 = null;
        TextIndent textIndent = null;
        r9 = null;
        TextLinkStyles textLinkStyles2 = null;
        r9 = null;
        LinkAnnotation.Clickable clickable = null;
        r9 = null;
        LinkAnnotation.Url url = null;
        r9 = null;
        UrlAnnotation urlAnnotation = null;
        r9 = null;
        VerbatimTtsAnnotation verbatimTtsAnnotation = null;
        r9 = null;
        SpanStyle spanStyle2 = null;
        r9 = null;
        ParagraphStyle paragraphStyle = null;
        r9 = null;
        List list = null;
        textLinkStyles = null;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj2 = list2.get(0);
                String str = obj2 != null ? (String) obj2 : null;
                Intrinsics.checkNotNull(str);
                Object obj3 = list2.get(1);
                LoaderManagerImpl loaderManagerImpl = SaversKt.TextLinkStylesSaver;
                if (!Intrinsics.areEqual(obj3, Boolean.FALSE) && obj3 != null) {
                    textLinkStyles = (TextLinkStyles) ((Function1) loaderManagerImpl.mLoaderViewModel).invoke(obj3);
                }
                return new LinkAnnotation.Url(str, textLinkStyles);
            case 1:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list3 = (List) obj;
                Object obj4 = list3.get(1);
                LoaderManagerImpl loaderManagerImpl2 = SaversKt.AnnotationRangeListSaver;
                Boolean bool = Boolean.FALSE;
                List list4 = (Intrinsics.areEqual(obj4, bool) || obj4 == null) ? null : (List) ((Function1) loaderManagerImpl2.mLoaderViewModel).invoke(obj4);
                Object obj5 = list3.get(2);
                List list5 = (Intrinsics.areEqual(obj5, bool) || obj5 == null) ? null : (List) ((Function1) loaderManagerImpl2.mLoaderViewModel).invoke(obj5);
                Object obj6 = list3.get(0);
                String str2 = obj6 != null ? (String) obj6 : null;
                Intrinsics.checkNotNull(str2);
                if (list4 == null || list4.isEmpty()) {
                    list4 = null;
                }
                if (list5 == null || list5.isEmpty()) {
                    list5 = null;
                }
                Object obj7 = list3.get(3);
                if (!Intrinsics.areEqual(obj7, bool) && obj7 != null) {
                    list = (List) ((Function1) loaderManagerImpl2.mLoaderViewModel).invoke(obj7);
                }
                return new AnnotatedString(str2, list4, list5, list);
            case 2:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list6 = (List) obj;
                ArrayList arrayList = new ArrayList(list6.size());
                int size = list6.size();
                while (i < size) {
                    Object obj8 = list6.get(i);
                    AnnotatedString.Range range = (Intrinsics.areEqual(obj8, Boolean.FALSE) || obj8 == null) ? null : (AnnotatedString.Range) ((Function1) SaversKt.AnnotationRangeSaver.mLoaderViewModel).invoke(obj8);
                    Intrinsics.checkNotNull(range);
                    arrayList.add(range);
                    i++;
                }
                return arrayList;
            case 3:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list7 = (List) obj;
                Object obj9 = list7.get(0);
                AnnotationType annotationType = obj9 != null ? (AnnotationType) obj9 : null;
                Intrinsics.checkNotNull(annotationType);
                Object obj10 = list7.get(2);
                Integer num = obj10 != null ? (Integer) obj10 : null;
                Intrinsics.checkNotNull(num);
                int intValue = num.intValue();
                Object obj11 = list7.get(3);
                Integer num2 = obj11 != null ? (Integer) obj11 : null;
                Intrinsics.checkNotNull(num2);
                int intValue2 = num2.intValue();
                Object obj12 = list7.get(4);
                String str3 = obj12 != null ? (String) obj12 : null;
                Intrinsics.checkNotNull(str3);
                switch (annotationType.ordinal()) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        Object obj13 = list7.get(1);
                        LoaderManagerImpl loaderManagerImpl3 = SaversKt.ParagraphStyleSaver;
                        if (!Intrinsics.areEqual(obj13, Boolean.FALSE) && obj13 != null) {
                            paragraphStyle = (ParagraphStyle) ((Function1) loaderManagerImpl3.mLoaderViewModel).invoke(obj13);
                        }
                        Intrinsics.checkNotNull(paragraphStyle);
                        return new AnnotatedString.Range(paragraphStyle, intValue, intValue2, str3);
                    case 1:
                        Object obj14 = list7.get(1);
                        LoaderManagerImpl loaderManagerImpl4 = SaversKt.SpanStyleSaver;
                        if (!Intrinsics.areEqual(obj14, Boolean.FALSE) && obj14 != null) {
                            spanStyle2 = (SpanStyle) ((Function1) loaderManagerImpl4.mLoaderViewModel).invoke(obj14);
                        }
                        Intrinsics.checkNotNull(spanStyle2);
                        return new AnnotatedString.Range(spanStyle2, intValue, intValue2, str3);
                    case 2:
                        Object obj15 = list7.get(1);
                        LoaderManagerImpl loaderManagerImpl5 = SaversKt.VerbatimTtsAnnotationSaver;
                        if (!Intrinsics.areEqual(obj15, Boolean.FALSE) && obj15 != null) {
                            verbatimTtsAnnotation = (VerbatimTtsAnnotation) ((Function1) loaderManagerImpl5.mLoaderViewModel).invoke(obj15);
                        }
                        Intrinsics.checkNotNull(verbatimTtsAnnotation);
                        return new AnnotatedString.Range(verbatimTtsAnnotation, intValue, intValue2, str3);
                    case 3:
                        Object obj16 = list7.get(1);
                        LoaderManagerImpl loaderManagerImpl6 = SaversKt.UrlAnnotationSaver;
                        if (!Intrinsics.areEqual(obj16, Boolean.FALSE) && obj16 != null) {
                            urlAnnotation = (UrlAnnotation) ((Function1) loaderManagerImpl6.mLoaderViewModel).invoke(obj16);
                        }
                        Intrinsics.checkNotNull(urlAnnotation);
                        return new AnnotatedString.Range(urlAnnotation, intValue, intValue2, str3);
                    case 4:
                        Object obj17 = list7.get(1);
                        LoaderManagerImpl loaderManagerImpl7 = SaversKt.LinkSaver;
                        if (!Intrinsics.areEqual(obj17, Boolean.FALSE) && obj17 != null) {
                            url = (LinkAnnotation.Url) ((Function1) loaderManagerImpl7.mLoaderViewModel).invoke(obj17);
                        }
                        Intrinsics.checkNotNull(url);
                        return new AnnotatedString.Range(url, intValue, intValue2, str3);
                    case OffsetKt.Right /* 5 */:
                        Object obj18 = list7.get(1);
                        LoaderManagerImpl loaderManagerImpl8 = SaversKt.ClickableSaver;
                        if (!Intrinsics.areEqual(obj18, Boolean.FALSE) && obj18 != null) {
                            clickable = (LinkAnnotation.Clickable) ((Function1) loaderManagerImpl8.mLoaderViewModel).invoke(obj18);
                        }
                        Intrinsics.checkNotNull(clickable);
                        return new AnnotatedString.Range(clickable, intValue, intValue2, str3);
                    case OffsetKt.End /* 6 */:
                        Object obj19 = list7.get(1);
                        String str4 = obj19 != null ? (String) obj19 : null;
                        Intrinsics.checkNotNull(str4);
                        return new AnnotatedString.Range(str4, intValue, intValue2, str3);
                    default:
                        throw new HttpException();
                }
            case 4:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                return new BaselineShift(((Float) obj).floatValue());
            case OffsetKt.Right /* 5 */:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list8 = (List) obj;
                Object obj20 = list8.get(0);
                String str5 = obj20 != null ? (String) obj20 : null;
                Intrinsics.checkNotNull(str5);
                Object obj21 = list8.get(1);
                LoaderManagerImpl loaderManagerImpl9 = SaversKt.TextLinkStylesSaver;
                if (!Intrinsics.areEqual(obj21, Boolean.FALSE) && obj21 != null) {
                    textLinkStyles2 = (TextLinkStyles) ((Function1) loaderManagerImpl9.mLoaderViewModel).invoke(obj21);
                }
                return new LinkAnnotation.Clickable(str5, textLinkStyles2);
            case OffsetKt.End /* 6 */:
                if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                    return new Color(Color.Unspecified);
                }
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                return new Color(ColorKt.Color(((Integer) obj).intValue()));
            case 7:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                return new FontWeight(((Integer) obj).intValue());
            case 8:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list9 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list9.size());
                int size2 = list9.size();
                while (i < size2) {
                    Object obj22 = list9.get(i);
                    Locale locale = (Intrinsics.areEqual(obj22, Boolean.FALSE) || obj22 == null) ? null : (Locale) ((Function1) SaversKt.LocaleSaver.mLoaderViewModel).invoke(obj22);
                    Intrinsics.checkNotNull(locale);
                    arrayList2.add(locale);
                    i++;
                }
                return new LocaleList(arrayList2);
            case OffsetKt.Start /* 9 */:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                String str6 = (String) obj;
                PlatformLocaleKt.platformLocaleDelegate.getClass();
                java.util.Locale forLanguageTag = java.util.Locale.forLanguageTag(str6);
                if (Intrinsics.areEqual(forLanguageTag.toLanguageTag(), "und")) {
                    Log.e("Locale", "The language tag " + str6 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                }
                return new Locale(forLanguageTag);
            case OffsetKt.Left /* 10 */:
                if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                    return new Offset(9205357640488583168L);
                }
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list10 = (List) obj;
                Object obj23 = list10.get(0);
                Float f = obj23 != null ? (Float) obj23 : null;
                Intrinsics.checkNotNull(f);
                float floatValue = f.floatValue();
                Object obj24 = list10.get(1);
                Float f2 = obj24 != null ? (Float) obj24 : null;
                Intrinsics.checkNotNull(f2);
                return new Offset(TsUtil.Offset(floatValue, f2.floatValue()));
            case 11:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list11 = (List) obj;
                Object obj25 = list11.get(0);
                TextAlign textAlign = obj25 != null ? (TextAlign) obj25 : null;
                Intrinsics.checkNotNull(textAlign);
                Object obj26 = list11.get(1);
                TextDirection textDirection = obj26 != null ? (TextDirection) obj26 : null;
                Intrinsics.checkNotNull(textDirection);
                Object obj27 = list11.get(2);
                TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$1 = SaversKt.TextUnitSaver;
                Boolean bool2 = Boolean.FALSE;
                TextUnit textUnit2 = ((Intrinsics.areEqual(obj27, bool2) && saversKt$NonNullValueClassSaver$1 == null) || obj27 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$1.$restore.invoke(obj27);
                Intrinsics.checkNotNull(textUnit2);
                Object obj28 = list11.get(3);
                TextIndent textIndent2 = TextIndent.None;
                LoaderManagerImpl loaderManagerImpl10 = SaversKt.TextIndentSaver;
                if (!Intrinsics.areEqual(obj28, bool2) && obj28 != null) {
                    textIndent = (TextIndent) ((Function1) loaderManagerImpl10.mLoaderViewModel).invoke(obj28);
                }
                return new ParagraphStyle(textAlign.value, textDirection.value, textUnit2.packedValue, textIndent, null, null, 0, Integer.MIN_VALUE, null);
            case 12:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list12 = (List) obj;
                Object obj29 = list12.get(0);
                int i2 = Color.$r8$clinit;
                SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$12 = SaversKt.ColorSaver;
                Boolean bool3 = Boolean.FALSE;
                Color color = ((Intrinsics.areEqual(obj29, bool3) && saversKt$NonNullValueClassSaver$12 == null) || obj29 == null) ? null : (Color) saversKt$NonNullValueClassSaver$12.$restore.invoke(obj29);
                Intrinsics.checkNotNull(color);
                Object obj30 = list12.get(1);
                SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$13 = SaversKt.OffsetSaver;
                Offset offset = ((Intrinsics.areEqual(obj30, bool3) && saversKt$NonNullValueClassSaver$13 == null) || obj30 == null) ? null : (Offset) saversKt$NonNullValueClassSaver$13.$restore.invoke(obj30);
                Intrinsics.checkNotNull(offset);
                Object obj31 = list12.get(2);
                Float f3 = obj31 != null ? (Float) obj31 : null;
                Intrinsics.checkNotNull(f3);
                return new Shadow(f3.floatValue(), color.value, offset.packedValue);
            case 13:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list13 = (List) obj;
                Object obj32 = list13.get(0);
                int i3 = Color.$r8$clinit;
                SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$14 = SaversKt.ColorSaver;
                Boolean bool4 = Boolean.FALSE;
                Color color2 = ((Intrinsics.areEqual(obj32, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj32 == null) ? null : (Color) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj32);
                Intrinsics.checkNotNull(color2);
                Object obj33 = list13.get(1);
                TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$15 = SaversKt.TextUnitSaver;
                TextUnit textUnit3 = ((Intrinsics.areEqual(obj33, bool4) && saversKt$NonNullValueClassSaver$15 == null) || obj33 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj33);
                Intrinsics.checkNotNull(textUnit3);
                Object obj34 = list13.get(2);
                FontWeight fontWeight = FontWeight.W600;
                FontWeight fontWeight2 = (Intrinsics.areEqual(obj34, bool4) || obj34 == null) ? null : (FontWeight) ((Function1) SaversKt.FontWeightSaver.mLoaderViewModel).invoke(obj34);
                Object obj35 = list13.get(3);
                FontStyle fontStyle = obj35 != null ? (FontStyle) obj35 : null;
                Object obj36 = list13.get(4);
                FontSynthesis fontSynthesis = obj36 != null ? (FontSynthesis) obj36 : null;
                Object obj37 = list13.get(6);
                String str7 = obj37 != null ? (String) obj37 : null;
                Object obj38 = list13.get(7);
                TextUnit textUnit4 = ((Intrinsics.areEqual(obj38, bool4) && saversKt$NonNullValueClassSaver$15 == null) || obj38 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$15.$restore.invoke(obj38);
                Intrinsics.checkNotNull(textUnit4);
                Object obj39 = list13.get(8);
                BaselineShift baselineShift = (Intrinsics.areEqual(obj39, bool4) || obj39 == null) ? null : (BaselineShift) ((Function1) SaversKt.BaselineShiftSaver.mLoaderViewModel).invoke(obj39);
                Object obj40 = list13.get(9);
                TextGeometricTransform textGeometricTransform = (Intrinsics.areEqual(obj40, bool4) || obj40 == null) ? null : (TextGeometricTransform) ((Function1) SaversKt.TextGeometricTransformSaver.mLoaderViewModel).invoke(obj40);
                Object obj41 = list13.get(10);
                LocaleList localeList = LocaleList.Empty;
                LocaleList localeList2 = (Intrinsics.areEqual(obj41, bool4) || obj41 == null) ? null : (LocaleList) ((Function1) SaversKt.LocaleListSaver.mLoaderViewModel).invoke(obj41);
                Object obj42 = list13.get(11);
                Color color3 = ((Intrinsics.areEqual(obj42, bool4) && saversKt$NonNullValueClassSaver$14 == null) || obj42 == null) ? null : (Color) saversKt$NonNullValueClassSaver$14.$restore.invoke(obj42);
                Intrinsics.checkNotNull(color3);
                Object obj43 = list13.get(12);
                TextDecoration textDecoration = (Intrinsics.areEqual(obj43, bool4) || obj43 == null) ? null : (TextDecoration) ((Function1) SaversKt.TextDecorationSaver.mLoaderViewModel).invoke(obj43);
                Object obj44 = list13.get(13);
                Shadow shadow2 = Shadow.None;
                LoaderManagerImpl loaderManagerImpl11 = SaversKt.ShadowSaver;
                if (!Intrinsics.areEqual(obj44, bool4) && obj44 != null) {
                    shadow = (Shadow) ((Function1) loaderManagerImpl11.mLoaderViewModel).invoke(obj44);
                }
                return new SpanStyle(color2.value, textUnit3.packedValue, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str7, textUnit4.packedValue, baselineShift, textGeometricTransform, localeList2, color3.value, textDecoration, shadow, 49184);
            case 14:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                return new TextDecoration(((Integer) obj).intValue());
            case OffsetKt.Horizontal /* 15 */:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
                List list14 = (List) obj;
                return new TextGeometricTransform(((Number) list14.get(0)).floatValue(), ((Number) list14.get(1)).floatValue());
            case 16:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list15 = (List) obj;
                Object obj45 = list15.get(0);
                TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                SaversKt$NonNullValueClassSaver$1 saversKt$NonNullValueClassSaver$16 = SaversKt.TextUnitSaver;
                Boolean bool5 = Boolean.FALSE;
                TextUnit textUnit5 = ((Intrinsics.areEqual(obj45, bool5) && saversKt$NonNullValueClassSaver$16 == null) || obj45 == null) ? null : (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj45);
                Intrinsics.checkNotNull(textUnit5);
                Object obj46 = list15.get(1);
                if ((!Intrinsics.areEqual(obj46, bool5) || saversKt$NonNullValueClassSaver$16 != null) && obj46 != null) {
                    textUnit = (TextUnit) saversKt$NonNullValueClassSaver$16.$restore.invoke(obj46);
                }
                Intrinsics.checkNotNull(textUnit);
                return new TextIndent(textUnit5.packedValue, textUnit.packedValue);
            case 17:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list16 = (List) obj;
                Object obj47 = list16.get(0);
                LoaderManagerImpl loaderManagerImpl12 = SaversKt.SpanStyleSaver;
                Boolean bool6 = Boolean.FALSE;
                SpanStyle spanStyle3 = (Intrinsics.areEqual(obj47, bool6) || obj47 == null) ? null : (SpanStyle) ((Function1) loaderManagerImpl12.mLoaderViewModel).invoke(obj47);
                Object obj48 = list16.get(1);
                SpanStyle spanStyle4 = (Intrinsics.areEqual(obj48, bool6) || obj48 == null) ? null : (SpanStyle) ((Function1) loaderManagerImpl12.mLoaderViewModel).invoke(obj48);
                Object obj49 = list16.get(2);
                SpanStyle spanStyle5 = (Intrinsics.areEqual(obj49, bool6) || obj49 == null) ? null : (SpanStyle) ((Function1) loaderManagerImpl12.mLoaderViewModel).invoke(obj49);
                Object obj50 = list16.get(3);
                if (!Intrinsics.areEqual(obj50, bool6) && obj50 != null) {
                    spanStyle = (SpanStyle) ((Function1) loaderManagerImpl12.mLoaderViewModel).invoke(obj50);
                }
                return new TextLinkStyles(spanStyle3, spanStyle4, spanStyle5, spanStyle);
            case 18:
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list17 = (List) obj;
                Object obj51 = list17.get(0);
                Integer num3 = obj51 != null ? (Integer) obj51 : null;
                Intrinsics.checkNotNull(num3);
                int intValue3 = num3.intValue();
                Object obj52 = list17.get(1);
                Integer num4 = obj52 != null ? (Integer) obj52 : null;
                Intrinsics.checkNotNull(num4);
                return new TextRange(TextRangeKt.TextRange(intValue3, num4.intValue()));
            case 19:
                if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                    return new TextUnit(TextUnit.Unspecified);
                }
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list18 = (List) obj;
                Object obj53 = list18.get(0);
                Float f4 = obj53 != null ? (Float) obj53 : null;
                Intrinsics.checkNotNull(f4);
                float floatValue2 = f4.floatValue();
                Object obj54 = list18.get(1);
                TextUnitType textUnitType = obj54 != null ? (TextUnitType) obj54 : null;
                Intrinsics.checkNotNull(textUnitType);
                return new TextUnit(TextUnitKt.pack(floatValue2, textUnitType.type));
            case 20:
                String str8 = obj != null ? (String) obj : null;
                Intrinsics.checkNotNull(str8);
                return new UrlAnnotation(str8);
            default:
                String str9 = obj != null ? (String) obj : null;
                Intrinsics.checkNotNull(str9);
                return new VerbatimTtsAnnotation(str9);
        }
    }
}
