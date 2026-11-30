package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultRegistry$CallbackAndContract;
import androidx.activity.result.ActivityResultRegistry$generateRandomNumber$1;
import androidx.activity.result.ActivityResultRegistry$register$3;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.core.app.ActivityCompat$RequestPermissionsRequestCodeValidator;
import androidx.core.os.BundleCompat$Api33Impl;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.common.util.ListenerSet$$ExternalSyntheticLambda1;
import androidx.tracing.Trace;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import kotlin.collections.EmptyMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.GeneratorSequence;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt$filterNotNull$1;

/* loaded from: classes.dex */
public final class ComponentActivity$activityResultRegistry$1 {
    public final /* synthetic */ ComponentActivity this$0;
    public final LinkedHashMap rcToKey = new LinkedHashMap();
    public final LinkedHashMap keyToRc = new LinkedHashMap();
    public final LinkedHashMap keyToLifecycleContainers = new LinkedHashMap();
    public final ArrayList launchedKeys = new ArrayList();
    public final transient LinkedHashMap keyToCallback = new LinkedHashMap();
    public final LinkedHashMap parsedPendingResults = new LinkedHashMap();
    public final Bundle pendingResults = new Bundle();

    public ComponentActivity$activityResultRegistry$1(ComponentActivity componentActivity) {
        this.this$0 = componentActivity;
    }

    public final boolean dispatchResult(int i, int i2, Intent intent) {
        String str = (String) this.rcToKey.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        ActivityResultRegistry$CallbackAndContract activityResultRegistry$CallbackAndContract = (ActivityResultRegistry$CallbackAndContract) this.keyToCallback.get(str);
        if ((activityResultRegistry$CallbackAndContract != null ? activityResultRegistry$CallbackAndContract.callback : null) != null) {
            ArrayList arrayList = this.launchedKeys;
            if (arrayList.contains(str)) {
                activityResultRegistry$CallbackAndContract.callback.onActivityResult(activityResultRegistry$CallbackAndContract.contract.parseResult(intent, i2));
                arrayList.remove(str);
                return true;
            }
        }
        this.parsedPendingResults.remove(str);
        this.pendingResults.putParcelable(str, new ActivityResult(intent, i2));
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x010b, code lost:
    
        if (r10 >= 2) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLaunch(int i, FragmentManager$FragmentIntentSenderContract fragmentManager$FragmentIntentSenderContract, Object obj) {
        DrawResult drawResult;
        Intent input;
        Bundle bundleExtra;
        Intent intent;
        int extensionVersion;
        Bundle bundle;
        ComponentActivity componentActivity = this.this$0;
        switch (fragmentManager$FragmentIntentSenderContract.$r8$classId) {
            case 1:
                drawResult = null;
                break;
            case 2:
                String[] input2 = (String[]) obj;
                Intrinsics.checkNotNullParameter(input2, "input");
                drawResult = null;
                break;
            case 3:
                PickVisualMediaRequest input3 = (PickVisualMediaRequest) obj;
                Intrinsics.checkNotNullParameter(input3, "input");
                drawResult = null;
                break;
            case 4:
                String[] input4 = (String[]) obj;
                Intrinsics.checkNotNullParameter(input4, "input");
                if (input4.length == 0) {
                    drawResult = new DrawResult(EmptyMap.INSTANCE);
                    break;
                } else {
                    for (String str : input4) {
                        if (Trace.checkSelfPermission(componentActivity, str) != 0) {
                            drawResult = null;
                            break;
                        }
                    }
                    int mapCapacity = MapsKt__MapsKt.mapCapacity(input4.length);
                    if (mapCapacity < 16) {
                        mapCapacity = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(mapCapacity);
                    for (String str2 : input4) {
                        linkedHashMap.put(str2, Boolean.TRUE);
                    }
                    drawResult = new DrawResult(linkedHashMap);
                    break;
                }
            case OffsetKt.Right /* 5 */:
                String input5 = (String) obj;
                Intrinsics.checkNotNullParameter(input5, "input");
                if (Trace.checkSelfPermission(componentActivity, input5) == 0) {
                    drawResult = new DrawResult(Boolean.TRUE);
                    break;
                }
                drawResult = null;
                break;
            default:
                drawResult = null;
                break;
        }
        if (drawResult != null) {
            new Handler(Looper.getMainLooper()).post(new ListenerSet$$ExternalSyntheticLambda1(this, i, drawResult, 1));
            return;
        }
        switch (fragmentManager$FragmentIntentSenderContract.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                IntentSenderRequest intentSenderRequest = (IntentSenderRequest) obj;
                input = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = intentSenderRequest.fillInIntent;
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    input.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        intentSenderRequest = new IntentSenderRequest(intentSenderRequest.intentSender, null, intentSenderRequest.flagsMask, intentSenderRequest.flagsValues);
                    }
                }
                input.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + input);
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                input = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
                if (uri != null) {
                    input.putExtra("android.provider.extra.INITIAL_URI", uri);
                    break;
                }
                break;
            case 2:
                String[] input6 = (String[]) obj;
                Intrinsics.checkNotNullParameter(input6, "input");
                input = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", input6).putExtra("android.intent.extra.ALLOW_MULTIPLE", true).setType("*/*");
                Intrinsics.checkNotNullExpressionValue(input, "Intent(Intent.ACTION_OPE…          .setType(\"*/*\")");
                break;
            case 3:
                PickVisualMediaRequest input7 = (PickVisualMediaRequest) obj;
                Intrinsics.checkNotNullParameter(input7, "input");
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 33) {
                    if (i2 >= 30) {
                        extensionVersion = SdkExtensions.getExtensionVersion(30);
                        break;
                    }
                    if (componentActivity.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112) != null) {
                        ResolveInfo resolveActivity = componentActivity.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
                        if (resolveActivity == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        ActivityInfo activityInfo = resolveActivity.activityInfo;
                        intent = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
                        intent.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
                        intent.setType(WindowCompat.getVisualMimeType$activity_release(input7.mediaType));
                    } else if (componentActivity.getPackageManager().resolveActivity(new Intent("com.google.android.gms.provider.action.PICK_IMAGES"), 1114112) == null) {
                        input = new Intent("android.intent.action.OPEN_DOCUMENT");
                        input.setType(WindowCompat.getVisualMimeType$activity_release(input7.mediaType));
                        if (input.getType() == null) {
                            input.setType("*/*");
                            input.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                            break;
                        }
                    } else {
                        ResolveInfo resolveActivity2 = componentActivity.getPackageManager().resolveActivity(new Intent("com.google.android.gms.provider.action.PICK_IMAGES"), 1114112);
                        if (resolveActivity2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        ActivityInfo activityInfo2 = resolveActivity2.activityInfo;
                        intent = new Intent("com.google.android.gms.provider.action.PICK_IMAGES");
                        intent.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
                        intent.setType(WindowCompat.getVisualMimeType$activity_release(input7.mediaType));
                    }
                    input = intent;
                    break;
                }
                input = new Intent("android.provider.action.PICK_IMAGES");
                input.setType(WindowCompat.getVisualMimeType$activity_release(input7.mediaType));
                break;
            case 4:
                String[] input8 = (String[]) obj;
                Intrinsics.checkNotNullParameter(input8, "input");
                input = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input8);
                Intrinsics.checkNotNullExpressionValue(input, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                break;
            case OffsetKt.Right /* 5 */:
                String input9 = (String) obj;
                Intrinsics.checkNotNullParameter(input9, "input");
                input = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{input9});
                Intrinsics.checkNotNullExpressionValue(input, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                break;
            case OffsetKt.End /* 6 */:
                input = (Intent) obj;
                Intrinsics.checkNotNullParameter(input, "input");
                break;
            default:
                IntentSenderRequest input10 = (IntentSenderRequest) obj;
                Intrinsics.checkNotNullParameter(input10, "input");
                input = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", input10);
                Intrinsics.checkNotNullExpressionValue(input, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
                break;
        }
        if (input.getExtras() != null) {
            Bundle extras = input.getExtras();
            Intrinsics.checkNotNull(extras);
            if (extras.getClassLoader() == null) {
                input.setExtrasClassLoader(componentActivity.getClassLoader());
            }
        }
        if (input.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra2 = input.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            input.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle = bundleExtra2;
        } else {
            bundle = null;
        }
        if (!"androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(input.getAction())) {
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(input.getAction())) {
                componentActivity.startActivityForResult(input, i, bundle);
                return;
            }
            IntentSenderRequest intentSenderRequest2 = (IntentSenderRequest) input.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                Intrinsics.checkNotNull(intentSenderRequest2);
                componentActivity.startIntentSenderForResult(intentSenderRequest2.intentSender, i, intentSenderRequest2.fillInIntent, intentSenderRequest2.flagsMask, intentSenderRequest2.flagsValues, 0, bundle);
                return;
            } catch (IntentSender.SendIntentException e) {
                new Handler(Looper.getMainLooper()).post(new ListenerSet$$ExternalSyntheticLambda1(this, i, e, 2));
                return;
            }
        }
        String[] stringArrayExtra = input.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        if (stringArrayExtra == null) {
            stringArrayExtra = new String[0];
        }
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < stringArrayExtra.length; i3++) {
            if (TextUtils.isEmpty(stringArrayExtra[i3])) {
                throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i3], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i3));
            }
        }
        int size = hashSet.size();
        String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
        if (size > 0) {
            if (size == stringArrayExtra.length) {
                return;
            }
            int i4 = 0;
            for (int i5 = 0; i5 < stringArrayExtra.length; i5++) {
                if (!hashSet.contains(Integer.valueOf(i5))) {
                    strArr[i4] = stringArrayExtra[i5];
                    i4++;
                }
            }
        }
        if (componentActivity instanceof ActivityCompat$RequestPermissionsRequestCodeValidator) {
        }
        componentActivity.requestPermissions(stringArrayExtra, i);
    }

    public final ActivityResultRegistry$register$3 register(String key, FragmentManager$FragmentIntentSenderContract fragmentManager$FragmentIntentSenderContract, ActivityResultCallback activityResultCallback) {
        Object parcelable;
        Intrinsics.checkNotNullParameter(key, "key");
        LinkedHashMap linkedHashMap = this.keyToRc;
        if (((Integer) linkedHashMap.get(key)) == null) {
            Iterator it = ((ConstrainedOnceSequence) SequencesKt.constrainOnce(new GeneratorSequence(ActivityResultRegistry$generateRandomNumber$1.INSTANCE, new SequencesKt___SequencesKt$filterNotNull$1(1, 1)))).iterator();
            while (it.hasNext()) {
                Number number = (Number) it.next();
                int intValue = number.intValue();
                LinkedHashMap linkedHashMap2 = this.rcToKey;
                if (!linkedHashMap2.containsKey(Integer.valueOf(intValue))) {
                    int intValue2 = number.intValue();
                    linkedHashMap2.put(Integer.valueOf(intValue2), key);
                    linkedHashMap.put(key, Integer.valueOf(intValue2));
                }
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
        this.keyToCallback.put(key, new ActivityResultRegistry$CallbackAndContract(activityResultCallback, fragmentManager$FragmentIntentSenderContract));
        LinkedHashMap linkedHashMap3 = this.parsedPendingResults;
        if (linkedHashMap3.containsKey(key)) {
            Object obj = linkedHashMap3.get(key);
            linkedHashMap3.remove(key);
            activityResultCallback.onActivityResult(obj);
        }
        int i = Build.VERSION.SDK_INT;
        Bundle bundle = this.pendingResults;
        if (i >= 34) {
            parcelable = BundleCompat$Api33Impl.getParcelable(key, bundle);
        } else {
            parcelable = bundle.getParcelable(key);
            if (!ActivityResult.class.isInstance(parcelable)) {
                parcelable = null;
            }
        }
        ActivityResult activityResult = (ActivityResult) parcelable;
        if (activityResult != null) {
            bundle.remove(key);
            activityResultCallback.onActivityResult(fragmentManager$FragmentIntentSenderContract.parseResult(activityResult.data, activityResult.resultCode));
        }
        return new ActivityResultRegistry$register$3(this, key, fragmentManager$FragmentIntentSenderContract);
    }
}
