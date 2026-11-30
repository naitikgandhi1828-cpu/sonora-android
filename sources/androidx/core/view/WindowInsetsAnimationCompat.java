package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.compose.foundation.layout.InsetsListener;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import androidx.loader.app.LoaderManagerImpl;
import com.google.android.gms.tasks.zzi;
import com.sonora.player.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class WindowInsetsAnimationCompat {
    public Impl mImpl;

    public abstract class Impl {
        public final long mDurationMillis;
        public float mFraction;
        public final Interpolator mInterpolator;

        public Impl(Interpolator interpolator, long j) {
            this.mInterpolator = interpolator;
            this.mDurationMillis = j;
        }

        public long getDurationMillis() {
            return this.mDurationMillis;
        }

        public float getInterpolatedFraction() {
            Interpolator interpolator = this.mInterpolator;
            return interpolator != null ? interpolator.getInterpolation(this.mFraction) : this.mFraction;
        }

        public void setFraction(float f) {
            this.mFraction = f;
        }
    }

    public final class Impl21 extends Impl {
        public static final PathInterpolator SHOW_IME_INTERPOLATOR = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
        public static final FastOutLinearInInterpolator HIDE_IME_INTERPOLATOR = new FastOutLinearInInterpolator(FastOutLinearInInterpolator.VALUES);
        public static final DecelerateInterpolator DEFAULT_INSET_INTERPOLATOR = new DecelerateInterpolator();

        public final class Impl21OnApplyWindowInsetsListener implements View.OnApplyWindowInsetsListener {
            public final InsetsListener mCallback;
            public WindowInsetsCompat mLastInsets;

            public Impl21OnApplyWindowInsetsListener(View view, InsetsListener insetsListener) {
                WindowInsetsCompat windowInsetsCompat;
                this.mCallback = insetsListener;
                int i = ViewCompat.$r8$clinit;
                WindowInsetsCompat rootWindowInsets = ViewCompat.Api23Impl.getRootWindowInsets(view);
                if (rootWindowInsets != null) {
                    windowInsetsCompat = (Build.VERSION.SDK_INT >= 30 ? new WindowInsetsCompat.BuilderImpl30(rootWindowInsets) : new WindowInsetsCompat.BuilderImpl29(rootWindowInsets)).build();
                } else {
                    windowInsetsCompat = null;
                }
                this.mLastInsets = windowInsetsCompat;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(final View view, WindowInsets windowInsets) {
                WindowInsetsCompat.Impl impl;
                if (!view.isLaidOut()) {
                    this.mLastInsets = WindowInsetsCompat.toWindowInsetsCompat(view, windowInsets);
                    return Impl21.forwardToViewIfNeeded(view, windowInsets);
                }
                final WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(view, windowInsets);
                if (this.mLastInsets == null) {
                    int i = ViewCompat.$r8$clinit;
                    this.mLastInsets = ViewCompat.Api23Impl.getRootWindowInsets(view);
                }
                if (this.mLastInsets == null) {
                    this.mLastInsets = windowInsetsCompat;
                    return Impl21.forwardToViewIfNeeded(view, windowInsets);
                }
                InsetsListener callback = Impl21.getCallback(view);
                if (callback != null && Objects.equals(callback.mDispachedInsets, windowInsets)) {
                    return Impl21.forwardToViewIfNeeded(view, windowInsets);
                }
                WindowInsetsCompat windowInsetsCompat2 = this.mLastInsets;
                int i2 = 1;
                int i3 = 0;
                while (true) {
                    impl = windowInsetsCompat.mImpl;
                    if (i2 > 256) {
                        break;
                    }
                    if (!impl.getInsets(i2).equals(windowInsetsCompat2.mImpl.getInsets(i2))) {
                        i3 |= i2;
                    }
                    i2 <<= 1;
                }
                if (i3 == 0) {
                    return Impl21.forwardToViewIfNeeded(view, windowInsets);
                }
                final WindowInsetsCompat windowInsetsCompat3 = this.mLastInsets;
                final WindowInsetsAnimationCompat windowInsetsAnimationCompat = new WindowInsetsAnimationCompat(i3, (i3 & 8) != 0 ? impl.getInsets(8).bottom > windowInsetsCompat3.mImpl.getInsets(8).bottom ? Impl21.SHOW_IME_INTERPOLATOR : Impl21.HIDE_IME_INTERPOLATOR : Impl21.DEFAULT_INSET_INTERPOLATOR, 160L);
                windowInsetsAnimationCompat.mImpl.setFraction(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(windowInsetsAnimationCompat.mImpl.getDurationMillis());
                Insets insets = impl.getInsets(i3);
                Insets insets2 = windowInsetsCompat3.mImpl.getInsets(i3);
                int min = Math.min(insets.left, insets2.left);
                int i4 = insets.top;
                int i5 = insets2.top;
                int min2 = Math.min(i4, i5);
                int i6 = insets.right;
                int i7 = insets2.right;
                int min3 = Math.min(i6, i7);
                int i8 = insets.bottom;
                final int i9 = i3;
                int i10 = insets2.bottom;
                LoaderManagerImpl loaderManagerImpl = new LoaderManagerImpl(Insets.of(min, min2, min3, Math.min(i8, i10)), 20, Insets.of(Math.max(insets.left, insets2.left), Math.max(i4, i5), Math.max(i6, i7), Math.max(i8, i10)));
                Impl21.dispatchOnPrepare(view, windowInsets, false);
                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float f;
                        WindowInsetsAnimationCompat windowInsetsAnimationCompat2;
                        WindowInsetsCompat.BuilderImpl builderImpl;
                        float animatedFraction = valueAnimator.getAnimatedFraction();
                        WindowInsetsAnimationCompat windowInsetsAnimationCompat3 = WindowInsetsAnimationCompat.this;
                        windowInsetsAnimationCompat3.mImpl.setFraction(animatedFraction);
                        float interpolatedFraction = windowInsetsAnimationCompat3.mImpl.getInterpolatedFraction();
                        PathInterpolator pathInterpolator = Impl21.SHOW_IME_INTERPOLATOR;
                        int i11 = Build.VERSION.SDK_INT;
                        WindowInsetsCompat windowInsetsCompat4 = windowInsetsCompat;
                        WindowInsetsCompat.BuilderImpl builderImpl30 = i11 >= 30 ? new WindowInsetsCompat.BuilderImpl30(windowInsetsCompat4) : new WindowInsetsCompat.BuilderImpl29(windowInsetsCompat4);
                        int i12 = 1;
                        while (i12 <= 256) {
                            int i13 = i9 & i12;
                            WindowInsetsCompat.Impl impl2 = windowInsetsCompat4.mImpl;
                            if (i13 == 0) {
                                builderImpl30.setInsets(i12, impl2.getInsets(i12));
                                f = interpolatedFraction;
                                windowInsetsAnimationCompat2 = windowInsetsAnimationCompat3;
                                builderImpl = builderImpl30;
                            } else {
                                Insets insets3 = impl2.getInsets(i12);
                                Insets insets4 = windowInsetsCompat3.mImpl.getInsets(i12);
                                int i14 = insets3.left;
                                float f2 = 1.0f - interpolatedFraction;
                                int i15 = (int) (((i14 - insets4.left) * f2) + 0.5d);
                                int i16 = insets4.top;
                                int i17 = insets3.top;
                                f = interpolatedFraction;
                                int i18 = (int) (((i17 - i16) * f2) + 0.5d);
                                int i19 = insets4.right;
                                int i20 = insets3.right;
                                windowInsetsAnimationCompat2 = windowInsetsAnimationCompat3;
                                int i21 = (int) (((i20 - i19) * f2) + 0.5d);
                                int i22 = insets4.bottom;
                                int i23 = insets3.bottom;
                                float f3 = (i23 - i22) * f2;
                                builderImpl = builderImpl30;
                                int i24 = (int) (f3 + 0.5d);
                                int max = Math.max(0, i14 - i15);
                                int max2 = Math.max(0, i17 - i18);
                                int max3 = Math.max(0, i20 - i21);
                                int max4 = Math.max(0, i23 - i24);
                                if (max != i15 || max2 != i18 || max3 != i21 || max4 != i24) {
                                    insets3 = Insets.of(max, max2, max3, max4);
                                }
                                builderImpl.setInsets(i12, insets3);
                            }
                            i12 <<= 1;
                            interpolatedFraction = f;
                            builderImpl30 = builderImpl;
                            windowInsetsAnimationCompat3 = windowInsetsAnimationCompat2;
                        }
                        WindowInsetsCompat build = builderImpl30.build();
                        Collections.singletonList(windowInsetsAnimationCompat3);
                        Impl21.dispatchOnProgress(view, build);
                    }
                });
                duration.addListener(new AnimatorListenerAdapter() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        WindowInsetsAnimationCompat windowInsetsAnimationCompat2 = windowInsetsAnimationCompat;
                        windowInsetsAnimationCompat2.mImpl.setFraction(1.0f);
                        Impl21.dispatchOnEnd(view, windowInsetsAnimationCompat2);
                    }
                });
                zzi zziVar = new zzi(view, windowInsetsAnimationCompat, loaderManagerImpl, duration);
                if (view == null) {
                    throw new NullPointerException("view == null");
                }
                OneShotPreDrawListener oneShotPreDrawListener = new OneShotPreDrawListener(view, zziVar);
                view.getViewTreeObserver().addOnPreDrawListener(oneShotPreDrawListener);
                view.addOnAttachStateChangeListener(oneShotPreDrawListener);
                this.mLastInsets = windowInsetsCompat;
                return Impl21.forwardToViewIfNeeded(view, windowInsets);
            }
        }

        public static void dispatchOnEnd(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
            InsetsListener callback = getCallback(view);
            if (callback != null) {
                callback.onEnd(windowInsetsAnimationCompat);
                if (callback.mDispatchMode == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    dispatchOnEnd(viewGroup.getChildAt(i), windowInsetsAnimationCompat);
                }
            }
        }

        public static void dispatchOnPrepare(View view, WindowInsets windowInsets, boolean z) {
            InsetsListener callback = getCallback(view);
            if (callback != null) {
                callback.mDispachedInsets = windowInsets;
                if (!z) {
                    z = true;
                    callback.prepared = true;
                    callback.runningAnimation = true;
                    if (callback.mDispatchMode != 0) {
                        z = false;
                    }
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    dispatchOnPrepare(viewGroup.getChildAt(i), windowInsets, z);
                }
            }
        }

        public static void dispatchOnProgress(View view, WindowInsetsCompat windowInsetsCompat) {
            InsetsListener callback = getCallback(view);
            if (callback != null) {
                WindowInsetsHolder windowInsetsHolder = callback.composeInsets;
                WindowInsetsHolder.update$default(windowInsetsHolder, windowInsetsCompat);
                if (windowInsetsHolder.consumes) {
                    windowInsetsCompat = WindowInsetsCompat.CONSUMED;
                }
                if (callback.mDispatchMode == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    dispatchOnProgress(viewGroup.getChildAt(i), windowInsetsCompat);
                }
            }
        }

        public static void dispatchOnStart(View view) {
            InsetsListener callback = getCallback(view);
            if (callback != null) {
                callback.prepared = false;
                if (callback.mDispatchMode == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    dispatchOnStart(viewGroup.getChildAt(i));
                }
            }
        }

        public static WindowInsets forwardToViewIfNeeded(View view, WindowInsets windowInsets) {
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        public static InsetsListener getCallback(View view) {
            Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
            if (tag instanceof Impl21OnApplyWindowInsetsListener) {
                return ((Impl21OnApplyWindowInsetsListener) tag).mCallback;
            }
            return null;
        }
    }

    public final class Impl30 extends Impl {
        public final WindowInsetsAnimation mWrapped;

        public final class ProxyCallback extends WindowInsetsAnimation$Callback {
            public final HashMap mAnimations;
            public final InsetsListener mCompat;
            public ArrayList mTmpRunningAnimations;

            public ProxyCallback(InsetsListener insetsListener) {
                super(insetsListener.mDispatchMode);
                this.mAnimations = new HashMap();
                this.mCompat = insetsListener;
            }

            public final WindowInsetsAnimationCompat getWindowInsetsAnimationCompat(WindowInsetsAnimation windowInsetsAnimation) {
                WindowInsetsAnimationCompat windowInsetsAnimationCompat = (WindowInsetsAnimationCompat) this.mAnimations.get(windowInsetsAnimation);
                if (windowInsetsAnimationCompat == null) {
                    windowInsetsAnimationCompat = new WindowInsetsAnimationCompat(0, null, 0L);
                    if (Build.VERSION.SDK_INT >= 30) {
                        windowInsetsAnimationCompat.mImpl = new Impl30(windowInsetsAnimation);
                    }
                    this.mAnimations.put(windowInsetsAnimation, windowInsetsAnimationCompat);
                }
                return windowInsetsAnimationCompat;
            }

            public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.mCompat.onEnd(getWindowInsetsAnimationCompat(windowInsetsAnimation));
                this.mAnimations.remove(windowInsetsAnimation);
            }

            public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                InsetsListener insetsListener = this.mCompat;
                getWindowInsetsAnimationCompat(windowInsetsAnimation);
                insetsListener.prepared = true;
                insetsListener.runningAnimation = true;
            }

            public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
                float fraction;
                ArrayList arrayList = this.mTmpRunningAnimations;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    this.mTmpRunningAnimations = arrayList2;
                    Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation m = WindowInsetsCompat$Impl30$$ExternalSyntheticApiModelOutline0.m(list.get(size));
                    WindowInsetsAnimationCompat windowInsetsAnimationCompat = getWindowInsetsAnimationCompat(m);
                    fraction = m.getFraction();
                    windowInsetsAnimationCompat.mImpl.setFraction(fraction);
                    this.mTmpRunningAnimations.add(windowInsetsAnimationCompat);
                }
                InsetsListener insetsListener = this.mCompat;
                WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(null, windowInsets);
                WindowInsetsHolder windowInsetsHolder = insetsListener.composeInsets;
                WindowInsetsHolder.update$default(windowInsetsHolder, windowInsetsCompat);
                if (windowInsetsHolder.consumes) {
                    windowInsetsCompat = WindowInsetsCompat.CONSUMED;
                }
                return windowInsetsCompat.toWindowInsets();
            }

            public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                android.graphics.Insets lowerBound;
                android.graphics.Insets upperBound;
                InsetsListener insetsListener = this.mCompat;
                getWindowInsetsAnimationCompat(windowInsetsAnimation);
                lowerBound = bounds.getLowerBound();
                Insets compatInsets = Insets.toCompatInsets(lowerBound);
                upperBound = bounds.getUpperBound();
                Insets compatInsets2 = Insets.toCompatInsets(upperBound);
                insetsListener.prepared = false;
                WindowInsetsCompat$Impl30$$ExternalSyntheticApiModelOutline0.m612m();
                return WindowInsetsCompat$Impl30$$ExternalSyntheticApiModelOutline0.m(compatInsets.toPlatformInsets(), compatInsets2.toPlatformInsets());
            }
        }

        public Impl30(WindowInsetsAnimation windowInsetsAnimation) {
            super(null, 0L);
            this.mWrapped = windowInsetsAnimation;
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public final long getDurationMillis() {
            long durationMillis;
            durationMillis = this.mWrapped.getDurationMillis();
            return durationMillis;
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public final float getInterpolatedFraction() {
            float interpolatedFraction;
            interpolatedFraction = this.mWrapped.getInterpolatedFraction();
            return interpolatedFraction;
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public final void setFraction(float f) {
            this.mWrapped.setFraction(f);
        }
    }

    public WindowInsetsAnimationCompat(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.mImpl = new Impl30(WindowInsetsCompat$Impl30$$ExternalSyntheticApiModelOutline0.m(i, interpolator, j));
        } else {
            this.mImpl = new Impl21(interpolator, j);
        }
    }
}
