package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* JADX INFO: renamed from: mn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6135mn1 {
    public static final /* synthetic */ int a = 0;

    static {
        Ki3.U("NetworkStateTracker");
    }

    public static final C5599kn1 a(ConnectivityManager connectivityManager) {
        boolean zB;
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        try {
            NetworkCapabilities networkCapabilitiesA = AbstractC3458cn1.a(connectivityManager, AbstractC3726dn1.a(connectivityManager));
            zB = networkCapabilitiesA != null ? AbstractC3458cn1.b(networkCapabilitiesA, 16) : false;
        } catch (SecurityException unused) {
            Ki3.w().getClass();
        }
        return new C5599kn1(z, zB, connectivityManager.isActiveNetworkMetered(), (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) ? false : true);
    }
}
