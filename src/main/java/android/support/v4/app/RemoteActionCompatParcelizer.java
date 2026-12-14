package android.support.v4.app;

import androidx.core.app.RemoteActionCompat;
import defpackage.HK2;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteActionCompatParcelizer extends androidx.core.app.RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(HK2 hk2) {
        return androidx.core.app.RemoteActionCompatParcelizer.read(hk2);
    }

    public static void write(RemoteActionCompat remoteActionCompat, HK2 hk2) {
        androidx.core.app.RemoteActionCompatParcelizer.write(remoteActionCompat, hk2);
    }
}
