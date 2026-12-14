package defpackage;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.Handler;
import java.net.InetAddress;
import java.util.HashMap;

/* JADX INFO: renamed from: ip1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5072ip1 implements NsdManager.ResolveListener {
    public final /* synthetic */ C4253fl1 a;

    public C5072ip1(C4253fl1 c4253fl1) {
        this.a = c4253fl1;
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public final void onResolveFailed(NsdServiceInfo nsdServiceInfo, int i) {
        int iIntValue;
        nsdServiceInfo.getServiceName();
        String serviceName = nsdServiceInfo.getServiceName();
        if (serviceName == null) {
            serviceName = "";
        }
        C4253fl1 c4253fl1 = this.a;
        synchronized (c4253fl1.g) {
            try {
                Integer num = (Integer) ((HashMap) c4253fl1.i).get(serviceName);
                if (num == null) {
                    num = 0;
                }
                iIntValue = num.intValue() + 1;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iIntValue > 3) {
            this.a.b();
            return;
        }
        C4253fl1 c4253fl2 = this.a;
        synchronized (c4253fl2.g) {
            ((HashMap) c4253fl2.i).put(serviceName, Integer.valueOf(iIntValue));
        }
        C4253fl1 c4253fl3 = this.a;
        ((Handler) c4253fl3.f).postDelayed(new RunnableC4805hp1(c4253fl3, nsdServiceInfo, 1), 350L);
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public final void onServiceResolved(NsdServiceInfo nsdServiceInfo) {
        nsdServiceInfo.getServiceName();
        InetAddress host = nsdServiceInfo.getHost();
        if (host != null) {
            host.getHostAddress();
        }
        nsdServiceInfo.getPort();
        C4253fl1 c4253fl1 = this.a;
        ((Handler) c4253fl1.f).post(new RunnableC4805hp1(c4253fl1, nsdServiceInfo, 0));
        c4253fl1.b();
    }
}
