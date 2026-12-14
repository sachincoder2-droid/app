package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.SystemClock;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: renamed from: y61, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9165y61 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ MayaForegroundService b;

    public /* synthetic */ C9165y61(MayaForegroundService mayaForegroundService, int i) {
        this.a = i;
        this.b = mayaForegroundService;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        String strA;
        int i;
        switch (this.a) {
            case 0:
                MayaForegroundService mayaForegroundService = this.b;
                if (mayaForegroundService.P == null && !C4561gv1.g.g(mayaForegroundService.getApplicationContext()).o()) {
                    MayaForegroundService.Q2("network back — flushing spool");
                    mayaForegroundService.a4();
                    return;
                }
                return;
            default:
                this.b.J2 = true;
                this.b.K2 = SystemClock.elapsedRealtime();
                C3022b92 c3022b92 = C3022b92.l;
                long j = this.b.K2;
                synchronized (c3022b92) {
                    c3022b92.c = 0L;
                    c3022b92.b = 0;
                    strA = c3022b92.a(j, -1L, "network");
                }
                if (strA != null) {
                    AbstractC3806e6.c(strA);
                }
                A70 a70 = this.b.z2;
                synchronized (a70) {
                    i = a70.b;
                    a70.a();
                }
                if (i > 0) {
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("LIVE reach reset reason=network-changed after=" + i);
                }
                if (this.b.o2 || this.b.e0) {
                    return;
                }
                MayaForegroundService mayaForegroundService2 = this.b;
                if (mayaForegroundService2.P != null || mayaForegroundService2.P3) {
                    SD0 sd0 = this.b.f2;
                    if ((sd0 != null && sd0.c()) || MayaForegroundService.h6.getValue() == EnumC5004ia1.P || this.b.P3) {
                        if (this.b.Q2 <= 0 || this.b.P3) {
                            this.b.g2 = 0;
                            AbstractC3806e6.c("LIVE reconnect-now reason=network-regained");
                            SD0 sd1 = this.b.f2;
                            if (sd1 != null) {
                                sd1.g(null);
                            }
                            MayaForegroundService mayaForegroundService3 = this.b;
                            mayaForegroundService3.f2 = AbstractC5030if3.f(mayaForegroundService3.O, null, 0, new C2753a91(mayaForegroundService3, null), 3);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        String str;
        switch (this.a) {
            case 1:
                this.b.J2 = networkCapabilities.hasCapability(12);
                if (networkCapabilities.hasTransport(1)) {
                    str = "wifi";
                } else if (networkCapabilities.hasTransport(0)) {
                    str = "cell";
                } else {
                    str = networkCapabilities.hasTransport(3) ? "eth" : "other";
                }
                String str2 = this.b.L2;
                this.b.L2 = str;
                if (str2 != null && !str2.equals(str) && !this.b.o2 && !this.b.e0) {
                    MayaForegroundService mayaForegroundService = this.b;
                    if (mayaForegroundService.P != null) {
                        SD0 sd0 = mayaForegroundService.f2;
                        if (sd0 == null || !sd0.c()) {
                            File file = AbstractC3806e6.a;
                            AbstractC7896tN0.l("LIVE rotate reason=transport ", str2, "->", str);
                            MayaForegroundService.m3(this.b, 2000L, 3000L, false, 4);
                        }
                        break;
                    }
                }
                break;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        switch (this.a) {
            case 1:
                this.b.J2 = false;
                this.b.K2 = SystemClock.elapsedRealtime();
                AbstractC3806e6.c("LIVE network lost");
                break;
            default:
                super.onLost(network);
                break;
        }
    }
}
