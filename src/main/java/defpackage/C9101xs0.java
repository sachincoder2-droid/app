package defpackage;

/* JADX INFO: renamed from: xs0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9101xs0 extends AbstractC2902ai1 implements CJ1 {
    public C1703Qj1 b0;
    public C7493rs0 c0;

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object Q0(C9101xs0 c9101xs0, InterfaceC4174fU interfaceC4174fU) {
        C8029ts0 c8029ts0;
        C7493rs0 c7493rs0;
        c9101xs0.getClass();
        if (interfaceC4174fU instanceof C8029ts0) {
            c8029ts0 = (C8029ts0) interfaceC4174fU;
            int i = c8029ts0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8029ts0.V = i - Integer.MIN_VALUE;
            } else {
                c8029ts0 = new C8029ts0(c9101xs0, interfaceC4174fU);
            }
        } else {
            c8029ts0 = new C8029ts0(c9101xs0, interfaceC4174fU);
        }
        Object obj = c8029ts0.T;
        XU xu = XU.O;
        int i2 = c8029ts0.V;
        if (i2 == 0) {
            Gg3.i(obj);
            if (c9101xs0.c0 == null) {
                c7493rs0 = new C7493rs0();
                C1703Qj1 c1703Qj1 = c9101xs0.b0;
                c8029ts0.R = c9101xs0;
                c8029ts0.S = c7493rs0;
                c8029ts0.V = 1;
                if (c1703Qj1.a(c7493rs0, c8029ts0) == xu) {
                    return xu;
                }
            }
            return UG2.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C7493rs0 c7493rs1 = c8029ts0.S;
        C9101xs0 c9101xs1 = c8029ts0.R;
        Gg3.i(obj);
        c7493rs0 = c7493rs1;
        c9101xs0 = c9101xs1;
        c9101xs0.c0 = c7493rs0;
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object R0(C9101xs0 c9101xs0, InterfaceC4174fU interfaceC4174fU) {
        C8297us0 c8297us0;
        c9101xs0.getClass();
        if (interfaceC4174fU instanceof C8297us0) {
            c8297us0 = (C8297us0) interfaceC4174fU;
            int i = c8297us0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8297us0.U = i - Integer.MIN_VALUE;
            } else {
                c8297us0 = new C8297us0(c9101xs0, interfaceC4174fU);
            }
        } else {
            c8297us0 = new C8297us0(c9101xs0, interfaceC4174fU);
        }
        Object obj = c8297us0.S;
        XU xu = XU.O;
        int i2 = c8297us0.U;
        if (i2 == 0) {
            Gg3.i(obj);
            C7493rs0 c7493rs0 = c9101xs0.c0;
            if (c7493rs0 != null) {
                C7761ss0 c7761ss0 = new C7761ss0(c7493rs0);
                C1703Qj1 c1703Qj1 = c9101xs0.b0;
                c8297us0.R = c9101xs0;
                c8297us0.U = 1;
                if (c1703Qj1.a(c7761ss0, c8297us0) == xu) {
                    return xu;
                }
            }
            return UG2.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c9101xs0 = c8297us0.R;
        Gg3.i(obj);
        c9101xs0.c0 = null;
        return UG2.a;
    }

    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
        S0();
    }

    @Override // defpackage.CJ1
    public final void L(C7613sJ1 c7613sJ1, EnumC7881tJ1 enumC7881tJ1, long j) {
        if (enumC7881tJ1 == EnumC7881tJ1.P) {
            int i = c7613sJ1.d;
            if (AbstractC7693sc3.d(i, 4)) {
                AbstractC5030if3.f(E0(), null, 0, new C8565vs0(this, null), 3);
            } else if (AbstractC7693sc3.d(i, 5)) {
                AbstractC5030if3.f(E0(), null, 0, new C8833ws0(this, null), 3);
            }
        }
    }

    public final void S0() {
        C7493rs0 c7493rs0 = this.c0;
        if (c7493rs0 != null) {
            this.b0.b(new C7761ss0(c7493rs0));
            this.c0 = null;
        }
    }

    @Override // defpackage.CJ1
    public final void m0() {
        S0();
    }
}
