package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class II2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public II2(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((II2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        II2 ii2 = new II2(interfaceC4174fU, this.V, this.U);
        ii2.T = obj;
        return ii2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        Throwable th;
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            InterfaceC6123mk1 interfaceC6123mk2 = this.V;
            try {
                S72 s72D = S72.g.d(this.U);
                this.T = interfaceC6123mk2;
                this.S = 1;
                Object objA = s72D.A(this);
                if (objA == xu) {
                    return xu;
                }
                interfaceC6123mk1 = interfaceC6123mk2;
                obj = objA;
            } catch (Throwable th2) {
                interfaceC6123mk1 = interfaceC6123mk2;
                th = th2;
                nu1 = new NU1(th);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = (InterfaceC6123mk1) this.T;
            try {
                Gg3.i(obj);
            } catch (Throwable th3) {
                th = th3;
                nu1 = new NU1(th);
            }
        }
        nu1 = (C4077f62) obj;
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        interfaceC6123mk1.setValue((C4077f62) nu1);
        return UG2.a;
    }
}
