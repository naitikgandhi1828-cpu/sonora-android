package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import androidx.collection.internal.Lock;
import androidx.compose.foundation.IndicationKt$indication$2;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.State;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.ParagraphIntrinsics;
import androidx.compose.ui.text.ParagraphStyle;
import androidx.compose.ui.text.PlatformParagraphStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.android.CharSequenceCharacterIterator;
import androidx.compose.ui.text.android.LayoutIntrinsics;
import androidx.compose.ui.text.android.style.LetterSpacingSpanEm;
import androidx.compose.ui.text.android.style.LetterSpacingSpanPx;
import androidx.compose.ui.text.android.style.LineHeightStyleSpan;
import androidx.compose.ui.text.android.style.ShadowSpan;
import androidx.compose.ui.text.android.style.SkewXSpan;
import androidx.compose.ui.text.android.style.TextDecorationSpan;
import androidx.compose.ui.text.android.style.TypefaceSpan;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.TypefaceResult$Immutable;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.intl.PlatformLocaleKt;
import androidx.compose.ui.text.platform.extensions.LocaleListHelperMethods;
import androidx.compose.ui.text.platform.style.DrawStyleSpan;
import androidx.compose.ui.text.platform.style.ShaderBrushSpan;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.TypefaceEmojiSpan;
import androidx.emoji2.text.UnprecomputeTextOnModificationSpannable;
import androidx.loader.app.LoaderManagerImpl;
import androidx.tracing.Trace;
import coil.ImageLoader$Builder;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class AndroidParagraphIntrinsics implements ParagraphIntrinsics {
    public final CharSequence charSequence;
    public final Density density;
    public final boolean emojiCompatProcessed;
    public final FontFamily.Resolver fontFamilyResolver;
    public final LayoutIntrinsics layoutIntrinsics;
    public final List placeholders;
    public ImageLoader$Builder resolvedTypefaces;
    public final List spanStyles;
    public final TextStyle style;
    public final String text;
    public final int textDirectionHeuristic;
    public final AndroidTextPaint textPaint;

    /* JADX WARN: Code restructure failed: missing block: B:513:0x00b7, code lost:
    
        if (r4 == 1) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x08ba  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AndroidParagraphIntrinsics(String str, TextStyle textStyle, List list, List list2, FontFamily.Resolver resolver, Density density) {
        Locale locale;
        int i;
        int i2;
        SpanStyle spanStyle;
        boolean m594equalsimpl0;
        FontFamily fontFamily;
        LocaleList localeList;
        String str2;
        TextGeometricTransform textGeometricTransform;
        long j;
        SpanStyle spanStyle2;
        String str3;
        TextStyle textStyle2;
        boolean z;
        Spannable spannable;
        long m589getTypeUIouoOA;
        float f;
        float m590getValueimpl;
        float f2;
        int i3;
        TextIndent textIndent;
        SelectionManager.AnonymousClass2 anonymousClass2;
        List list3;
        ArrayList arrayList;
        int size;
        int i4;
        ArrayList arrayList2;
        SpanStyle spanStyle3;
        Integer[] numArr;
        int i5;
        int size2;
        boolean z2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable;
        int i12;
        TypefaceEmojiSpan[] typefaceEmojiSpanArr;
        int i13;
        AnnotatedString.Range range;
        LocaleList localeList2;
        Typeface typeface;
        int i14 = 1;
        this.text = str;
        this.style = textStyle;
        List list4 = list;
        this.spanStyles = list4;
        this.placeholders = list2;
        this.fontFamilyResolver = resolver;
        this.density = density;
        float density2 = density.getDensity();
        AndroidTextPaint androidTextPaint = new AndroidTextPaint(1);
        ((TextPaint) androidTextPaint).density = density2;
        androidTextPaint.textDecoration = TextDecoration.None;
        androidTextPaint.backingBlendMode = 3;
        androidTextPaint.shadow = Shadow.None;
        this.textPaint = androidTextPaint;
        PlatformTextStyle platformTextStyle = textStyle.platformStyle;
        DrawResult drawResult = EmojiCompatStatus.delegate;
        DrawResult drawResult2 = EmojiCompatStatus.delegate;
        State state = (State) drawResult2.block;
        if (state == null) {
            if (EmojiCompat.isConfigured()) {
                state = drawResult2.getFontLoadState();
                drawResult2.block = state;
            } else {
                state = AndroidTextPaint_androidKt.Falsey;
            }
        }
        this.emojiCompatProcessed = ((Boolean) state.getValue()).booleanValue();
        int i15 = textStyle.paragraphStyle.textDirection;
        LocaleList localeList3 = textStyle.spanStyle.localeList;
        if (!TextDirection.m556equalsimpl0(i15, 4)) {
            if (!TextDirection.m556equalsimpl0(i15, 5)) {
                if (TextDirection.m556equalsimpl0(i15, 1)) {
                    i = 0;
                } else if (TextDirection.m556equalsimpl0(i15, 2)) {
                    i = 1;
                } else {
                    if (!(TextDirection.m556equalsimpl0(i15, 3) ? true : TextDirection.m556equalsimpl0(i15, Integer.MIN_VALUE))) {
                        throw new IllegalStateException("Invalid TextDirection.");
                    }
                    int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((localeList3 == null || (locale = ((androidx.compose.ui.text.intl.Locale) localeList3.localeList.get(0)).platformLocale) == null) ? Locale.getDefault() : locale);
                    if (layoutDirectionFromLocale != 0) {
                    }
                }
                this.textDirectionHeuristic = i;
                SelectionManager.AnonymousClass2 anonymousClass22 = new SelectionManager.AnonymousClass2(i14, this);
                TextMotion textMotion = textStyle.paragraphStyle.textMotion;
                textMotion = textMotion == null ? TextMotion.Static : textMotion;
                androidTextPaint.setFlags(textMotion.subpixelTextPositioning ? androidTextPaint.getFlags() | 128 : androidTextPaint.getFlags() & (-129));
                i2 = textMotion.linearity;
                if (i2 == 1) {
                    androidTextPaint.setFlags(androidTextPaint.getFlags() | 64);
                    androidTextPaint.setHinting(0);
                } else if (i2 == 2) {
                    androidTextPaint.getFlags();
                    androidTextPaint.setHinting(1);
                } else if (i2 == 3) {
                    androidTextPaint.getFlags();
                    androidTextPaint.setHinting(0);
                } else {
                    androidTextPaint.getFlags();
                }
                spanStyle = textStyle.spanStyle;
                boolean isEmpty = list.isEmpty();
                long m589getTypeUIouoOA2 = TextUnit.m589getTypeUIouoOA(spanStyle.fontSize);
                m594equalsimpl0 = TextUnitType.m594equalsimpl0(m589getTypeUIouoOA2, 4294967296L);
                long j2 = spanStyle.fontSize;
                if (m594equalsimpl0) {
                    androidTextPaint.setTextSize(density.mo58toPxR2X_6o(j2));
                } else if (TextUnitType.m594equalsimpl0(m589getTypeUIouoOA2, 8589934592L)) {
                    androidTextPaint.setTextSize(TextUnit.m590getValueimpl(j2) * androidTextPaint.getTextSize());
                }
                fontFamily = spanStyle.fontFamily;
                if ((fontFamily != null && spanStyle.fontStyle == null && spanStyle.fontWeight == null) ? false : true) {
                    FontWeight fontWeight = spanStyle.fontWeight;
                    fontWeight = fontWeight == null ? FontWeight.Normal : fontWeight;
                    FontStyle fontStyle = spanStyle.fontStyle;
                    int i16 = fontStyle != null ? fontStyle.value : 0;
                    FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                    TypefaceResult$Immutable m537resolveDPcqOEQ = ((FontFamilyResolverImpl) resolver).m537resolveDPcqOEQ(fontFamily, fontWeight, i16, fontSynthesis != null ? fontSynthesis.value : 1);
                    if (m537resolveDPcqOEQ instanceof TypefaceResult$Immutable) {
                        Object obj = m537resolveDPcqOEQ.value;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.graphics.Typeface");
                        typeface = (Typeface) obj;
                    } else {
                        ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder(m537resolveDPcqOEQ, this.resolvedTypefaces);
                        this.resolvedTypefaces = imageLoader$Builder;
                        Object obj2 = imageLoader$Builder.options;
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.graphics.Typeface");
                        typeface = (Typeface) obj2;
                    }
                    androidTextPaint.setTypeface(typeface);
                }
                localeList = spanStyle.localeList;
                if (localeList != null) {
                    LocaleList localeList4 = LocaleList.Empty;
                    ImageLoader$Builder imageLoader$Builder2 = PlatformLocaleKt.platformLocaleDelegate;
                    imageLoader$Builder2.getClass();
                    android.os.LocaleList localeList5 = android.os.LocaleList.getDefault();
                    synchronized (((Lock) imageLoader$Builder2.options)) {
                        try {
                            localeList2 = (LocaleList) imageLoader$Builder2.defaults;
                            if (localeList2 == null || localeList5 != ((android.os.LocaleList) imageLoader$Builder2.applicationContext)) {
                                int size3 = localeList5.size();
                                ArrayList arrayList3 = new ArrayList(size3);
                                for (int i17 = 0; i17 < size3; i17++) {
                                    arrayList3.add(new androidx.compose.ui.text.intl.Locale(localeList5.get(i17)));
                                }
                                localeList2 = new LocaleList(arrayList3);
                                imageLoader$Builder2.applicationContext = localeList5;
                                imageLoader$Builder2.defaults = localeList2;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (!localeList.equals(localeList2)) {
                        LocaleListHelperMethods.INSTANCE.setTextLocales(androidTextPaint, localeList);
                    }
                }
                str2 = spanStyle.fontFeatureSettings;
                if (str2 != null && !str2.equals("")) {
                    androidTextPaint.setFontFeatureSettings(str2);
                }
                textGeometricTransform = spanStyle.textGeometricTransform;
                if (textGeometricTransform != null && !textGeometricTransform.equals(TextGeometricTransform.None)) {
                    androidTextPaint.setTextScaleX(androidTextPaint.getTextScaleX() * textGeometricTransform.scaleX);
                    androidTextPaint.setTextSkewX(androidTextPaint.getTextSkewX() + textGeometricTransform.skewX);
                }
                TextForegroundStyle textForegroundStyle = spanStyle.textForegroundStyle;
                androidTextPaint.m550setColor8_81llA(textForegroundStyle.mo552getColor0d7_KjU());
                androidTextPaint.m549setBrush12SF9DM(textForegroundStyle.getBrush(), 9205357640488583168L, textForegroundStyle.getAlpha());
                androidTextPaint.setShadow(spanStyle.shadow);
                androidTextPaint.setTextDecoration(spanStyle.textDecoration);
                androidTextPaint.setDrawStyle(spanStyle.drawStyle);
                j = spanStyle.letterSpacing;
                if (!TextUnitType.m594equalsimpl0(TextUnit.m589getTypeUIouoOA(j), 4294967296L) && TextUnit.m590getValueimpl(j) != 0.0f) {
                    float textScaleX = androidTextPaint.getTextScaleX() * androidTextPaint.getTextSize();
                    float mo58toPxR2X_6o = density.mo58toPxR2X_6o(j);
                    if (textScaleX != 0.0f) {
                        androidTextPaint.setLetterSpacing(mo58toPxR2X_6o / textScaleX);
                    }
                } else if (TextUnitType.m594equalsimpl0(TextUnit.m589getTypeUIouoOA(j), 8589934592L)) {
                    androidTextPaint.setLetterSpacing(TextUnit.m590getValueimpl(j));
                }
                boolean z3 = isEmpty && TextUnitType.m594equalsimpl0(TextUnit.m589getTypeUIouoOA(j), 4294967296L) && TextUnit.m590getValueimpl(j) != 0.0f;
                long j3 = Color.Unspecified;
                long j4 = spanStyle.background;
                boolean z4 = Color.m314equalsimpl0(j4, j3) && !Color.m314equalsimpl0(j4, Color.Transparent);
                BaselineShift baselineShift = spanStyle.baselineShift;
                boolean z5 = baselineShift == null && Float.compare(baselineShift.multiplier, 0.0f) != 0;
                spanStyle2 = (!z3 || z4 || z5) ? new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, z3 ? j : TextUnit.Unspecified, z5 ? baselineShift : null, (TextGeometricTransform) null, (LocaleList) null, z4 ? j4 : j3, (TextDecoration) null, (Shadow) null, 63103) : null;
                if (spanStyle2 != null) {
                    int size4 = list.size() + 1;
                    ArrayList arrayList4 = new ArrayList(size4);
                    int i18 = 0;
                    while (i18 < size4) {
                        if (i18 == 0) {
                            range = new AnnotatedString.Range(0, this.text.length(), spanStyle2);
                            i13 = 1;
                        } else {
                            i13 = 1;
                            range = (AnnotatedString.Range) this.spanStyles.get(i18 - 1);
                        }
                        arrayList4.add(range);
                        i18 += i13;
                    }
                    list4 = arrayList4;
                }
                str3 = this.text;
                float textSize = this.textPaint.getTextSize();
                textStyle2 = this.style;
                List list5 = this.placeholders;
                Density density3 = this.density;
                z = this.emojiCompatProcessed;
                AndroidParagraphHelper_androidKt$NoopSpan$1 androidParagraphHelper_androidKt$NoopSpan$1 = AndroidParagraphHelper_androidKt.NoopSpan;
                if (z || !EmojiCompat.isConfigured()) {
                    spannable = str3;
                } else {
                    PlatformTextStyle platformTextStyle2 = textStyle2.platformStyle;
                    if (platformTextStyle2 != null) {
                        PlatformParagraphStyle platformParagraphStyle = platformTextStyle2.paragraphStyle;
                    }
                    EmojiCompat emojiCompat = EmojiCompat.get();
                    int length = str3.length();
                    if (!(emojiCompat.getLoadState() == 1)) {
                        throw new IllegalStateException("Not initialized yet");
                    }
                    if (length < 0) {
                        throw new IllegalArgumentException("end cannot be negative");
                    }
                    if (!(length >= 0)) {
                        throw new IllegalArgumentException("start should be <= than end");
                    }
                    if (!(str3.length() >= 0)) {
                        throw new IllegalArgumentException("start should be < than charSequence length");
                    }
                    if (!(length <= str3.length())) {
                        throw new IllegalArgumentException("end should be < than charSequence length");
                    }
                    if (str3.length() != 0 && length != 0) {
                        ImageLoader$Builder imageLoader$Builder3 = emojiCompat.mHelper.mProcessor;
                        imageLoader$Builder3.getClass();
                        if (str3 instanceof Spannable) {
                            unprecomputeTextOnModificationSpannable = new UnprecomputeTextOnModificationSpannable((Spannable) str3);
                        } else if (!(str3 instanceof Spanned) || ((Spanned) str3).nextSpanTransition(-1, length + 1, TypefaceEmojiSpan.class) > length) {
                            unprecomputeTextOnModificationSpannable = null;
                        } else {
                            unprecomputeTextOnModificationSpannable = new UnprecomputeTextOnModificationSpannable();
                            unprecomputeTextOnModificationSpannable.mSafeToWrite = false;
                            unprecomputeTextOnModificationSpannable.mDelegate = new SpannableString(str3);
                        }
                        if (unprecomputeTextOnModificationSpannable == null || (typefaceEmojiSpanArr = (TypefaceEmojiSpan[]) unprecomputeTextOnModificationSpannable.mDelegate.getSpans(0, length, TypefaceEmojiSpan.class)) == null || typefaceEmojiSpanArr.length <= 0) {
                            i12 = 0;
                        } else {
                            int length2 = typefaceEmojiSpanArr.length;
                            i12 = 0;
                            int i19 = 0;
                            while (i19 < length2) {
                                int i20 = length2;
                                TypefaceEmojiSpan typefaceEmojiSpan = typefaceEmojiSpanArr[i19];
                                TypefaceEmojiSpan[] typefaceEmojiSpanArr2 = typefaceEmojiSpanArr;
                                int spanStart = unprecomputeTextOnModificationSpannable.mDelegate.getSpanStart(typefaceEmojiSpan);
                                int spanEnd = unprecomputeTextOnModificationSpannable.mDelegate.getSpanEnd(typefaceEmojiSpan);
                                if (spanStart != length) {
                                    unprecomputeTextOnModificationSpannable.removeSpan(typefaceEmojiSpan);
                                }
                                i12 = Math.min(spanStart, i12);
                                length = Math.max(spanEnd, length);
                                i19++;
                                typefaceEmojiSpanArr = typefaceEmojiSpanArr2;
                                length2 = i20;
                            }
                        }
                        if (i12 != length && i12 < str3.length()) {
                            UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable2 = (UnprecomputeTextOnModificationSpannable) imageLoader$Builder3.process(str3, i12, length, Integer.MAX_VALUE, false, new LoaderManagerImpl(unprecomputeTextOnModificationSpannable, 21, (Lock) imageLoader$Builder3.applicationContext));
                            if (unprecomputeTextOnModificationSpannable2 != null) {
                                spannable = unprecomputeTextOnModificationSpannable2.mDelegate;
                                Intrinsics.checkNotNull(spannable);
                            }
                        }
                    }
                    spannable = str3;
                    Intrinsics.checkNotNull(spannable);
                }
                if (list4.isEmpty() || !list5.isEmpty() || !Intrinsics.areEqual(textStyle2.paragraphStyle.textIndent, TextIndent.None) || !TextUnitKt.m592isUnspecifiedR2X_6o(textStyle2.paragraphStyle.lineHeight)) {
                    spannable = spannable instanceof Spannable ? spannable : new SpannableString(spannable);
                    if (Intrinsics.areEqual(textStyle2.spanStyle.textDecoration, TextDecoration.Underline)) {
                        spannable.setSpan(AndroidParagraphHelper_androidKt.NoopSpan, 0, str3.length(), 33);
                    }
                    ParagraphStyle paragraphStyle = textStyle2.paragraphStyle;
                    LineHeightStyle lineHeightStyle = paragraphStyle.lineHeightStyle;
                    lineHeightStyle = lineHeightStyle == null ? LineHeightStyle.Default : lineHeightStyle;
                    long j5 = paragraphStyle.lineHeight;
                    m589getTypeUIouoOA = TextUnit.m589getTypeUIouoOA(j5);
                    if (TextUnitType.m594equalsimpl0(m589getTypeUIouoOA, 4294967296L)) {
                        if (density3.getFontScale() > 1.05d) {
                            m590getValueimpl = TextUnit.m590getValueimpl(j5) / TextUnit.m590getValueimpl(density3.mo62toSpkPz2Gy4(textSize));
                            f = m590getValueimpl * textSize;
                            f2 = f;
                            if (Float.isNaN(f2)) {
                                int length3 = (spannable.length() == 0 || StringsKt.last(spannable) == '\n') ? spannable.length() + 1 : spannable.length();
                                int i21 = lineHeightStyle.trim;
                                i3 = 0;
                                spannable.setSpan(new LineHeightStyleSpan(f2, length3, (i21 & 1) > 0, (i21 & 16) > 0, lineHeightStyle.alignment), 0, spannable.length(), 33);
                            } else {
                                i3 = 0;
                            }
                            textIndent = textStyle2.paragraphStyle.textIndent;
                            if (textIndent == null) {
                                long sp = TextUnitKt.getSp(i3);
                                long j6 = textIndent.firstLine;
                                boolean m588equalsimpl0 = TextUnit.m588equalsimpl0(j6, sp);
                                long j7 = textIndent.restLine;
                                anonymousClass2 = anonymousClass22;
                                list3 = list5;
                                if ((!m588equalsimpl0 || !TextUnit.m588equalsimpl0(j7, TextUnitKt.getSp(i3))) && !TextUnitKt.m592isUnspecifiedR2X_6o(j6) && !TextUnitKt.m592isUnspecifiedR2X_6o(j7)) {
                                    long m589getTypeUIouoOA3 = TextUnit.m589getTypeUIouoOA(j6);
                                    float mo58toPxR2X_6o2 = TextUnitType.m594equalsimpl0(m589getTypeUIouoOA3, 4294967296L) ? density3.mo58toPxR2X_6o(j6) : TextUnitType.m594equalsimpl0(m589getTypeUIouoOA3, 8589934592L) ? TextUnit.m590getValueimpl(j6) * textSize : 0.0f;
                                    long m589getTypeUIouoOA4 = TextUnit.m589getTypeUIouoOA(j7);
                                    spannable.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(mo58toPxR2X_6o2), (int) Math.ceil(TextUnitType.m594equalsimpl0(m589getTypeUIouoOA4, 4294967296L) ? density3.mo58toPxR2X_6o(j7) : TextUnitType.m594equalsimpl0(m589getTypeUIouoOA4, 8589934592L) ? TextUnit.m590getValueimpl(j7) * textSize : 0.0f)), 0, spannable.length(), 33);
                                }
                            } else {
                                anonymousClass2 = anonymousClass22;
                                list3 = list5;
                            }
                            arrayList = new ArrayList(list4.size());
                            size = list4.size();
                            for (i4 = 0; i4 < size; i4++) {
                                Object obj3 = list4.get(i4);
                                Object obj4 = ((AnnotatedString.Range) obj3).item;
                                SpanStyle spanStyle4 = (SpanStyle) obj4;
                                if (((spanStyle4.fontFamily == null && spanStyle4.fontStyle == null && spanStyle4.fontWeight == null) ? false : true) || ((SpanStyle) obj4).fontSynthesis != null) {
                                    arrayList.add(obj3);
                                }
                            }
                            SpanStyle spanStyle5 = textStyle2.spanStyle;
                            FontFamily fontFamily2 = spanStyle5.fontFamily;
                            SpanStyle spanStyle6 = ((fontFamily2 == null || spanStyle5.fontStyle != null || spanStyle5.fontWeight != null) && spanStyle5.fontSynthesis == null) ? null : new SpanStyle(0L, 0L, spanStyle5.fontWeight, spanStyle5.fontStyle, spanStyle5.fontSynthesis, fontFamily2, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65475);
                            IndicationKt$indication$2 indicationKt$indication$2 = new IndicationKt$indication$2(spannable, 6, anonymousClass2);
                            if (arrayList.size() <= 1) {
                                int size5 = arrayList.size();
                                int i22 = size5 * 2;
                                Integer[] numArr2 = new Integer[i22];
                                for (int i23 = 0; i23 < i22; i23++) {
                                    numArr2[i23] = 0;
                                }
                                int size6 = arrayList.size();
                                for (int i24 = 0; i24 < size6; i24++) {
                                    AnnotatedString.Range range2 = (AnnotatedString.Range) arrayList.get(i24);
                                    numArr2[i24] = Integer.valueOf(range2.start);
                                    numArr2[i24 + size5] = Integer.valueOf(range2.end);
                                }
                                Integer[] numArr3 = numArr2;
                                if (numArr3.length > 1) {
                                    Arrays.sort(numArr3);
                                }
                                if (i22 == 0) {
                                    throw new NoSuchElementException("Array is empty.");
                                }
                                int intValue = numArr2[0].intValue();
                                int i25 = 0;
                                while (i25 < i22) {
                                    Integer num = numArr2[i25];
                                    int intValue2 = num.intValue();
                                    if (intValue2 == intValue) {
                                        arrayList2 = arrayList;
                                        spanStyle3 = spanStyle6;
                                        numArr = numArr2;
                                        i5 = 1;
                                    } else {
                                        int size7 = arrayList.size();
                                        SpanStyle spanStyle7 = spanStyle6;
                                        int i26 = 0;
                                        while (i26 < size7) {
                                            ArrayList arrayList5 = arrayList;
                                            AnnotatedString.Range range3 = (AnnotatedString.Range) arrayList.get(i26);
                                            SpanStyle spanStyle8 = spanStyle6;
                                            int i27 = range3.start;
                                            Integer[] numArr4 = numArr2;
                                            int i28 = range3.end;
                                            if (i27 != i28 && AnnotatedStringKt.intersect(intValue, intValue2, i27, i28)) {
                                                SpanStyle spanStyle9 = (SpanStyle) range3.item;
                                                spanStyle7 = spanStyle7 != null ? spanStyle7.merge(spanStyle9) : spanStyle9;
                                            }
                                            i26++;
                                            arrayList = arrayList5;
                                            spanStyle6 = spanStyle8;
                                            numArr2 = numArr4;
                                        }
                                        arrayList2 = arrayList;
                                        spanStyle3 = spanStyle6;
                                        numArr = numArr2;
                                        i5 = 1;
                                        if (spanStyle7 != null) {
                                            indicationKt$indication$2.invoke(spanStyle7, Integer.valueOf(intValue), num);
                                        }
                                        intValue = intValue2;
                                    }
                                    i25 += i5;
                                    arrayList = arrayList2;
                                    spanStyle6 = spanStyle3;
                                    numArr2 = numArr;
                                }
                            } else if (!arrayList.isEmpty()) {
                                SpanStyle spanStyle10 = (SpanStyle) ((AnnotatedString.Range) arrayList.get(0)).item;
                                indicationKt$indication$2.invoke(spanStyle6 != null ? spanStyle6.merge(spanStyle10) : spanStyle10, Integer.valueOf(((AnnotatedString.Range) arrayList.get(0)).start), Integer.valueOf(((AnnotatedString.Range) arrayList.get(0)).end));
                            }
                            size2 = list4.size();
                            z2 = false;
                            for (i6 = 0; i6 < size2; i6++) {
                                AnnotatedString.Range range4 = (AnnotatedString.Range) list4.get(i6);
                                int i29 = range4.start;
                                if (i29 >= 0 && i29 < spannable.length() && (i9 = range4.end) > i29 && i9 <= spannable.length()) {
                                    SpanStyle spanStyle11 = (SpanStyle) range4.item;
                                    BaselineShift baselineShift2 = spanStyle11.baselineShift;
                                    int i30 = range4.start;
                                    int i31 = range4.end;
                                    if (baselineShift2 != null) {
                                        spannable.setSpan(new SkewXSpan(baselineShift2.multiplier, 1), i30, i31, 33);
                                    }
                                    TextForegroundStyle textForegroundStyle2 = spanStyle11.textForegroundStyle;
                                    Trace.m642setColorRPmYEkk(spannable, textForegroundStyle2.mo552getColor0d7_KjU(), i30, i31);
                                    Brush brush = textForegroundStyle2.getBrush();
                                    float alpha = textForegroundStyle2.getAlpha();
                                    if (brush != null) {
                                        if (brush instanceof SolidColor) {
                                            Trace.m642setColorRPmYEkk(spannable, ((SolidColor) brush).value, i30, i31);
                                        } else {
                                            spannable.setSpan(new ShaderBrushSpan((ShaderBrush) brush, alpha), i30, i31, 33);
                                        }
                                    }
                                    TextDecoration textDecoration = spanStyle11.textDecoration;
                                    if (textDecoration != null) {
                                        int i32 = textDecoration.mask;
                                        spannable.setSpan(new TextDecorationSpan((i32 | 1) == i32, (i32 | 2) == i32), i30, i31, 33);
                                    }
                                    Trace.m643setFontSizeKmRG4DE(spannable, spanStyle11.fontSize, density3, i30, i31);
                                    String str4 = spanStyle11.fontFeatureSettings;
                                    if (str4 != null) {
                                        TypefaceSpan typefaceSpan = new TypefaceSpan(1, str4);
                                        i10 = 33;
                                        spannable.setSpan(typefaceSpan, i30, i31, 33);
                                    } else {
                                        i10 = 33;
                                    }
                                    TextGeometricTransform textGeometricTransform2 = spanStyle11.textGeometricTransform;
                                    if (textGeometricTransform2 != null) {
                                        spannable.setSpan(new ScaleXSpan(textGeometricTransform2.scaleX), i30, i31, i10);
                                        spannable.setSpan(new SkewXSpan(textGeometricTransform2.skewX, 0), i30, i31, i10);
                                    }
                                    LocaleList localeList6 = spanStyle11.localeList;
                                    if (localeList6 != null) {
                                        spannable.setSpan(LocaleListHelperMethods.INSTANCE.localeSpan(localeList6), i30, i31, i10);
                                    }
                                    long j8 = spanStyle11.background;
                                    if (j8 != 16) {
                                        spannable.setSpan(new BackgroundColorSpan(ColorKt.m336toArgb8_81llA(j8)), i30, i31, 33);
                                    }
                                    Shadow shadow = spanStyle11.shadow;
                                    if (shadow != null) {
                                        int m336toArgb8_81llA = ColorKt.m336toArgb8_81llA(shadow.color);
                                        long j9 = shadow.offset;
                                        float m281getXimpl = Offset.m281getXimpl(j9);
                                        float m282getYimpl = Offset.m282getYimpl(j9);
                                        float f3 = shadow.blurRadius;
                                        ShadowSpan shadowSpan = new ShadowSpan(m281getXimpl, m282getYimpl, f3 == 0.0f ? Float.MIN_VALUE : f3, m336toArgb8_81llA);
                                        i11 = 33;
                                        spannable.setSpan(shadowSpan, i30, i31, 33);
                                    } else {
                                        i11 = 33;
                                    }
                                    DrawStyle drawStyle = spanStyle11.drawStyle;
                                    if (drawStyle != null) {
                                        spannable.setSpan(new DrawStyleSpan(drawStyle), i30, i31, i11);
                                    }
                                    if (TextUnitType.m594equalsimpl0(TextUnit.m589getTypeUIouoOA(spanStyle11.letterSpacing), 4294967296L) || TextUnitType.m594equalsimpl0(TextUnit.m589getTypeUIouoOA(spanStyle11.letterSpacing), 8589934592L)) {
                                        z2 = true;
                                    }
                                }
                            }
                            if (z2) {
                                int size8 = list4.size();
                                int i33 = 0;
                                while (i33 < size8) {
                                    AnnotatedString.Range range5 = (AnnotatedString.Range) list4.get(i33);
                                    int i34 = range5.start;
                                    SpanStyle spanStyle12 = (SpanStyle) range5.item;
                                    if (i34 >= 0 && i34 < spannable.length() && (i8 = range5.end) > i34) {
                                        if (i8 > spannable.length()) {
                                            i7 = 1;
                                            i33 += i7;
                                        } else {
                                            long j10 = spanStyle12.letterSpacing;
                                            long m589getTypeUIouoOA5 = TextUnit.m589getTypeUIouoOA(j10);
                                            Object letterSpacingSpanPx = TextUnitType.m594equalsimpl0(m589getTypeUIouoOA5, 4294967296L) ? new LetterSpacingSpanPx(density3.mo58toPxR2X_6o(j10)) : TextUnitType.m594equalsimpl0(m589getTypeUIouoOA5, 8589934592L) ? new LetterSpacingSpanEm(TextUnit.m590getValueimpl(j10)) : null;
                                            if (letterSpacingSpanPx != null) {
                                                spannable.setSpan(letterSpacingSpanPx, i34, i8, 33);
                                            }
                                        }
                                    }
                                    i7 = 1;
                                    i33 += i7;
                                }
                            }
                            if (list3.size() > 0) {
                                AnnotatedString.Range range6 = (AnnotatedString.Range) list3.get(0);
                                if (range6.item != null) {
                                    throw new ClassCastException();
                                }
                                for (Object obj5 : spannable.getSpans(range6.start, range6.end, TypefaceEmojiSpan.class)) {
                                    spannable.removeSpan((TypefaceEmojiSpan) obj5);
                                }
                                throw null;
                            }
                        } else {
                            f = density3.mo58toPxR2X_6o(j5);
                            f2 = f;
                            if (Float.isNaN(f2)) {
                            }
                            textIndent = textStyle2.paragraphStyle.textIndent;
                            if (textIndent == null) {
                            }
                            arrayList = new ArrayList(list4.size());
                            size = list4.size();
                            while (i4 < size) {
                            }
                            SpanStyle spanStyle52 = textStyle2.spanStyle;
                            FontFamily fontFamily22 = spanStyle52.fontFamily;
                            if (fontFamily22 == null || spanStyle52.fontStyle != null || spanStyle52.fontWeight != null) {
                            }
                            IndicationKt$indication$2 indicationKt$indication$22 = new IndicationKt$indication$2(spannable, 6, anonymousClass2);
                            if (arrayList.size() <= 1) {
                            }
                            size2 = list4.size();
                            z2 = false;
                            while (i6 < size2) {
                            }
                            if (z2) {
                            }
                            if (list3.size() > 0) {
                            }
                        }
                    } else if (TextUnitType.m594equalsimpl0(m589getTypeUIouoOA, 8589934592L)) {
                        m590getValueimpl = TextUnit.m590getValueimpl(j5);
                        f = m590getValueimpl * textSize;
                        f2 = f;
                        if (Float.isNaN(f2)) {
                        }
                        textIndent = textStyle2.paragraphStyle.textIndent;
                        if (textIndent == null) {
                        }
                        arrayList = new ArrayList(list4.size());
                        size = list4.size();
                        while (i4 < size) {
                        }
                        SpanStyle spanStyle522 = textStyle2.spanStyle;
                        FontFamily fontFamily222 = spanStyle522.fontFamily;
                        if (fontFamily222 == null || spanStyle522.fontStyle != null || spanStyle522.fontWeight != null) {
                        }
                        IndicationKt$indication$2 indicationKt$indication$222 = new IndicationKt$indication$2(spannable, 6, anonymousClass2);
                        if (arrayList.size() <= 1) {
                        }
                        size2 = list4.size();
                        z2 = false;
                        while (i6 < size2) {
                        }
                        if (z2) {
                        }
                        if (list3.size() > 0) {
                        }
                    } else {
                        f = Float.NaN;
                        f2 = f;
                        if (Float.isNaN(f2)) {
                        }
                        textIndent = textStyle2.paragraphStyle.textIndent;
                        if (textIndent == null) {
                        }
                        arrayList = new ArrayList(list4.size());
                        size = list4.size();
                        while (i4 < size) {
                        }
                        SpanStyle spanStyle5222 = textStyle2.spanStyle;
                        FontFamily fontFamily2222 = spanStyle5222.fontFamily;
                        if (fontFamily2222 == null || spanStyle5222.fontStyle != null || spanStyle5222.fontWeight != null) {
                        }
                        IndicationKt$indication$2 indicationKt$indication$2222 = new IndicationKt$indication$2(spannable, 6, anonymousClass2);
                        if (arrayList.size() <= 1) {
                        }
                        size2 = list4.size();
                        z2 = false;
                        while (i6 < size2) {
                        }
                        if (z2) {
                        }
                        if (list3.size() > 0) {
                        }
                    }
                }
                this.charSequence = spannable;
                this.layoutIntrinsics = new LayoutIntrinsics(spannable, this.textPaint, this.textDirectionHeuristic);
            }
            i = 3;
            this.textDirectionHeuristic = i;
            SelectionManager.AnonymousClass2 anonymousClass222 = new SelectionManager.AnonymousClass2(i14, this);
            TextMotion textMotion2 = textStyle.paragraphStyle.textMotion;
            if (textMotion2 == null) {
            }
            androidTextPaint.setFlags(textMotion2.subpixelTextPositioning ? androidTextPaint.getFlags() | 128 : androidTextPaint.getFlags() & (-129));
            i2 = textMotion2.linearity;
            if (i2 == 1) {
            }
            spanStyle = textStyle.spanStyle;
            boolean isEmpty2 = list.isEmpty();
            long m589getTypeUIouoOA22 = TextUnit.m589getTypeUIouoOA(spanStyle.fontSize);
            m594equalsimpl0 = TextUnitType.m594equalsimpl0(m589getTypeUIouoOA22, 4294967296L);
            long j22 = spanStyle.fontSize;
            if (m594equalsimpl0) {
            }
            fontFamily = spanStyle.fontFamily;
            if ((fontFamily != null && spanStyle.fontStyle == null && spanStyle.fontWeight == null) ? false : true) {
            }
            localeList = spanStyle.localeList;
            if (localeList != null) {
            }
            str2 = spanStyle.fontFeatureSettings;
            if (str2 != null) {
                androidTextPaint.setFontFeatureSettings(str2);
            }
            textGeometricTransform = spanStyle.textGeometricTransform;
            if (textGeometricTransform != null) {
                androidTextPaint.setTextScaleX(androidTextPaint.getTextScaleX() * textGeometricTransform.scaleX);
                androidTextPaint.setTextSkewX(androidTextPaint.getTextSkewX() + textGeometricTransform.skewX);
            }
            TextForegroundStyle textForegroundStyle3 = spanStyle.textForegroundStyle;
            androidTextPaint.m550setColor8_81llA(textForegroundStyle3.mo552getColor0d7_KjU());
            androidTextPaint.m549setBrush12SF9DM(textForegroundStyle3.getBrush(), 9205357640488583168L, textForegroundStyle3.getAlpha());
            androidTextPaint.setShadow(spanStyle.shadow);
            androidTextPaint.setTextDecoration(spanStyle.textDecoration);
            androidTextPaint.setDrawStyle(spanStyle.drawStyle);
            j = spanStyle.letterSpacing;
            if (!TextUnitType.m594equalsimpl0(TextUnit.m589getTypeUIouoOA(j), 4294967296L)) {
            }
            if (TextUnitType.m594equalsimpl0(TextUnit.m589getTypeUIouoOA(j), 8589934592L)) {
            }
            if (isEmpty2) {
            }
            long j32 = Color.Unspecified;
            long j42 = spanStyle.background;
            if (Color.m314equalsimpl0(j42, j32)) {
            }
            BaselineShift baselineShift3 = spanStyle.baselineShift;
            if (baselineShift3 == null) {
            }
            if (z3) {
            }
            if (spanStyle2 != null) {
            }
            str3 = this.text;
            float textSize2 = this.textPaint.getTextSize();
            textStyle2 = this.style;
            List list52 = this.placeholders;
            Density density32 = this.density;
            z = this.emojiCompatProcessed;
            AndroidParagraphHelper_androidKt$NoopSpan$1 androidParagraphHelper_androidKt$NoopSpan$12 = AndroidParagraphHelper_androidKt.NoopSpan;
            if (z) {
            }
            spannable = str3;
            if (list4.isEmpty()) {
            }
            if (spannable instanceof Spannable) {
            }
            if (Intrinsics.areEqual(textStyle2.spanStyle.textDecoration, TextDecoration.Underline)) {
            }
            ParagraphStyle paragraphStyle2 = textStyle2.paragraphStyle;
            LineHeightStyle lineHeightStyle2 = paragraphStyle2.lineHeightStyle;
            if (lineHeightStyle2 == null) {
            }
            long j52 = paragraphStyle2.lineHeight;
            m589getTypeUIouoOA = TextUnit.m589getTypeUIouoOA(j52);
            if (TextUnitType.m594equalsimpl0(m589getTypeUIouoOA, 4294967296L)) {
            }
            this.charSequence = spannable;
            this.layoutIntrinsics = new LayoutIntrinsics(spannable, this.textPaint, this.textDirectionHeuristic);
        }
        i = 2;
        this.textDirectionHeuristic = i;
        SelectionManager.AnonymousClass2 anonymousClass2222 = new SelectionManager.AnonymousClass2(i14, this);
        TextMotion textMotion22 = textStyle.paragraphStyle.textMotion;
        if (textMotion22 == null) {
        }
        androidTextPaint.setFlags(textMotion22.subpixelTextPositioning ? androidTextPaint.getFlags() | 128 : androidTextPaint.getFlags() & (-129));
        i2 = textMotion22.linearity;
        if (i2 == 1) {
        }
        spanStyle = textStyle.spanStyle;
        boolean isEmpty22 = list.isEmpty();
        long m589getTypeUIouoOA222 = TextUnit.m589getTypeUIouoOA(spanStyle.fontSize);
        m594equalsimpl0 = TextUnitType.m594equalsimpl0(m589getTypeUIouoOA222, 4294967296L);
        long j222 = spanStyle.fontSize;
        if (m594equalsimpl0) {
        }
        fontFamily = spanStyle.fontFamily;
        if ((fontFamily != null && spanStyle.fontStyle == null && spanStyle.fontWeight == null) ? false : true) {
        }
        localeList = spanStyle.localeList;
        if (localeList != null) {
        }
        str2 = spanStyle.fontFeatureSettings;
        if (str2 != null) {
        }
        textGeometricTransform = spanStyle.textGeometricTransform;
        if (textGeometricTransform != null) {
        }
        TextForegroundStyle textForegroundStyle32 = spanStyle.textForegroundStyle;
        androidTextPaint.m550setColor8_81llA(textForegroundStyle32.mo552getColor0d7_KjU());
        androidTextPaint.m549setBrush12SF9DM(textForegroundStyle32.getBrush(), 9205357640488583168L, textForegroundStyle32.getAlpha());
        androidTextPaint.setShadow(spanStyle.shadow);
        androidTextPaint.setTextDecoration(spanStyle.textDecoration);
        androidTextPaint.setDrawStyle(spanStyle.drawStyle);
        j = spanStyle.letterSpacing;
        if (!TextUnitType.m594equalsimpl0(TextUnit.m589getTypeUIouoOA(j), 4294967296L)) {
        }
        if (TextUnitType.m594equalsimpl0(TextUnit.m589getTypeUIouoOA(j), 8589934592L)) {
        }
        if (isEmpty22) {
        }
        long j322 = Color.Unspecified;
        long j422 = spanStyle.background;
        if (Color.m314equalsimpl0(j422, j322)) {
        }
        BaselineShift baselineShift32 = spanStyle.baselineShift;
        if (baselineShift32 == null) {
        }
        if (z3) {
        }
        if (spanStyle2 != null) {
        }
        str3 = this.text;
        float textSize22 = this.textPaint.getTextSize();
        textStyle2 = this.style;
        List list522 = this.placeholders;
        Density density322 = this.density;
        z = this.emojiCompatProcessed;
        AndroidParagraphHelper_androidKt$NoopSpan$1 androidParagraphHelper_androidKt$NoopSpan$122 = AndroidParagraphHelper_androidKt.NoopSpan;
        if (z) {
        }
        spannable = str3;
        if (list4.isEmpty()) {
        }
        if (spannable instanceof Spannable) {
        }
        if (Intrinsics.areEqual(textStyle2.spanStyle.textDecoration, TextDecoration.Underline)) {
        }
        ParagraphStyle paragraphStyle22 = textStyle2.paragraphStyle;
        LineHeightStyle lineHeightStyle22 = paragraphStyle22.lineHeightStyle;
        if (lineHeightStyle22 == null) {
        }
        long j522 = paragraphStyle22.lineHeight;
        m589getTypeUIouoOA = TextUnit.m589getTypeUIouoOA(j522);
        if (TextUnitType.m594equalsimpl0(m589getTypeUIouoOA, 4294967296L)) {
        }
        this.charSequence = spannable;
        this.layoutIntrinsics = new LayoutIntrinsics(spannable, this.textPaint, this.textDirectionHeuristic);
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final boolean getHasStaleResolvedFonts() {
        ImageLoader$Builder imageLoader$Builder = this.resolvedTypefaces;
        if (!(imageLoader$Builder != null ? imageLoader$Builder.isStaleResolvedFont() : false)) {
            if (this.emojiCompatProcessed) {
                return false;
            }
            PlatformTextStyle platformTextStyle = this.style.platformStyle;
            DrawResult drawResult = EmojiCompatStatus.delegate;
            DrawResult drawResult2 = EmojiCompatStatus.delegate;
            State state = (State) drawResult2.block;
            if (state == null) {
                if (EmojiCompat.isConfigured()) {
                    state = drawResult2.getFontLoadState();
                    drawResult2.block = state;
                } else {
                    state = AndroidTextPaint_androidKt.Falsey;
                }
            }
            if (!((Boolean) state.getValue()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final float getMaxIntrinsicWidth() {
        return this.layoutIntrinsics.getMaxIntrinsicWidth();
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final float getMinIntrinsicWidth() {
        LayoutIntrinsics layoutIntrinsics = this.layoutIntrinsics;
        if (!Float.isNaN(layoutIntrinsics._minIntrinsicWidth)) {
            return layoutIntrinsics._minIntrinsicWidth;
        }
        TextPaint textPaint = layoutIntrinsics.textPaint;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = layoutIntrinsics.charSequence;
        lineInstance.setText(new CharSequenceCharacterIterator(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, new ComposerKt$$ExternalSyntheticLambda1(3));
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new Pair(Integer.valueOf(i), Integer.valueOf(next)));
            } else {
                Pair pair = (Pair) priorityQueue.peek();
                if (pair != null && ((Number) pair.second).intValue() - ((Number) pair.first).intValue() < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new Pair(Integer.valueOf(i), Integer.valueOf(next)));
                }
            }
            i = next;
        }
        Iterator it = priorityQueue.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            Pair pair2 = (Pair) it.next();
            f = Math.max(f, Layout.getDesiredWidth(charSequence, ((Number) pair2.first).intValue(), ((Number) pair2.second).intValue(), textPaint));
        }
        layoutIntrinsics._minIntrinsicWidth = f;
        return f;
    }
}
