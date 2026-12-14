package defpackage;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;

/* JADX INFO: renamed from: jp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5339jp1 implements NsdManager.DiscoveryListener {
    public final /* synthetic */ C4253fl1 a;

    public C5339jp1(C4253fl1 c4253fl1) {
        this.a = c4253fl1;
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onDiscoveryStarted(String str) {
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onDiscoveryStopped(String str) {
        this.a.c();
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onServiceFound(NsdServiceInfo nsdServiceInfo) {
        String serviceType = nsdServiceInfo.getServiceType();
        if (serviceType == null || !AbstractC5868ln2.x(serviceType, "_maya._tcp", false)) {
            return;
        }
        nsdServiceInfo.getServiceName();
        C4253fl1 c4253fl1 = this.a;
        synchronized (c4253fl1.g) {
            if (c4253fl1.b) {
                ((C8791wi) c4253fl1.h).h(nsdServiceInfo);
                c4253fl1.d();
            }
        }
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onServiceLost(NsdServiceInfo nsdServiceInfo) {
        nsdServiceInfo.getServiceName();
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onStartDiscoveryFailed(String str, int i) {
        this.a.c();
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onStopDiscoveryFailed(String str, int i) {
        this.a.c();
    }
}
