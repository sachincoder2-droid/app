package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: qT2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7119qT2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ ET2 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7119qT2(ET2 et2, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = et2;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7119qT2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7119qT2 c7119qT2 = new C7119qT2(this.T, this.U, interfaceC4174fU);
        c7119qT2.S = obj;
        return c7119qT2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        ET2 et2 = this.T;
        String str = this.U;
        try {
            if (AbstractC6652oi3.g(et2.a)) {
                List list = C8451vS.a;
                ArrayList arrayListA = AbstractC6652oi3.a(et2.a);
                nu1 = C8451vS.h(str, arrayListA);
                if (nu1 == null) {
                    ArrayList arrayListK = C8451vS.k(str);
                    if (arrayListK.size() >= 2 && C8451vS.a.contains(AbstractC6552oM.R(arrayListK))) {
                        nu1 = C8451vS.h(AbstractC6552oM.Q(AbstractC6552oM.E(arrayListK), " ", null, null, null, 62), arrayListA);
                    }
                }
                if (nu1 instanceof NU1) {
                    return null;
                }
                return nu1;
            }
            nu1 = null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
