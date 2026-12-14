package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: jZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5265jZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C3454cm1 U;
    public final /* synthetic */ InterfaceC2232Vl2 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ WU X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ C5398k30 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5265jZ0(C3454cm1 c3454cm1, InterfaceC6123mk1 interfaceC6123mk1, Context context, WU wu, String str, C5398k30 c5398k30, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3454cm1;
        this.V = interfaceC6123mk1;
        this.W = context;
        this.X = wu;
        this.Y = str;
        this.Z = c5398k30;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5265jZ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        WU wu = this.X;
        C5265jZ0 c5265jZ0 = new C5265jZ0(this.U, (InterfaceC6123mk1) this.V, this.W, wu, this.Y, this.Z, interfaceC4174fU);
        c5265jZ0.T = obj;
        return c5265jZ0;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        AbstractC2439Xl1 abstractC2439Xl1F;
        String str;
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        C3454cm1 c3454cm1 = this.U;
        boolean z = true;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            InterfaceC2232Vl2 interfaceC2232Vl2 = this.V;
            if (((String) interfaceC2232Vl2.getValue()) != null && c3454cm1.f() != null) {
                if (AbstractC2894ag3.b((String) interfaceC2232Vl2.getValue(), "mic")) {
                    AbstractC7065qG0.b.i(null);
                    if (z) {
                        abstractC2439Xl1F = c3454cm1.f();
                        if (abstractC2439Xl1F != null) {
                            str = abstractC2439Xl1F.V;
                        } else {
                            str = null;
                        }
                        if (AbstractC2894ag3.b(str, "key_setup")) {
                            C3639dU c3639dU = AbstractC7065qG0.a;
                            AbstractC7065qG0.d = null;
                        } else {
                            try {
                                U7.n(this.X, this.Y, c3454cm1, this.Z, "key_setup");
                                nu1 = ug2;
                            } catch (Throwable th) {
                                nu1 = new NU1(th);
                            }
                            OU1.a(nu1);
                        }
                    } else {
                        C3639dU c3639dU2 = AbstractC7065qG0.a;
                        AbstractC7065qG0.d = null;
                    }
                } else {
                    ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                    C4999iZ0 c4999iZ0 = new C4999iZ0(this.W, null);
                    this.T = wu;
                    this.S = 1;
                    obj = AbstractC5030if3.h(executorC8203uX, c4999iZ0, this);
                    if (obj == xu) {
                        return xu;
                    }
                }
            }
            return ug2;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        if (!((Boolean) obj).booleanValue()) {
            z = false;
        }
        AbstractC7065qG0.b.i(null);
        if (z) {
            C3639dU c3639dU3 = AbstractC7065qG0.a;
            AbstractC7065qG0.d = null;
        } else {
            abstractC2439Xl1F = c3454cm1.f();
            if (abstractC2439Xl1F != null) {
                str = abstractC2439Xl1F.V;
            } else {
                str = null;
            }
            if (AbstractC2894ag3.b(str, "key_setup")) {
                U7.n(this.X, this.Y, c3454cm1, this.Z, "key_setup");
                nu1 = ug2;
                OU1.a(nu1);
            } else {
                C3639dU c3639dU4 = AbstractC7065qG0.a;
                AbstractC7065qG0.d = null;
            }
        }
        return ug2;
    }
}
