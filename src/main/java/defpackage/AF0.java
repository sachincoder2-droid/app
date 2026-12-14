package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class AF0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Object S;
    public CG2 T;
    public int U;
    public final /* synthetic */ C7328rF0 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ String X;
    public final /* synthetic */ InterfaceC2232Vl2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AF0(C7328rF0 c7328rF0, Context context, String str, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c7328rF0;
        this.W = context;
        this.X = str;
        this.Y = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((AF0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new AF0(this.V, this.W, this.X, (InterfaceC6123mk1) this.Y, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b7  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String strC;
        C5989mF0 c5989mF0;
        CG2 cg2;
        Object objH;
        CG2 cg3;
        XU xu = XU.O;
        int i = this.U;
        UG2 ug2 = UG2.a;
        InterfaceC2232Vl2 interfaceC2232Vl2 = this.Y;
        String str = this.X;
        Context context = this.W;
        C7328rF0 c7328rF0 = this.V;
        if (i == 0) {
            Gg3.i(obj);
            c7328rF0.d.setValue(null);
            strC = c7328rF0.c();
            if (AbstractC8011tn2.o(strC)) {
                c7328rF0.e(false);
                return ug2;
            }
            S72.g.getClass();
            if (C3809e62.b(strC) != null) {
                c7328rF0.e(false);
                this.U = 1;
                if (R03.b(1500L, this) == xu) {
                    return xu;
                }
                C3639dU c3639dU = AbstractC1698Qi0.a;
                AbstractC1698Qi0.b(context, "KEYGUIDE check outcome=wrong_text from=" + str);
                ((InterfaceC0139Bi0) interfaceC2232Vl2.getValue()).k(EnumC5721lF0.WRONG_TEXT);
                return ug2;
            }
            c7328rF0.e(true);
            this.S = strC;
            this.U = 2;
            if (R03.b(500L, this) == xu) {
                return xu;
            }
            c5989mF0 = C5989mF0.a;
            cg2 = new CG2(context);
            this.S = c5989mF0;
            this.T = cg2;
            this.U = 3;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C0954Je(strC, null), this);
            if (objH == xu) {
                return xu;
            }
            cg3 = cg2;
        } else {
            if (i == 1) {
                Gg3.i(obj);
                C3639dU c3639dU2 = AbstractC1698Qi0.a;
                AbstractC1698Qi0.b(context, "KEYGUIDE check outcome=wrong_text from=" + str);
                ((InterfaceC0139Bi0) interfaceC2232Vl2.getValue()).k(EnumC5721lF0.WRONG_TEXT);
                return ug2;
            }
            if (i == 2) {
                strC = (String) this.S;
                Gg3.i(obj);
                c5989mF0 = C5989mF0.a;
                cg2 = new CG2(context);
                this.S = c5989mF0;
                this.T = cg2;
                this.U = 3;
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new C0954Je(strC, null), this);
                if (objH == xu) {
                    return xu;
                }
                cg3 = cg2;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cg3 = this.T;
                C5989mF0 c5989mF1 = (C5989mF0) this.S;
                Gg3.i(obj);
                c5989mF0 = c5989mF1;
                objH = obj;
            }
        }
        c5989mF0.getClass();
        C5453kF0 c5453kF0A = C5989mF0.a(cg3, (InterfaceC0850Ie) objH);
        c7328rF0.d.setValue(c5453kF0A);
        c7328rF0.e(false);
        C3639dU c3639dU3 = AbstractC1698Qi0.a;
        EnumC5721lF0 enumC5721lF0 = c5453kF0A.a;
        AbstractC1698Qi0.b(context, "KEYGUIDE check outcome=" + enumC5721lF0.O + " from=" + str);
        ((InterfaceC0139Bi0) interfaceC2232Vl2.getValue()).k(enumC5721lF0);
        return ug2;
    }
}
