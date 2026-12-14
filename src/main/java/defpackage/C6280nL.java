package defpackage;

import java.util.List;

/* JADX INFO: renamed from: nL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6280nL extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ ML S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6280nL(ML ml, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = ml;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6280nL) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6280nL(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        ML ml = this.S;
        List listK = ml.e.k();
        return listK.isEmpty() ? AbstractC0094Ax.r("success", "message", "Abhi tak koi project nahi banaya.", true) : AbstractC0094Ax.r("success", "message", "Projects:\n".concat(AbstractC6552oM.Q(listK, "\n", null, null, new C6012mL(ml, 0), 30)), true);
    }
}
