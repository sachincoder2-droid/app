package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class TK extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ ML S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TK(ML ml, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = ml;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((TK) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new TK(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        String strI = QK.a.i();
        if (QK.d() || (!AbstractC8011tn2.o(QK.d))) {
            return AbstractC0094Ax.r("success", "message", strI, true);
        }
        ArrayList arrayListT = this.S.e.t();
        if (arrayListT.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", strI, true);
        }
        StringBuilder sb = new StringBuilder("Abhi koi coding kaam chal nahi raha, par adhura pada hai:\n");
        for (C4142fM c4142fM : AbstractC6552oM.l0(arrayListT, 4)) {
            sb.append("- '");
            sb.append(c4142fM.a.b);
            sb.append("' - ");
            sb.append(c4142fM.a());
            sb.append(" step ho chuke the");
            sb.append(c4142fM.c ? " (beech me band ho gaya tha)" : " (tumne rok diya tha)");
            PE1 pe1D = c4142fM.b.d();
            if (pe1D != null) {
                sb.append(", agla: ");
                sb.append(AbstractC5868ln2.p0(90, pe1D.b));
            }
            sb.append('\n');
        }
        sb.append("User bole to `resume_coding` chala do - kaam wahin se aage badhega, shuru se nahi.");
        return AbstractC0094Ax.r("success", "message", sb.toString(), true);
    }
}
