package defpackage;

/* JADX INFO: renamed from: dJ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3597dJ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC0460Ek1 S;
    public int T;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3597dJ1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3597dJ1(2, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        long j;
        long jCurrentTimeMillis;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        Throwable th;
        boolean z;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        XU xu = XU.O;
        int i = this.T;
        try {
            if (i == 0 || i == 1) {
                Gg3.i(obj);
                do {
                    synchronized (C7345rJ1.e) {
                        j = C7345rJ1.j;
                    }
                    jCurrentTimeMillis = j - System.currentTimeMillis();
                    if (jCurrentTimeMillis > 0) {
                        this.T = 1;
                    } else {
                        C0772Hk1 c0772Hk1 = C7345rJ1.d;
                        this.S = c0772Hk1;
                        this.T = 2;
                        Object objD = c0772Hk1.d(this, null);
                        interfaceC0460Ek1 = c0772Hk1;
                        if (objD == xu) {
                            return xu;
                        }
                    }
                } while (R03.b(jCurrentTimeMillis, this) != xu);
                return xu;
            }
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC0460Ek2 = this.S;
                try {
                    Gg3.i(obj);
                    interfaceC0460Ek3 = interfaceC0460Ek2;
                    interfaceC0460Ek1 = interfaceC0460Ek3;
                    ((C0772Hk1) interfaceC0460Ek1).f(null);
                    return UG2.a;
                } catch (Throwable th2) {
                    th = th2;
                    ((C0772Hk1) interfaceC0460Ek2).f(null);
                    throw th;
                }
            }
            InterfaceC0460Ek1 interfaceC0460Ek4 = this.S;
            Gg3.i(obj);
            interfaceC0460Ek1 = interfaceC0460Ek4;
            synchronized (C7345rJ1.e) {
                z = C7345rJ1.f != null && C7345rJ1.h == null && System.currentTimeMillis() >= C7345rJ1.j;
            }
            if (z) {
                C7345rJ1 c7345rJ1 = C7345rJ1.a;
                AbstractC4621h80 abstractC4621h80B = C7345rJ1.b();
                C1303Mn1 c1303Mn1 = C1303Mn1.P;
                abstractC4621h80B.getClass();
                PU puB = AbstractC1743Qt1.b(abstractC4621h80B, c1303Mn1);
                C3329cJ1 c3329cJ1 = new C3329cJ1(2, null);
                this.S = interfaceC0460Ek1;
                this.T = 3;
                if (AbstractC5030if3.h(puB, c3329cJ1, this) == xu) {
                    return xu;
                }
                interfaceC0460Ek3 = interfaceC0460Ek1;
                interfaceC0460Ek1 = interfaceC0460Ek3;
            }
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return UG2.a;
        } catch (Throwable th3) {
            interfaceC0460Ek2 = interfaceC0460Ek1;
            th = th3;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }
}
