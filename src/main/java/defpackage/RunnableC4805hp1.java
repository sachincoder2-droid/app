package defpackage;

import android.net.nsd.NsdServiceInfo;

/* JADX INFO: renamed from: hp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4805hp1 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C4253fl1 P;
    public final /* synthetic */ NsdServiceInfo Q;

    public /* synthetic */ RunnableC4805hp1(C4253fl1 c4253fl1, NsdServiceInfo nsdServiceInfo, int i) {
        this.O = i;
        this.P = c4253fl1;
        this.Q = nsdServiceInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC0139Bi0 interfaceC0139Bi0;
        switch (this.O) {
            case 0:
                C4253fl1 c4253fl1 = this.P;
                NsdServiceInfo nsdServiceInfo = this.Q;
                if (!c4253fl1.b || (interfaceC0139Bi0 = c4253fl1.c) == null) {
                    return;
                }
                interfaceC0139Bi0.k(nsdServiceInfo);
                return;
            default:
                C4253fl1 c4253fl2 = this.P;
                NsdServiceInfo nsdServiceInfo2 = this.Q;
                synchronized (c4253fl2.g) {
                    if (c4253fl2.b) {
                        ((C8791wi) c4253fl2.h).h(nsdServiceInfo2);
                    }
                    break;
                }
                c4253fl2.b();
                return;
        }
    }
}
