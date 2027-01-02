package android.support.v4.os;

import android.os.Bundle;
import android.os.IInterface;

/* loaded from: classes.dex */
public interface IResultReceiver extends IInterface {
    public static final String DESCRIPTOR = "android$support$v4$os$IResultReceiver".replace('$', '.');

    void send(int i, Bundle bundle);
}
