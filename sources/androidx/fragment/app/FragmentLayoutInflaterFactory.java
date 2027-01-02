package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.R$styleable;
import androidx.fragment.app.strictmode.FragmentReuseViolation;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class FragmentLayoutInflaterFactory implements LayoutInflater.Factory2 {
    public final FragmentManagerImpl mFragmentManager;

    public FragmentLayoutInflaterFactory(FragmentManagerImpl fragmentManagerImpl) {
        this.mFragmentManager = fragmentManagerImpl;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        FragmentStateManager createOrGetFragmentStateManager;
        boolean equals = FragmentContainerView.class.getName().equals(str);
        FragmentManagerImpl fragmentManagerImpl = this.mFragmentManager;
        if (equals) {
            return new FragmentContainerView(context, attributeSet, fragmentManagerImpl);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Fragment);
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(1, -1);
        String string = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
        if (attributeValue != null) {
            try {
                z = Fragment.class.isAssignableFrom(FragmentManager$3.loadClass(context.getClassLoader(), attributeValue));
            } catch (ClassNotFoundException unused) {
                z = false;
            }
            if (z) {
                int id = view != null ? view.getId() : 0;
                if (id == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                Fragment findFragmentById = resourceId != -1 ? fragmentManagerImpl.findFragmentById(resourceId) : null;
                if (findFragmentById == null && string != null) {
                    MetadataRepo metadataRepo = fragmentManagerImpl.mFragmentStore;
                    ArrayList arrayList = (ArrayList) metadataRepo.mMetadataList;
                    int size = arrayList.size() - 1;
                    while (true) {
                        if (size >= 0) {
                            Fragment fragment = (Fragment) arrayList.get(size);
                            if (fragment != null && string.equals(fragment.mTag)) {
                                findFragmentById = fragment;
                                break;
                            }
                            size--;
                        } else {
                            Iterator it = ((HashMap) metadataRepo.mEmojiCharArray).values().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    findFragmentById = null;
                                    break;
                                }
                                FragmentStateManager fragmentStateManager = (FragmentStateManager) it.next();
                                if (fragmentStateManager != null) {
                                    Fragment fragment2 = fragmentStateManager.mFragment;
                                    if (string.equals(fragment2.mTag)) {
                                        findFragmentById = fragment2;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                if (findFragmentById == null && id != -1) {
                    findFragmentById = fragmentManagerImpl.findFragmentById(id);
                }
                if (findFragmentById == null) {
                    FragmentManager$3 fragmentFactory = fragmentManagerImpl.getFragmentFactory();
                    context.getClassLoader();
                    findFragmentById = fragmentFactory.instantiate(attributeValue);
                    findFragmentById.mFromLayout = true;
                    findFragmentById.mFragmentId = resourceId != 0 ? resourceId : id;
                    findFragmentById.mContainerId = id;
                    findFragmentById.mTag = string;
                    findFragmentById.mInLayout = true;
                    findFragmentById.mFragmentManager = fragmentManagerImpl;
                    FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks = fragmentManagerImpl.mHost;
                    findFragmentById.mHost = fragmentActivity$HostCallbacks;
                    SignInHubActivity signInHubActivity = fragmentActivity$HostCallbacks.mContext;
                    findFragmentById.mCalled = true;
                    if ((fragmentActivity$HostCallbacks != null ? fragmentActivity$HostCallbacks.mActivity : null) != null) {
                        findFragmentById.mCalled = true;
                    }
                    createOrGetFragmentStateManager = fragmentManagerImpl.addFragment(findFragmentById);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Fragment " + findFragmentById + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                } else {
                    if (findFragmentById.mInLayout) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                    }
                    findFragmentById.mInLayout = true;
                    findFragmentById.mFragmentManager = fragmentManagerImpl;
                    FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks2 = fragmentManagerImpl.mHost;
                    findFragmentById.mHost = fragmentActivity$HostCallbacks2;
                    SignInHubActivity signInHubActivity2 = fragmentActivity$HostCallbacks2.mContext;
                    findFragmentById.mCalled = true;
                    if ((fragmentActivity$HostCallbacks2 != null ? fragmentActivity$HostCallbacks2.mActivity : null) != null) {
                        findFragmentById.mCalled = true;
                    }
                    createOrGetFragmentStateManager = fragmentManagerImpl.createOrGetFragmentStateManager(findFragmentById);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Retained Fragment " + findFragmentById + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                }
                ViewGroup viewGroup = (ViewGroup) view;
                FragmentStrictMode.Policy policy = FragmentStrictMode.defaultPolicy;
                FragmentStrictMode.logIfDebuggingEnabled(new FragmentReuseViolation(findFragmentById, "Attempting to use <fragment> tag to add fragment " + findFragmentById + " to container " + viewGroup));
                FragmentStrictMode.getNearestPolicy(findFragmentById).getClass();
                findFragmentById.mContainer = viewGroup;
                createOrGetFragmentStateManager.moveToExpectedState();
                createOrGetFragmentStateManager.ensureInflatedView();
                throw new IllegalStateException(Scale$$ExternalSyntheticOutline0.m("Fragment ", attributeValue, " did not create a view."));
            }
        }
        return null;
    }
}
