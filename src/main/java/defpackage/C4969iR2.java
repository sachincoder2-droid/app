package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: iR2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4969iR2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5503kR2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4969iR2(C5503kR2 c5503kR2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5503kR2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4969iR2 c4969iR2 = (C4969iR2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4969iR2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4969iR2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        SD0 sd0;
        Gg3.i(obj);
        C5503kR2 c5503kR2 = this.S;
        ArrayList arrayListA = c5503kR2.d.a(System.currentTimeMillis());
        if (!arrayListA.isEmpty()) {
            Iterator it = arrayListA.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (((ZQ2) it.next()).b == YQ2.SCREEN_TEXT) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (z && ((sd0 = c5503kR2.e) == null || !sd0.c())) {
            SD0 sd1 = c5503kR2.e;
            if (sd1 != null) {
                sd1.g(null);
            }
            c5503kR2.e = AbstractC5030if3.f(c5503kR2.b, AbstractC5651l00.b, 0, new C5235jR2(c5503kR2, null), 2);
        }
        if (!z) {
            SD0 sd2 = c5503kR2.e;
            if (sd2 != null) {
                sd2.g(null);
            }
            c5503kR2.e = null;
        }
        return UG2.a;
    }
}
