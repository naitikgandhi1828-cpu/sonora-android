package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import androidx.media3.common.BasePlayer;
import coil.ImageLoader$Builder;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class NotificationCompat$Builder {
    public final boolean mAllowSystemGeneratedContextualActions;
    public String mChannelId;
    public PendingIntent mContentIntent;
    public CharSequence mContentText;
    public CharSequence mContentTitle;
    public final Context mContext;
    public Bundle mExtras;
    public String mGroupKey;
    public IconCompat mLargeIcon;
    public final Notification mNotification;
    public final ArrayList mPeople;
    public int mPriority;
    public BasePlayer mStyle;
    public boolean mUseChronometer;
    public final ArrayList mActions = new ArrayList();
    public final ArrayList mPersonList = new ArrayList();
    public final ArrayList mInvisibleActions = new ArrayList();
    public boolean mShowWhen = true;
    public boolean mLocalOnly = false;
    public int mVisibility = 0;
    public int mFgsDeferBehavior = 0;

    public NotificationCompat$Builder(Context context, String str) {
        Notification notification = new Notification();
        this.mNotification = notification;
        this.mContext = context;
        this.mChannelId = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.mPriority = 0;
        this.mPeople = new ArrayList();
        this.mAllowSystemGeneratedContextualActions = true;
    }

    public static CharSequence limitCharSequenceLength(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final void addAction(NotificationCompat$Action notificationCompat$Action) {
        this.mActions.add(notificationCompat$Action);
    }

    public final Notification build() {
        Bundle bundle;
        String className;
        int i;
        int i2;
        int i3;
        ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder();
        new ArrayList();
        imageLoader$Builder.options = new Bundle();
        imageLoader$Builder.defaults = this;
        Context context = this.mContext;
        Notification.Builder builder = new Notification.Builder(context, this.mChannelId);
        imageLoader$Builder.applicationContext = builder;
        Notification notification = this.mNotification;
        int i4 = 0;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.mContentTitle).setContentText(this.mContentText).setContentInfo(null).setContentIntent(this.mContentIntent).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        IconCompat iconCompat = this.mLargeIcon;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.toIcon(context));
        builder.setSubText(null).setUsesChronometer(this.mUseChronometer).setPriority(this.mPriority);
        Iterator it = this.mActions.iterator();
        while (it.hasNext()) {
            NotificationCompat$Action notificationCompat$Action = (NotificationCompat$Action) it.next();
            if (notificationCompat$Action.mIcon == null && (i3 = notificationCompat$Action.icon) != 0) {
                notificationCompat$Action.mIcon = IconCompat.createWithResource(null, "", i3);
            }
            IconCompat iconCompat2 = notificationCompat$Action.mIcon;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(iconCompat2 != null ? iconCompat2.toIcon(null) : null, notificationCompat$Action.title, notificationCompat$Action.actionIntent);
            Bundle bundle2 = notificationCompat$Action.mExtras;
            Bundle bundle3 = bundle2 != null ? new Bundle(bundle2) : new Bundle();
            boolean z = notificationCompat$Action.mAllowGeneratedReplies;
            bundle3.putBoolean("android.support.allowGeneratedReplies", z);
            int i5 = Build.VERSION.SDK_INT;
            builder2.setAllowGeneratedReplies(z);
            bundle3.putInt("android.support.action.semanticAction", 0);
            builder2.setSemanticAction(0);
            builder2.setContextual(false);
            if (i5 >= 31) {
                NotificationCompatBuilder$Api31Impl.setAuthenticationRequired(builder2);
            }
            bundle3.putBoolean("android.support.action.showsUserInterface", notificationCompat$Action.mShowsUserInterface);
            builder2.addExtras(bundle3);
            ((Notification.Builder) imageLoader$Builder.applicationContext).addAction(builder2.build());
        }
        Bundle bundle4 = this.mExtras;
        if (bundle4 != null) {
            ((Bundle) imageLoader$Builder.options).putAll(bundle4);
        }
        ((Notification.Builder) imageLoader$Builder.applicationContext).setShowWhen(this.mShowWhen);
        ((Notification.Builder) imageLoader$Builder.applicationContext).setLocalOnly(this.mLocalOnly);
        ((Notification.Builder) imageLoader$Builder.applicationContext).setGroup(this.mGroupKey);
        ((Notification.Builder) imageLoader$Builder.applicationContext).setSortKey(null);
        ((Notification.Builder) imageLoader$Builder.applicationContext).setGroupSummary(false);
        ((Notification.Builder) imageLoader$Builder.applicationContext).setCategory(null);
        ((Notification.Builder) imageLoader$Builder.applicationContext).setColor(0);
        ((Notification.Builder) imageLoader$Builder.applicationContext).setVisibility(this.mVisibility);
        ((Notification.Builder) imageLoader$Builder.applicationContext).setPublicVersion(null);
        ((Notification.Builder) imageLoader$Builder.applicationContext).setSound(notification.sound, notification.audioAttributes);
        ArrayList arrayList = this.mPeople;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((Notification.Builder) imageLoader$Builder.applicationContext).addPerson((String) it2.next());
            }
        }
        ArrayList arrayList2 = this.mInvisibleActions;
        if (arrayList2.size() > 0) {
            if (this.mExtras == null) {
                this.mExtras = new Bundle();
            }
            Bundle bundle5 = this.mExtras.getBundle("android.car.EXTENSIONS");
            if (bundle5 == null) {
                bundle5 = new Bundle();
            }
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i6 = 0;
            while (i6 < arrayList2.size()) {
                String num = Integer.toString(i6);
                NotificationCompat$Action notificationCompat$Action2 = (NotificationCompat$Action) arrayList2.get(i6);
                Bundle bundle8 = new Bundle();
                if (notificationCompat$Action2.mIcon == null && (i2 = notificationCompat$Action2.icon) != 0) {
                    notificationCompat$Action2.mIcon = IconCompat.createWithResource(null, "", i2);
                }
                IconCompat iconCompat3 = notificationCompat$Action2.mIcon;
                bundle8.putInt("icon", iconCompat3 != null ? iconCompat3.getResId() : i4);
                bundle8.putCharSequence("title", notificationCompat$Action2.title);
                bundle8.putParcelable("actionIntent", notificationCompat$Action2.actionIntent);
                Bundle bundle9 = notificationCompat$Action2.mExtras;
                Bundle bundle10 = bundle9 != null ? new Bundle(bundle9) : new Bundle();
                bundle10.putBoolean("android.support.allowGeneratedReplies", notificationCompat$Action2.mAllowGeneratedReplies);
                bundle8.putBundle("extras", bundle10);
                bundle8.putParcelableArray("remoteInputs", null);
                bundle8.putBoolean("showsUserInterface", notificationCompat$Action2.mShowsUserInterface);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(num, bundle8);
                i6++;
                i4 = 0;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (this.mExtras == null) {
                this.mExtras = new Bundle();
            }
            this.mExtras.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) imageLoader$Builder.options).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i7 = Build.VERSION.SDK_INT;
        ((Notification.Builder) imageLoader$Builder.applicationContext).setExtras(this.mExtras);
        ((Notification.Builder) imageLoader$Builder.applicationContext).setRemoteInputHistory(null);
        ((Notification.Builder) imageLoader$Builder.applicationContext).setBadgeIconType(0);
        ((Notification.Builder) imageLoader$Builder.applicationContext).setSettingsText(null);
        ((Notification.Builder) imageLoader$Builder.applicationContext).setShortcutId(null);
        ((Notification.Builder) imageLoader$Builder.applicationContext).setTimeoutAfter(0L);
        ((Notification.Builder) imageLoader$Builder.applicationContext).setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(this.mChannelId)) {
            ((Notification.Builder) imageLoader$Builder.applicationContext).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator it3 = this.mPersonList.iterator();
        if (it3.hasNext()) {
            it3.next().getClass();
            throw new ClassCastException();
        }
        ((Notification.Builder) imageLoader$Builder.applicationContext).setAllowSystemGeneratedContextualActions(this.mAllowSystemGeneratedContextualActions);
        ((Notification.Builder) imageLoader$Builder.applicationContext).setBubbleMetadata(null);
        if (i7 >= 31 && (i = this.mFgsDeferBehavior) != 0) {
            NotificationCompatBuilder$Api31Impl.setForegroundServiceBehavior((Notification.Builder) imageLoader$Builder.applicationContext, i);
        }
        NotificationCompat$Builder notificationCompat$Builder = (NotificationCompat$Builder) imageLoader$Builder.defaults;
        BasePlayer basePlayer = notificationCompat$Builder.mStyle;
        if (basePlayer != null) {
            basePlayer.apply(imageLoader$Builder);
        }
        Notification build = ((Notification.Builder) imageLoader$Builder.applicationContext).build();
        if (basePlayer != null) {
            notificationCompat$Builder.mStyle.getClass();
        }
        if (basePlayer != null && (bundle = build.extras) != null && (className = basePlayer.getClassName()) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", className);
        }
        return build;
    }

    public final void setContentText(CharSequence charSequence) {
        this.mContentText = limitCharSequenceLength(charSequence);
    }

    public final void setFlag(int i, boolean z) {
        Notification notification = this.mNotification;
        if (z) {
            notification.flags = i | notification.flags;
        } else {
            notification.flags = (~i) & notification.flags;
        }
    }

    public final void setLargeIcon(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.mObj1 = bitmap;
            iconCompat = iconCompat2;
        }
        this.mLargeIcon = iconCompat;
    }

    public final void setStyle(BasePlayer basePlayer) {
        if (this.mStyle != basePlayer) {
            this.mStyle = basePlayer;
            if (((NotificationCompat$Builder) basePlayer.window) != this) {
                basePlayer.window = this;
                setStyle(basePlayer);
            }
        }
    }
}
