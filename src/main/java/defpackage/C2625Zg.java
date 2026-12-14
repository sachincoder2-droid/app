package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Zg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2625Zg extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2625Zg(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2625Zg) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2625Zg c2625Zg = new C2625Zg(interfaceC4174fU, this.V, this.U);
        c2625Zg.T = obj;
        return c2625Zg;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.S;
        Context context = this.U;
        try {
            if (i != 0) {
                if (i == 1) {
                    Gg3.i(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC6123mk1 = (InterfaceC6123mk1) this.T;
                    Gg3.i(obj);
                }
                interfaceC6123mk1.setValue((Long) obj);
                return UG2.a;
            }
            Gg3.i(obj);
            C5109iz c5109iz = new C5109iz(context);
            this.S = 1;
            AX ax = AbstractC5651l00.a;
            obj = AbstractC5030if3.h(AbstractC8996xU0.a, new C2073Ty(c5109iz, null), this);
            if (obj == xu) {
                return xu;
            }
            nu1 = (byte[]) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C2521Yg c2521Yg = new C2521Yg(context, (byte[]) nu1, null);
        InterfaceC6123mk1 interfaceC6123mk2 = this.V;
        this.T = interfaceC6123mk2;
        this.S = 2;
        Object objH = AbstractC5030if3.h(executorC8203uX, c2521Yg, this);
        if (objH == xu) {
            return xu;
        }
        interfaceC6123mk1 = interfaceC6123mk2;
        obj = objH;
        interfaceC6123mk1.setValue((Long) obj);
        return UG2.a;
    }
}
