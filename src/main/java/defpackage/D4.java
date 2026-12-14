package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class D4 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3724dn T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D4(C3724dn c3724dn, InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context) {
        super(2, interfaceC4174fU);
        this.T = c3724dn;
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((D4) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1 = this.W;
        InterfaceC6123mk1 interfaceC6123mk2 = this.X;
        return new D4(this.T, interfaceC4174fU, this.V, interfaceC6123mk1, interfaceC6123mk2, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        Object objC;
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.V;
        Context context = this.U;
        C3724dn c3724dn = this.T;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
                objC = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            this.W.setValue(null);
            InterfaceC6123mk1 interfaceC6123mk2 = this.X;
            interfaceC6123mk2.setValue(Integer.valueOf(((Number) interfaceC6123mk2.getValue()).intValue() + 1));
            return UG2.a;
        }
        Gg3.i(obj);
        C7205qn c7205qn = C7205qn.a;
        String str = c3724dn.a;
        C4 c4 = new C4(context, c3724dn, interfaceC6123mk1, null, 0);
        this.S = 1;
        objC = c7205qn.c(str, c4, this);
        if (objC == xu) {
            return xu;
        }
        InterfaceC9080xn interfaceC9080xn = (InterfaceC9080xn) objC;
        if (interfaceC9080xn != null) {
            interfaceC6123mk1.setValue(interfaceC9080xn);
            if (interfaceC9080xn instanceof C8276un) {
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                B4 b4 = new B4(c3724dn, null, context);
                this.S = 2;
                if (AbstractC5030if3.h(executorC8203uX, b4, this) == xu) {
                    return xu;
                }
            }
        }
        this.W.setValue(null);
        InterfaceC6123mk1 interfaceC6123mk3 = this.X;
        interfaceC6123mk3.setValue(Integer.valueOf(((Number) interfaceC6123mk3.getValue()).intValue() + 1));
        return UG2.a;
    }
}
