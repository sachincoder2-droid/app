package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Rd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1783Rd1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1783Rd1(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1783Rd1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1783Rd1 c1783Rd1 = new C1783Rd1(interfaceC4174fU, this.V, this.W, this.U);
        c1783Rd1.T = obj;
        return c1783Rd1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C2203Ve1 c2203Ve1E = C2203Ve1.o.e(this.U);
                this.S = 1;
                obj = AbstractC5030if3.h(AbstractC5651l00.b, new C1267Me1(c2203Ve1E, null), this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (EnumC1263Md1) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (((EnumC1263Md1) (nu1 instanceof NU1 ? null : nu1)) == EnumC1263Md1.FETCH) {
            this.V.setValue(Boolean.TRUE);
        } else {
            InterfaceC6123mk1 interfaceC6123mk1 = this.W;
            interfaceC6123mk1.setValue(Integer.valueOf(((Number) interfaceC6123mk1.getValue()).intValue() + 1));
        }
        return UG2.a;
    }
}
