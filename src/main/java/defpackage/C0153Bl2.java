package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Bl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0153Bl2 extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int S;
    public int T;
    public /* synthetic */ C5592kl2 U;
    public /* synthetic */ long V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC0035Ai0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0153Bl2(Context context, HH0 hh0, InterfaceC4174fU interfaceC4174fU, int i) {
        super(3, interfaceC4174fU);
        this.S = i;
        this.W = context;
        this.X = (InterfaceC0035Ai0) hh0;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C5592kl2 c5592kl2 = (C5592kl2) obj;
        Number number = (Number) obj2;
        switch (this.S) {
            case 0:
                long jLongValue = number.longValue();
                C0465El2 c0465El2 = (C0465El2) this.X;
                C0153Bl2 c0153Bl2 = new C0153Bl2(this.W, c0465El2, (InterfaceC4174fU) obj3, 0);
                c0153Bl2.U = c5592kl2;
                c0153Bl2.V = jLongValue;
                return c0153Bl2.u(UG2.a);
            default:
                long jLongValue2 = number.longValue();
                C0465El2 c0465El3 = (C0465El2) this.X;
                C0153Bl2 c0153Bl3 = new C0153Bl2(this.W, c0465El3, (InterfaceC4174fU) obj3, 1);
                c0153Bl3.U = c5592kl2;
                c0153Bl3.V = jLongValue2;
                return c0153Bl3.u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        switch (this.S) {
            case 0:
                XU xu = XU.O;
                int i = this.T;
                if (i == 0) {
                    Gg3.i(obj);
                    C5592kl2 c5592kl2 = this.U;
                    long j = this.V;
                    C3211bs1 c3211bs1F = C0673Gl2.a.f(this.W);
                    this.T = 1;
                    obj = AbstractC5030if3.h(c3211bs1F.k, new C1839Rr1(c3211bs1F, c5592kl2, this.X, j, null), this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
            default:
                XU xu2 = XU.O;
                int i2 = this.T;
                if (i2 == 0) {
                    Gg3.i(obj);
                    C5592kl2 c5592kl3 = this.U;
                    long j2 = this.V;
                    C3211bs1 c3211bs1F2 = C0673Gl2.a.f(this.W);
                    this.T = 1;
                    obj = AbstractC5030if3.h(c3211bs1F2.k, new C1839Rr1(c3211bs1F2, c5592kl3, this.X, j2, null), this);
                    if (obj == xu2) {
                        return xu2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
        }
    }
}
