package defpackage;

import android.net.wifi.p2p.WifiP2pConfig;
import android.net.wifi.p2p.WifiP2pManager;

/* JADX INFO: renamed from: nx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6443nx1 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WifiP2pConfig Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6443nx1(WifiP2pConfig wifiP2pConfig, int i) {
        super(3);
        this.P = i;
        this.Q = wifiP2pConfig;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                ((WifiP2pManager) obj).createGroup((WifiP2pManager.Channel) obj2, this.Q, (WifiP2pManager.ActionListener) obj3);
                break;
            default:
                ((WifiP2pManager) obj).connect((WifiP2pManager.Channel) obj2, this.Q, (WifiP2pManager.ActionListener) obj3);
                break;
        }
        return UG2.a;
    }
}
