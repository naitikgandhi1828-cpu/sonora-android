package androidx.media3.common.text;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class Cue {
    public static final String FIELD_BITMAP_BYTES;
    public static final String FIELD_BITMAP_HEIGHT;
    public static final String FIELD_BITMAP_PARCELABLE;
    public static final String FIELD_CUSTOM_SPANS;
    public static final String FIELD_LINE;
    public static final String FIELD_LINE_ANCHOR;
    public static final String FIELD_LINE_TYPE;
    public static final String FIELD_MULTI_ROW_ALIGNMENT;
    public static final String FIELD_POSITION;
    public static final String FIELD_POSITION_ANCHOR;
    public static final String FIELD_SHEAR_DEGREES;
    public static final String FIELD_SIZE;
    public static final String FIELD_TEXT;
    public static final String FIELD_TEXT_ALIGNMENT;
    public static final String FIELD_TEXT_SIZE;
    public static final String FIELD_TEXT_SIZE_TYPE;
    public static final String FIELD_VERTICAL_TYPE;
    public static final String FIELD_WINDOW_COLOR;
    public static final String FIELD_WINDOW_COLOR_SET;
    public final Bitmap bitmap;
    public final float bitmapHeight;
    public final float line;
    public final int lineAnchor;
    public final int lineType;
    public final Layout.Alignment multiRowAlignment;
    public final float position;
    public final int positionAnchor;
    public final float shearDegrees;
    public final float size;
    public final CharSequence text;
    public final Layout.Alignment textAlignment;
    public final float textSize;
    public final int textSizeType;
    public final int verticalType;
    public final int windowColor;
    public final boolean windowColorSet;

    public final class Builder {
        public float shearDegrees;
        public CharSequence text = null;
        public final Bitmap bitmap = null;
        public Layout.Alignment textAlignment = null;
        public Layout.Alignment multiRowAlignment = null;
        public float line = -3.4028235E38f;
        public int lineType = Integer.MIN_VALUE;
        public int lineAnchor = Integer.MIN_VALUE;
        public float position = -3.4028235E38f;
        public int positionAnchor = Integer.MIN_VALUE;
        public int textSizeType = Integer.MIN_VALUE;
        public float textSize = -3.4028235E38f;
        public float size = -3.4028235E38f;
        public final float bitmapHeight = -3.4028235E38f;
        public final boolean windowColorSet = false;
        public final int windowColor = -16777216;
        public int verticalType = Integer.MIN_VALUE;

        public final Cue build() {
            return new Cue(this.text, this.textAlignment, this.multiRowAlignment, this.bitmap, this.line, this.lineType, this.lineAnchor, this.position, this.positionAnchor, this.textSizeType, this.textSize, this.size, this.bitmapHeight, this.windowColorSet, this.windowColor, this.verticalType, this.shearDegrees);
        }
    }

    static {
        new Cue("", null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
        int i = Util.SDK_INT;
        FIELD_TEXT = Integer.toString(0, 36);
        FIELD_CUSTOM_SPANS = Integer.toString(17, 36);
        FIELD_TEXT_ALIGNMENT = Integer.toString(1, 36);
        FIELD_MULTI_ROW_ALIGNMENT = Integer.toString(2, 36);
        FIELD_BITMAP_PARCELABLE = Integer.toString(3, 36);
        FIELD_BITMAP_BYTES = Integer.toString(18, 36);
        FIELD_LINE = Integer.toString(4, 36);
        FIELD_LINE_TYPE = Integer.toString(5, 36);
        FIELD_LINE_ANCHOR = Integer.toString(6, 36);
        FIELD_POSITION = Integer.toString(7, 36);
        FIELD_POSITION_ANCHOR = Integer.toString(8, 36);
        FIELD_TEXT_SIZE_TYPE = Integer.toString(9, 36);
        FIELD_TEXT_SIZE = Integer.toString(10, 36);
        FIELD_SIZE = Integer.toString(11, 36);
        FIELD_BITMAP_HEIGHT = Integer.toString(12, 36);
        FIELD_WINDOW_COLOR = Integer.toString(13, 36);
        FIELD_WINDOW_COLOR_SET = Integer.toString(14, 36);
        FIELD_VERTICAL_TYPE = Integer.toString(15, 36);
        FIELD_SHEAR_DEGREES = Integer.toString(16, 36);
    }

    public Cue(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z, int i5, int i6, float f6) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            Log.checkArgument(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.text = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.text = charSequence.toString();
        } else {
            this.text = null;
        }
        this.textAlignment = alignment;
        this.multiRowAlignment = alignment2;
        this.bitmap = bitmap;
        this.line = f;
        this.lineType = i;
        this.lineAnchor = i2;
        this.position = f2;
        this.positionAnchor = i3;
        this.size = f4;
        this.bitmapHeight = f5;
        this.windowColorSet = z;
        this.windowColor = i5;
        this.textSizeType = i4;
        this.textSize = f3;
        this.verticalType = i6;
        this.shearDegrees = f6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0118  */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36, types: [android.text.Spannable, android.text.SpannableString] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Cue fromBundle(Bundle bundle) {
        CharSequence charSequence;
        Bitmap decodeByteArray;
        float f;
        int i;
        String str;
        float f2;
        int i2;
        String str2;
        int i3;
        ?? charSequence2 = bundle.getCharSequence(FIELD_TEXT);
        boolean z = true;
        if (charSequence2 != 0) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(FIELD_CUSTOM_SPANS);
            if (parcelableArrayList != null) {
                charSequence2 = SpannableString.valueOf(charSequence2);
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    Bundle bundle2 = (Bundle) it.next();
                    int i4 = bundle2.getInt(CustomSpanBundler.FIELD_START_INDEX);
                    int i5 = bundle2.getInt(CustomSpanBundler.FIELD_END_INDEX);
                    int i6 = bundle2.getInt(CustomSpanBundler.FIELD_FLAGS);
                    int i7 = bundle2.getInt(CustomSpanBundler.FIELD_TYPE, -1);
                    Bundle bundle3 = bundle2.getBundle(CustomSpanBundler.FIELD_PARAMS);
                    if (i7 == 1) {
                        bundle3.getClass();
                        String string = bundle3.getString(RubySpan.FIELD_TEXT);
                        string.getClass();
                        charSequence2.setSpan(new RubySpan(string, bundle3.getInt(RubySpan.FIELD_POSITION)), i4, i5, i6);
                    } else if (i7 == 2) {
                        bundle3.getClass();
                        charSequence2.setSpan(new TextEmphasisSpan(bundle3.getInt(TextEmphasisSpan.FIELD_MARK_SHAPE), bundle3.getInt(TextEmphasisSpan.FIELD_MARK_FILL), bundle3.getInt(TextEmphasisSpan.FIELD_POSITION)), i4, i5, i6);
                    } else if (i7 == 3) {
                        charSequence2.setSpan(new HorizontalTextInVerticalContextSpan(), i4, i5, i6);
                    } else if (i7 == 4) {
                        bundle3.getClass();
                        String string2 = bundle3.getString(VoiceSpan.FIELD_NAME);
                        string2.getClass();
                        charSequence2.setSpan(new VoiceSpan(string2), i4, i5, i6);
                    }
                }
            }
            charSequence = charSequence2;
        } else {
            charSequence = null;
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(FIELD_TEXT_ALIGNMENT);
        Layout.Alignment alignment2 = alignment != null ? alignment : null;
        Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(FIELD_MULTI_ROW_ALIGNMENT);
        Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
        Bitmap bitmap = (Bitmap) bundle.getParcelable(FIELD_BITMAP_PARCELABLE);
        if (bitmap != null) {
            decodeByteArray = bitmap;
        } else {
            byte[] byteArray = bundle.getByteArray(FIELD_BITMAP_BYTES);
            decodeByteArray = byteArray != null ? BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length) : null;
        }
        String str3 = FIELD_LINE;
        if (bundle.containsKey(str3)) {
            String str4 = FIELD_LINE_TYPE;
            if (bundle.containsKey(str4)) {
                f = bundle.getFloat(str3);
                i = bundle.getInt(str4);
                String str5 = FIELD_LINE_ANCHOR;
                int i8 = !bundle.containsKey(str5) ? bundle.getInt(str5) : Integer.MIN_VALUE;
                String str6 = FIELD_POSITION;
                float f3 = !bundle.containsKey(str6) ? bundle.getFloat(str6) : -3.4028235E38f;
                String str7 = FIELD_POSITION_ANCHOR;
                int i9 = !bundle.containsKey(str7) ? bundle.getInt(str7) : Integer.MIN_VALUE;
                str = FIELD_TEXT_SIZE;
                if (bundle.containsKey(str)) {
                    String str8 = FIELD_TEXT_SIZE_TYPE;
                    if (bundle.containsKey(str8)) {
                        f2 = bundle.getFloat(str);
                        i2 = bundle.getInt(str8);
                        String str9 = FIELD_SIZE;
                        float f4 = bundle.containsKey(str9) ? bundle.getFloat(str9) : -3.4028235E38f;
                        String str10 = FIELD_BITMAP_HEIGHT;
                        float f5 = bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                        str2 = FIELD_WINDOW_COLOR;
                        if (bundle.containsKey(str2)) {
                            i3 = bundle.getInt(str2);
                        } else {
                            i3 = -16777216;
                            z = false;
                        }
                        boolean z2 = !bundle.getBoolean(FIELD_WINDOW_COLOR_SET, false) ? false : z;
                        String str11 = FIELD_VERTICAL_TYPE;
                        int i10 = bundle.containsKey(str11) ? bundle.getInt(str11) : Integer.MIN_VALUE;
                        String str12 = FIELD_SHEAR_DEGREES;
                        return new Cue(charSequence, alignment2, alignment4, decodeByteArray, f, i, i8, f3, i9, i2, f2, f4, f5, z2, i3, i10, bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f);
                    }
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str92 = FIELD_SIZE;
                if (bundle.containsKey(str92)) {
                }
                String str102 = FIELD_BITMAP_HEIGHT;
                if (bundle.containsKey(str102)) {
                }
                str2 = FIELD_WINDOW_COLOR;
                if (bundle.containsKey(str2)) {
                }
                if (!bundle.getBoolean(FIELD_WINDOW_COLOR_SET, false)) {
                }
                String str112 = FIELD_VERTICAL_TYPE;
                if (bundle.containsKey(str112)) {
                }
                String str122 = FIELD_SHEAR_DEGREES;
                return new Cue(charSequence, alignment2, alignment4, decodeByteArray, f, i, i8, f3, i9, i2, f2, f4, f5, z2, i3, i10, bundle.containsKey(str122) ? bundle.getFloat(str122) : 0.0f);
            }
        }
        f = -3.4028235E38f;
        i = Integer.MIN_VALUE;
        String str52 = FIELD_LINE_ANCHOR;
        if (!bundle.containsKey(str52)) {
        }
        String str62 = FIELD_POSITION;
        if (!bundle.containsKey(str62)) {
        }
        String str72 = FIELD_POSITION_ANCHOR;
        if (!bundle.containsKey(str72)) {
        }
        str = FIELD_TEXT_SIZE;
        if (bundle.containsKey(str)) {
        }
        f2 = -3.4028235E38f;
        i2 = Integer.MIN_VALUE;
        String str922 = FIELD_SIZE;
        if (bundle.containsKey(str922)) {
        }
        String str1022 = FIELD_BITMAP_HEIGHT;
        if (bundle.containsKey(str1022)) {
        }
        str2 = FIELD_WINDOW_COLOR;
        if (bundle.containsKey(str2)) {
        }
        if (!bundle.getBoolean(FIELD_WINDOW_COLOR_SET, false)) {
        }
        String str1122 = FIELD_VERTICAL_TYPE;
        if (bundle.containsKey(str1122)) {
        }
        String str1222 = FIELD_SHEAR_DEGREES;
        return new Cue(charSequence, alignment2, alignment4, decodeByteArray, f, i, i8, f3, i9, i2, f2, f4, f5, z2, i3, i10, bundle.containsKey(str1222) ? bundle.getFloat(str1222) : 0.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Cue.class != obj.getClass()) {
            return false;
        }
        Cue cue = (Cue) obj;
        if (TextUtils.equals(this.text, cue.text) && this.textAlignment == cue.textAlignment && this.multiRowAlignment == cue.multiRowAlignment) {
            Bitmap bitmap = cue.bitmap;
            Bitmap bitmap2 = this.bitmap;
            if (bitmap2 != null ? !(bitmap == null || !bitmap2.sameAs(bitmap)) : bitmap == null) {
                if (this.line == cue.line && this.lineType == cue.lineType && this.lineAnchor == cue.lineAnchor && this.position == cue.position && this.positionAnchor == cue.positionAnchor && this.size == cue.size && this.bitmapHeight == cue.bitmapHeight && this.windowColorSet == cue.windowColorSet && this.windowColor == cue.windowColor && this.textSizeType == cue.textSizeType && this.textSize == cue.textSize && this.verticalType == cue.verticalType && this.shearDegrees == cue.shearDegrees) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.text, this.textAlignment, this.multiRowAlignment, this.bitmap, Float.valueOf(this.line), Integer.valueOf(this.lineType), Integer.valueOf(this.lineAnchor), Float.valueOf(this.position), Integer.valueOf(this.positionAnchor), Float.valueOf(this.size), Float.valueOf(this.bitmapHeight), Boolean.valueOf(this.windowColorSet), Integer.valueOf(this.windowColor), Integer.valueOf(this.textSizeType), Float.valueOf(this.textSize), Integer.valueOf(this.verticalType), Float.valueOf(this.shearDegrees)});
    }

    public final Bundle toBundleWithoutBitmap() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.text;
        if (charSequence != null) {
            bundle.putCharSequence(FIELD_TEXT, charSequence);
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                String str = CustomSpanBundler.FIELD_START_INDEX;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (RubySpan rubySpan : (RubySpan[]) spanned.getSpans(0, spanned.length(), RubySpan.class)) {
                    rubySpan.getClass();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(RubySpan.FIELD_TEXT, rubySpan.rubyText);
                    bundle2.putInt(RubySpan.FIELD_POSITION, rubySpan.position);
                    arrayList.add(CustomSpanBundler.spanToBundle(spanned, rubySpan, 1, bundle2));
                }
                for (TextEmphasisSpan textEmphasisSpan : (TextEmphasisSpan[]) spanned.getSpans(0, spanned.length(), TextEmphasisSpan.class)) {
                    textEmphasisSpan.getClass();
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt(TextEmphasisSpan.FIELD_MARK_SHAPE, textEmphasisSpan.markShape);
                    bundle3.putInt(TextEmphasisSpan.FIELD_MARK_FILL, textEmphasisSpan.markFill);
                    bundle3.putInt(TextEmphasisSpan.FIELD_POSITION, textEmphasisSpan.position);
                    arrayList.add(CustomSpanBundler.spanToBundle(spanned, textEmphasisSpan, 2, bundle3));
                }
                for (HorizontalTextInVerticalContextSpan horizontalTextInVerticalContextSpan : (HorizontalTextInVerticalContextSpan[]) spanned.getSpans(0, spanned.length(), HorizontalTextInVerticalContextSpan.class)) {
                    arrayList.add(CustomSpanBundler.spanToBundle(spanned, horizontalTextInVerticalContextSpan, 3, null));
                }
                for (VoiceSpan voiceSpan : (VoiceSpan[]) spanned.getSpans(0, spanned.length(), VoiceSpan.class)) {
                    voiceSpan.getClass();
                    Bundle bundle4 = new Bundle();
                    bundle4.putString(VoiceSpan.FIELD_NAME, voiceSpan.name);
                    arrayList.add(CustomSpanBundler.spanToBundle(spanned, voiceSpan, 4, bundle4));
                }
                if (!arrayList.isEmpty()) {
                    bundle.putParcelableArrayList(FIELD_CUSTOM_SPANS, arrayList);
                }
            }
        }
        bundle.putSerializable(FIELD_TEXT_ALIGNMENT, this.textAlignment);
        bundle.putSerializable(FIELD_MULTI_ROW_ALIGNMENT, this.multiRowAlignment);
        bundle.putFloat(FIELD_LINE, this.line);
        bundle.putInt(FIELD_LINE_TYPE, this.lineType);
        bundle.putInt(FIELD_LINE_ANCHOR, this.lineAnchor);
        bundle.putFloat(FIELD_POSITION, this.position);
        bundle.putInt(FIELD_POSITION_ANCHOR, this.positionAnchor);
        bundle.putInt(FIELD_TEXT_SIZE_TYPE, this.textSizeType);
        bundle.putFloat(FIELD_TEXT_SIZE, this.textSize);
        bundle.putFloat(FIELD_SIZE, this.size);
        bundle.putFloat(FIELD_BITMAP_HEIGHT, this.bitmapHeight);
        bundle.putBoolean(FIELD_WINDOW_COLOR_SET, this.windowColorSet);
        bundle.putInt(FIELD_WINDOW_COLOR, this.windowColor);
        bundle.putInt(FIELD_VERTICAL_TYPE, this.verticalType);
        bundle.putFloat(FIELD_SHEAR_DEGREES, this.shearDegrees);
        return bundle;
    }
}
