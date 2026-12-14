package defpackage;

import android.net.wifi.p2p.WifiP2pManager;

/* JADX INFO: renamed from: mx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6175mx1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ WifiP2pManager T;
    public final /* synthetic */ WifiP2pManager.Channel U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6175mx1(WifiP2pManager wifiP2pManager, WifiP2pManager.Channel channel, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = wifiP2pManager;
        this.U = channel;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6175mx1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6175mx1(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WifiP2pManager wifiP2pManager = this.T;
            WifiP2pManager.Channel channel = this.U;
            this.S = 1;
            C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(this));
            c2181Uz.w();
            try {
                wifiP2pManager.requestConnectionInfo(channel, new C5907lx1(c2181Uz));
            } catch (Exception unused) {
                if (c2181Uz.c()) {
                    c2181Uz.l(null);
                }
            }
            obj = c2181Uz.u();
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
