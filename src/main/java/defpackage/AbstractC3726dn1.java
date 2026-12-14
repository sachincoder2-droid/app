package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: renamed from: dn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3726dn1 {
    public static final Network a(ConnectivityManager connectivityManager) {
        return connectivityManager.getActiveNetwork();
    }
}
