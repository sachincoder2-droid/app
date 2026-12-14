package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class TP2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ UP2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TP2(UP2 up2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = up2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((TP2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        TP2 tp2 = new TP2(this.U, interfaceC4174fU);
        tp2.T = obj;
        return tp2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        String str;
        String str2;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                S72 s72D = S72.g.d(this.U.a);
                this.S = 1;
                obj = AbstractC7301r83.d(s72D.f, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (C4205fb1) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        C4205fb1 c4205fb1 = (C4205fb1) nu1;
        EnumC4104fC1 enumC4104fC1 = (EnumC4104fC1) MayaForegroundService.n7.O.getValue();
        UB1 ub1A = AbstractC4640hC1.a(enumC4104fC1);
        String string = (c4205fb1 == null || (str2 = c4205fb1.H) == null) ? null : AbstractC5868ln2.s0(str2).toString();
        if (string == null) {
            string = "";
        }
        String string2 = (c4205fb1 == null || (str = c4205fb1.h) == null) ? null : AbstractC5868ln2.s0(str).toString();
        String str3 = string2 != null ? string2 : "";
        boolean zB = AbstractC2894ag3.b(c4205fb1 != null ? c4205fb1.j : null, "female");
        if (string.length() == 0 || string.equalsIgnoreCase("maya")) {
            string = ub1A.b;
        }
        return new C0796Hq1(str3, string, zB, AbstractC4640hC1.b(enumC4104fC1));
    }
}
