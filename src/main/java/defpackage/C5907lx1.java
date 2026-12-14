package defpackage;

import android.net.wifi.p2p.WifiP2pInfo;
import android.net.wifi.p2p.WifiP2pManager;

/* JADX INFO: renamed from: lx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5907lx1 implements WifiP2pManager.ConnectionInfoListener {
    public final /* synthetic */ InterfaceC2077Tz a;

    public C5907lx1(C2181Uz c2181Uz) {
        this.a = c2181Uz;
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.ConnectionInfoListener
    public final void onConnectionInfoAvailable(WifiP2pInfo wifiP2pInfo) {
        InterfaceC2077Tz interfaceC2077Tz = this.a;
        if (interfaceC2077Tz.c()) {
            interfaceC2077Tz.l(wifiP2pInfo);
        }
    }
}
