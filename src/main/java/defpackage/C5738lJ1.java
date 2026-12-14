package defpackage;

/* JADX INFO: renamed from: lJ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5738lJ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC0460Ek1 S;
    public Object T;
    public String U;
    public InterfaceC0035Ai0 V;
    public int W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y = "pack replaced";
    public final /* synthetic */ InterfaceC0035Ai0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5738lJ1(String str, C1591Ph1 c1591Ph1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = str;
        this.Z = c1591Ph1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5738lJ1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5738lJ1(this.X, (C1591Ph1) this.Z, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        String str;
        String str2;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        Throwable th;
        PU puB;
        C5470kJ1 c5470kJ1;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        XU xu = XU.O;
        int i = this.W;
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        interfaceC0035Ai0 = (InterfaceC0035Ai0) this.T;
                        InterfaceC0460Ek1 interfaceC0460Ek4 = this.S;
                        try {
                            Gg3.i(obj);
                            interfaceC0460Ek1 = interfaceC0460Ek4;
                            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                            C1303Mn1 c1303Mn1 = C1303Mn1.P;
                            executorC8203uX.getClass();
                            puB = AbstractC1743Qt1.b(executorC8203uX, c1303Mn1);
                            c5470kJ1 = new C5470kJ1(interfaceC0035Ai0, null);
                            this.S = interfaceC0460Ek1;
                            this.T = null;
                            this.W = 3;
                            if (AbstractC5030if3.h(puB, c5470kJ1, this) == xu) {
                                return xu;
                            }
                            interfaceC0460Ek3 = interfaceC0460Ek1;
                        } catch (Throwable th2) {
                            th = th2;
                            interfaceC0460Ek2 = interfaceC0460Ek4;
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC0460Ek2 = this.S;
                        try {
                            Gg3.i(obj);
                            interfaceC0460Ek3 = interfaceC0460Ek2;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    ((C0772Hk1) interfaceC0460Ek2).f(null);
                    throw th;
                }
                interfaceC0035Ai0 = this.V;
                str2 = this.U;
                str = (String) this.T;
                InterfaceC0460Ek1 interfaceC0460Ek5 = this.S;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek5;
                ((C0772Hk1) interfaceC0460Ek3).f(null);
                return UG2.a;
            }
            Gg3.i(obj);
            C0772Hk1 c0772Hk1 = C7345rJ1.d;
            this.S = c0772Hk1;
            str = this.X;
            this.T = str;
            String str3 = this.Y;
            this.U = str3;
            InterfaceC0035Ai0 interfaceC0035Ai1 = this.Z;
            this.V = interfaceC0035Ai1;
            this.W = 1;
            if (c0772Hk1.d(this, null) == xu) {
                return xu;
            }
            str2 = str3;
            interfaceC0035Ai0 = interfaceC0035Ai1;
            interfaceC0460Ek1 = c0772Hk1;
            C7345rJ1 c7345rJ1 = C7345rJ1.a;
            AbstractC4621h80 abstractC4621h80B = C7345rJ1.b();
            C1303Mn1 c1303Mn2 = C1303Mn1.P;
            abstractC4621h80B.getClass();
            PU puB2 = AbstractC1743Qt1.b(abstractC4621h80B, c1303Mn2);
            C5202jJ1 c5202jJ1 = new C5202jJ1(str, str2, null);
            this.S = interfaceC0460Ek1;
            this.T = interfaceC0035Ai0;
            this.U = null;
            this.V = null;
            this.W = 2;
            interfaceC0460Ek1 = interfaceC0460Ek1;
            if (AbstractC5030if3.h(puB2, c5202jJ1, this) == xu) {
                return xu;
            }
            ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
            C1303Mn1 c1303Mn3 = C1303Mn1.P;
            executorC8203uX2.getClass();
            puB = AbstractC1743Qt1.b(executorC8203uX2, c1303Mn3);
            c5470kJ1 = new C5470kJ1(interfaceC0035Ai0, null);
            this.S = interfaceC0460Ek1;
            this.T = null;
            this.W = 3;
            if (AbstractC5030if3.h(puB, c5470kJ1, this) == xu) {
                return xu;
            }
            interfaceC0460Ek3 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek3).f(null);
            return UG2.a;
        } catch (Throwable th4) {
            interfaceC0460Ek2 = interfaceC0460Ek1;
            th = th4;
        }
    }
}
