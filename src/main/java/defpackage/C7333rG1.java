package defpackage;

import android.os.SystemClock;

/* JADX INFO: renamed from: rG1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7333rG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5730lH1 S;
    public final /* synthetic */ XF1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7333rG1(C5730lH1 c5730lH1, XF1 xf1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5730lH1;
        this.T = xf1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7333rG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7333rG1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.S.U = false;
        boolean z = this.S.C;
        UG2 ug2 = UG2.a;
        if (!z) {
            return ug2;
        }
        XF1 xf1 = this.T;
        if (xf1 instanceof VF1) {
            C5730lH1 c5730lH1 = this.S;
            c5730lH1.Q = ((VF1) xf1).a;
            c5730lH1.R = AbstractC9316yf3.c(((VF1) this.T).b - 600000, 60000L) + SystemClock.elapsedRealtime();
            XI1 xi1 = ((VF1) this.T).c;
            if (xi1 != null) {
                C5730lH1 c5730lH2 = this.S;
                c5730lH2.M(C5998mH1.a((C5998mH1) c5730lH2.d.getValue(), xi1, null, null, null, null, 30), false);
            }
            C5730lH1 c5730lH3 = this.S;
            if (c5730lH3.E == null) {
                c5730lH3.B(((VF1) this.T).a);
            }
        } else if (xf1 instanceof UF1) {
            C5730lH1 c5730lH4 = this.S;
            String str = "session refused " + ((UF1) xf1).a;
            c5730lH4.getClass();
            C5730lH1.S(str);
            C2544Yl2 c2544Yl2 = this.S.b;
            HF1 hf1 = new HF1(9, 2, 0L, ((UF1) this.T).a);
            c2544Yl2.getClass();
            c2544Yl2.j(null, hf1);
        } else if (xf1 instanceof WF1) {
            C5730lH1 c5730lH5 = this.S;
            String str2 = "session unreachable " + ((WF1) xf1).a;
            c5730lH5.getClass();
            C5730lH1.S(str2);
            this.S.G();
        }
        return ug2;
    }
}
