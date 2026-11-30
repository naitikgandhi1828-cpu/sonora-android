package com.google.android.gms.auth.api.signin.internal;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.StatusPendingResult;
import com.google.android.gms.common.internal.zzah;
import com.google.common.base.Splitter;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes.dex */
public final class zbb implements Runnable {
    public static final Splitter zba = new Splitter("RevokeAccessOperation", new String[0]);
    public final String zbb;
    public final StatusPendingResult zbc;

    public zbb(String str) {
        zzah.checkNotEmpty(str);
        this.zbb = str;
        this.zbc = new StatusPendingResult(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Splitter splitter = zba;
        Status status = Status.RESULT_INTERNAL_ERROR;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.zbb).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.RESULT_SUCCESS;
            } else {
                Log.e((String) splitter.trimmer, splitter.format("Unable to revoke access!", new Object[0]));
            }
            String str = "Response Code: " + responseCode;
            Object[] objArr = new Object[0];
            if (splitter.limit <= 3) {
                Log.d((String) splitter.trimmer, splitter.format(str, objArr));
            }
        } catch (IOException e) {
            Log.e((String) splitter.trimmer, splitter.format("IOException when revoking access: ".concat(String.valueOf(e.toString())), new Object[0]));
        } catch (Exception e2) {
            Log.e((String) splitter.trimmer, splitter.format("Exception when revoking access: ".concat(String.valueOf(e2.toString())), new Object[0]));
        }
        this.zbc.setResult(status);
    }
}
