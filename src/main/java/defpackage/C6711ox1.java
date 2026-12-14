package defpackage;

import android.net.wifi.p2p.WifiP2pGroup;
import android.net.wifi.p2p.WifiP2pManager;

/* JADX INFO: renamed from: ox1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6711ox1 implements WifiP2pManager.GroupInfoListener {
    public final /* synthetic */ InterfaceC2077Tz a;

    public C6711ox1(C2181Uz c2181Uz) {
        this.a = c2181Uz;
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.GroupInfoListener
    public final void onGroupInfoAvailable(WifiP2pGroup wifiP2pGroup) {
        InterfaceC2077Tz interfaceC2077Tz = this.a;
        if (interfaceC2077Tz.c()) {
            interfaceC2077Tz.l(wifiP2pGroup);
        }
    }
}
