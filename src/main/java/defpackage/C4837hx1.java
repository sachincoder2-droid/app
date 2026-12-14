package defpackage;

import android.net.wifi.p2p.WifiP2pManager;

/* JADX INFO: renamed from: hx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4837hx1 implements WifiP2pManager.ActionListener {
    public final /* synthetic */ InterfaceC2077Tz a;

    public C4837hx1(C2181Uz c2181Uz) {
        this.a = c2181Uz;
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
    public final void onFailure(int i) {
        InterfaceC2077Tz interfaceC2077Tz = this.a;
        if (interfaceC2077Tz.c()) {
            interfaceC2077Tz.l(Integer.valueOf(i));
        }
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
    public final void onSuccess() {
        InterfaceC2077Tz interfaceC2077Tz = this.a;
        if (interfaceC2077Tz.c()) {
            interfaceC2077Tz.l(2147418112);
        }
    }
}
