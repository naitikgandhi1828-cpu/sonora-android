package androidx.compose.ui.text;

import androidx.compose.runtime.saveable.SaveableHolder;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.loader.app.LoaderManagerImpl;

/* loaded from: classes.dex */
public abstract class SaversKt {
    public static final LoaderManagerImpl AnnotationRangeListSaver;
    public static final LoaderManagerImpl AnnotationRangeSaver;
    public static final LoaderManagerImpl BaselineShiftSaver;
    public static final LoaderManagerImpl ClickableSaver;
    public static final SaversKt$NonNullValueClassSaver$1 ColorSaver;
    public static final LoaderManagerImpl FontWeightSaver;
    public static final LoaderManagerImpl LinkSaver;
    public static final LoaderManagerImpl LocaleListSaver;
    public static final LoaderManagerImpl LocaleSaver;
    public static final SaversKt$NonNullValueClassSaver$1 OffsetSaver;
    public static final LoaderManagerImpl ParagraphStyleSaver;
    public static final LoaderManagerImpl ShadowSaver;
    public static final LoaderManagerImpl SpanStyleSaver;
    public static final LoaderManagerImpl TextDecorationSaver;
    public static final LoaderManagerImpl TextGeometricTransformSaver;
    public static final LoaderManagerImpl TextIndentSaver;
    public static final LoaderManagerImpl TextLinkStylesSaver;
    public static final SaversKt$NonNullValueClassSaver$1 TextUnitSaver;
    public static final LoaderManagerImpl UrlAnnotationSaver;
    public static final LoaderManagerImpl VerbatimTtsAnnotationSaver;

    static {
        int i = 6;
        SaversKt$LinkSaver$1 saversKt$LinkSaver$1 = SaversKt$LinkSaver$1.INSTANCE$1;
        SaversKt$LinkSaver$2 saversKt$LinkSaver$2 = SaversKt$LinkSaver$2.INSTANCE$1;
        LoaderManagerImpl loaderManagerImpl = SaverKt.AutoSaver;
        new LoaderManagerImpl(saversKt$LinkSaver$1, i, saversKt$LinkSaver$2);
        AnnotationRangeListSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$2, i, SaversKt$LinkSaver$2.INSTANCE$2);
        AnnotationRangeSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$3, i, SaversKt$LinkSaver$2.INSTANCE$3);
        VerbatimTtsAnnotationSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$21, i, SaversKt$LinkSaver$2.INSTANCE$21);
        UrlAnnotationSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$20, i, SaversKt$LinkSaver$2.INSTANCE$20);
        LinkSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE, i, SaversKt$LinkSaver$2.INSTANCE);
        ClickableSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$5, i, SaversKt$LinkSaver$2.INSTANCE$5);
        ParagraphStyleSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$11, i, SaversKt$LinkSaver$2.INSTANCE$11);
        SpanStyleSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$13, i, SaversKt$LinkSaver$2.INSTANCE$13);
        TextLinkStylesSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$17, i, SaversKt$LinkSaver$2.INSTANCE$17);
        TextDecorationSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$14, i, SaversKt$LinkSaver$2.INSTANCE$14);
        TextGeometricTransformSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$15, i, SaversKt$LinkSaver$2.INSTANCE$15);
        TextIndentSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$16, i, SaversKt$LinkSaver$2.INSTANCE$16);
        FontWeightSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$7, i, SaversKt$LinkSaver$2.INSTANCE$7);
        BaselineShiftSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$4, i, SaversKt$LinkSaver$2.INSTANCE$4);
        new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$18, i, SaversKt$LinkSaver$2.INSTANCE$18);
        ShadowSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$12, i, SaversKt$LinkSaver$2.INSTANCE$12);
        ColorSaver = new SaversKt$NonNullValueClassSaver$1(SaversKt$LinkSaver$1.INSTANCE$6, SaversKt$LinkSaver$2.INSTANCE$6);
        TextUnitSaver = new SaversKt$NonNullValueClassSaver$1(SaversKt$LinkSaver$1.INSTANCE$19, SaversKt$LinkSaver$2.INSTANCE$19);
        OffsetSaver = new SaversKt$NonNullValueClassSaver$1(SaversKt$LinkSaver$1.INSTANCE$10, SaversKt$LinkSaver$2.INSTANCE$10);
        LocaleListSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$8, i, SaversKt$LinkSaver$2.INSTANCE$8);
        LocaleSaver = new LoaderManagerImpl(SaversKt$LinkSaver$1.INSTANCE$9, i, SaversKt$LinkSaver$2.INSTANCE$9);
    }

    public static final Object save(Object obj, Saver saver, SaveableHolder saveableHolder) {
        Object save;
        return (obj == null || (save = saver.save(saveableHolder, obj)) == null) ? Boolean.FALSE : save;
    }
}
