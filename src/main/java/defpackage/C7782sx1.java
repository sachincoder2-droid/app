package defpackage;

import android.net.wifi.p2p.WifiP2pGroup;

/* JADX INFO: renamed from: sx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7782sx1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C8854wx1 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7782sx1(C8854wx1 c8854wx1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c8854wx1;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7782sx1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7782sx1(this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a2  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WifiP2pGroup wifiP2pGroup;
        XU xu = XU.O;
        int i = this.S;
        C8854wx1 c8854wx1 = this.T;
        if (i == 0) {
            Gg3.i(obj);
            TP tp = TP.j0;
            this.S = 1;
            if (c8854wx1.c(3000L, tp, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        Gg3.i(obj);
                        AbstractC9172y73.d("p2p group_removed rc=" + ((Number) obj).intValue());
                        return UG2.a;
                    }
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                    AbstractC9172y73.d("p2p group_removed_blind rc=" + ((Number) obj).intValue());
                    return UG2.a;
                }
                Gg3.i(obj);
                wifiP2pGroup = (WifiP2pGroup) obj;
                if (wifiP2pGroup == null && AbstractC2894ag3.b(wifiP2pGroup.getNetworkName(), this.U)) {
                    TP tp2 = TP.k0;
                    this.S = 3;
                    obj = c8854wx1.c(4000L, tp2, this);
                    if (obj == xu) {
                        return xu;
                    }
                    AbstractC9172y73.d("p2p group_removed rc=" + ((Number) obj).intValue());
                } else if (wifiP2pGroup == null) {
                    TP tp3 = TP.l0;
                    this.S = 4;
                    obj = c8854wx1.c(4000L, tp3, this);
                    if (obj == xu) {
                        return xu;
                    }
                    AbstractC9172y73.d("p2p group_removed_blind rc=" + ((Number) obj).intValue());
                } else {
                    AbstractC9172y73.d("p2p group_left_alone other=1");
                }
                return UG2.a;
            }
            Gg3.i(obj);
        }
        this.S = 2;
        obj = c8854wx1.w(2000L, this);
        if (obj == xu) {
            return xu;
        }
        wifiP2pGroup = (WifiP2pGroup) obj;
        if (wifiP2pGroup == null) {
        }
        if (wifiP2pGroup == null) {
            TP tp4 = TP.l0;
            this.S = 4;
            obj = c8854wx1.c(4000L, tp4, this);
            if (obj == xu) {
                return xu;
            }
            AbstractC9172y73.d("p2p group_removed_blind rc=" + ((Number) obj).intValue());
        } else {
            AbstractC9172y73.d("p2p group_left_alone other=1");
        }
        return UG2.a;
    }
}
