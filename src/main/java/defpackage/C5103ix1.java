package defpackage;

import android.net.wifi.p2p.WifiP2pManager;

/* JADX INFO: renamed from: ix1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5103ix1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC0659Gi0 T;
    public final /* synthetic */ WifiP2pManager U;
    public final /* synthetic */ WifiP2pManager.Channel V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5103ix1(InterfaceC0659Gi0 interfaceC0659Gi0, WifiP2pManager wifiP2pManager, WifiP2pManager.Channel channel, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC0659Gi0;
        this.U = wifiP2pManager;
        this.V = channel;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5103ix1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5103ix1(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            InterfaceC0659Gi0 interfaceC0659Gi0 = this.T;
            WifiP2pManager wifiP2pManager = this.U;
            WifiP2pManager.Channel channel = this.V;
            this.S = 1;
            C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(this));
            c2181Uz.w();
            try {
                interfaceC0659Gi0.i(wifiP2pManager, channel, new C4837hx1(c2181Uz));
            } catch (SecurityException unused) {
                if (c2181Uz.c()) {
                    c2181Uz.l(new Integer(-2));
                }
            } catch (Exception unused2) {
                if (c2181Uz.c()) {
                    c2181Uz.l(new Integer(0));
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
