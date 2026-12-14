package defpackage;

/* JADX INFO: renamed from: Vm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2235Vm1 extends AbstractC2902ai1 implements InterfaceC3047bF2, InterfaceC1611Pm1 {
    public InterfaceC1611Pm1 b0;
    public C1923Sm1 c0;
    public final String d0;

    public C2235Vm1(InterfaceC1611Pm1 interfaceC1611Pm1, C1923Sm1 c1923Sm1) {
        this.b0 = interfaceC1611Pm1;
        this.c0 = c1923Sm1 == null ? new C1923Sm1() : c1923Sm1;
        this.d0 = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // defpackage.AbstractC2902ai1
    public final void I0() {
        C1923Sm1 c1923Sm1 = this.c0;
        c1923Sm1.a = this;
        c1923Sm1.b = new QA0(this, 19);
        c1923Sm1.c = E0();
    }

    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
        C1923Sm1 c1923Sm1 = this.c0;
        if (c1923Sm1.a == this) {
            c1923Sm1.a = null;
        }
    }

    public final WU Q0() {
        C2235Vm1 c2235Vm1 = this.a0 ? (C2235Vm1) Wb3.b(this) : null;
        if (c2235Vm1 != null) {
            return c2235Vm1.Q0();
        }
        WU wu = this.c0.c;
        if (wu != null) {
            return wu;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // defpackage.InterfaceC1611Pm1
    public final Object R(long j, long j2, InterfaceC4174fU interfaceC4174fU) {
        C2027Tm1 c2027Tm1;
        long j3;
        long j4;
        C2235Vm1 c2235Vm1;
        long j5;
        long j6;
        long j7;
        if (interfaceC4174fU instanceof C2027Tm1) {
            c2027Tm1 = (C2027Tm1) interfaceC4174fU;
            int i = c2027Tm1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2027Tm1.W = i - Integer.MIN_VALUE;
            } else {
                c2027Tm1 = new C2027Tm1(this, interfaceC4174fU);
            }
        } else {
            c2027Tm1 = new C2027Tm1(this, interfaceC4174fU);
        }
        Object objR = c2027Tm1.U;
        XU xu = XU.O;
        int i2 = c2027Tm1.W;
        if (i2 != 0) {
            if (i2 == 1) {
                long j8 = c2027Tm1.T;
                long j9 = c2027Tm1.S;
                c2235Vm1 = c2027Tm1.R;
                Gg3.i(objR);
                j4 = j8;
                j3 = j9;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j7 = c2027Tm1.S;
                Gg3.i(objR);
            }
            j6 = ((C5475kK2) objR).a;
            j5 = j7;
            return new C5475kK2(C5475kK2.e(j5, j6));
        }
        Gg3.i(objR);
        InterfaceC1611Pm1 interfaceC1611Pm1 = this.b0;
        c2027Tm1.R = this;
        j3 = j;
        c2027Tm1.S = j3;
        j4 = j2;
        c2027Tm1.T = j4;
        c2027Tm1.W = 1;
        objR = interfaceC1611Pm1.R(j, j2, c2027Tm1);
        if (objR == xu) {
            return xu;
        }
        c2235Vm1 = this;
        long j10 = ((C5475kK2) objR).a;
        boolean z = c2235Vm1.a0;
        C2235Vm1 c2235Vm2 = (z && z) ? (C2235Vm1) Wb3.b(c2235Vm1) : null;
        if (c2235Vm2 != null) {
            long jE = C5475kK2.e(j3, j10);
            long jD = C5475kK2.d(j4, j10);
            c2027Tm1.R = null;
            c2027Tm1.S = j10;
            c2027Tm1.W = 2;
            objR = c2235Vm2.R(jE, jD, c2027Tm1);
            if (objR == xu) {
                return xu;
            }
            j7 = j10;
            j6 = ((C5475kK2) objR).a;
            j5 = j7;
        } else {
            j5 = j10;
            j6 = 0;
        }
        return new C5475kK2(C5475kK2.e(j5, j6));
    }

    @Override // defpackage.InterfaceC1611Pm1
    public final long S(int i, long j, long j2) {
        long jS = this.b0.S(i, j, j2);
        boolean z = this.a0;
        C2235Vm1 c2235Vm1 = null;
        if (z && z) {
            c2235Vm1 = (C2235Vm1) Wb3.b(this);
        }
        C2235Vm1 c2235Vm2 = c2235Vm1;
        return C1935Sp1.i(jS, c2235Vm2 != null ? c2235Vm2.S(i, C1935Sp1.i(j, jS), C1935Sp1.h(j2, jS)) : 0L);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC1611Pm1
    public final Object a0(long j, InterfaceC4174fU interfaceC4174fU) {
        C2131Um1 c2131Um1;
        long j2;
        C2235Vm1 c2235Vm1;
        long j3;
        if (interfaceC4174fU instanceof C2131Um1) {
            c2131Um1 = (C2131Um1) interfaceC4174fU;
            int i = c2131Um1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2131Um1.V = i - Integer.MIN_VALUE;
            } else {
                c2131Um1 = new C2131Um1(this, interfaceC4174fU);
            }
        } else {
            c2131Um1 = new C2131Um1(this, interfaceC4174fU);
        }
        Object objA0 = c2131Um1.T;
        XU xu = XU.O;
        int i2 = c2131Um1.V;
        if (i2 != 0) {
            if (i2 == 1) {
                j = c2131Um1.S;
                c2235Vm1 = c2131Um1.R;
                Gg3.i(objA0);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j3 = c2131Um1.S;
                Gg3.i(objA0);
            }
            return new C5475kK2(C5475kK2.e(j3, ((C5475kK2) objA0).a));
        }
        Gg3.i(objA0);
        boolean z = this.a0;
        C2235Vm1 c2235Vm2 = (z && z) ? (C2235Vm1) Wb3.b(this) : null;
        if (c2235Vm2 != null) {
            c2131Um1.R = this;
            c2131Um1.S = j;
            c2131Um1.V = 1;
            objA0 = c2235Vm2.a0(j, c2131Um1);
            if (objA0 == xu) {
                return xu;
            }
            c2235Vm1 = this;
        } else {
            j2 = 0;
            c2235Vm1 = this;
        }
        long j4 = j;
        j3 = j2;
        InterfaceC1611Pm1 interfaceC1611Pm1 = c2235Vm1.b0;
        long jD = C5475kK2.d(j4, j3);
        c2131Um1.R = null;
        c2131Um1.S = j3;
        c2131Um1.V = 2;
        objA0 = interfaceC1611Pm1.a0(jD, c2131Um1);
        if (objA0 == xu) {
            return xu;
        }
        return new C5475kK2(C5475kK2.e(j3, ((C5475kK2) objA0).a));
        j2 = ((C5475kK2) objA0).a;
        long j5 = j;
        j3 = j2;
        InterfaceC1611Pm1 interfaceC1611Pm2 = c2235Vm1.b0;
        long jD2 = C5475kK2.d(j5, j3);
        c2131Um1.R = null;
        c2131Um1.S = j3;
        c2131Um1.V = 2;
        objA0 = interfaceC1611Pm2.a0(jD2, c2131Um1);
        if (objA0 == xu) {
            return xu;
        }
        return new C5475kK2(C5475kK2.e(j3, ((C5475kK2) objA0).a));
    }

    @Override // defpackage.InterfaceC3047bF2
    public final Object s() {
        return this.d0;
    }

    @Override // defpackage.InterfaceC1611Pm1
    public final long s0(int i, long j) {
        boolean z = this.a0;
        C2235Vm1 c2235Vm1 = null;
        if (z && z) {
            c2235Vm1 = (C2235Vm1) Wb3.b(this);
        }
        long jS0 = c2235Vm1 != null ? c2235Vm1.s0(i, j) : 0L;
        return C1935Sp1.i(jS0, this.b0.s0(i, C1935Sp1.h(j, jS0)));
    }
}
