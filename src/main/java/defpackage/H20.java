package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class H20 extends AbstractC5260jY implements CJ1, InterfaceC9247yQ {
    public EnumC1855Rv1 d0;
    public InterfaceC0139Bi0 e0;
    public boolean f0;
    public C1703Qj1 g0;
    public InterfaceC8659wD h0;
    public J20 i0;
    public boolean j0;
    public C3738dq2 k0;

    public H20(InterfaceC0139Bi0 interfaceC0139Bi0, boolean z, C1703Qj1 c1703Qj1, EnumC1855Rv1 enumC1855Rv1) {
        this.d0 = enumC1855Rv1;
        this.e0 = interfaceC0139Bi0;
        this.f0 = z;
        this.g0 = c1703Qj1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object T0(H20 h20, InterfaceC4174fU interfaceC4174fU) {
        C20 c20;
        h20.getClass();
        if (interfaceC4174fU instanceof C20) {
            c20 = (C20) interfaceC4174fU;
            int i = c20.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20.U = i - Integer.MIN_VALUE;
            } else {
                c20 = new C20(h20, interfaceC4174fU);
            }
        } else {
            c20 = new C20(h20, interfaceC4174fU);
        }
        Object obj = c20.S;
        XU xu = XU.O;
        int i2 = c20.U;
        if (i2 == 0) {
            Gg3.i(obj);
            J20 j20 = h20.i0;
            if (j20 != null) {
                C1703Qj1 c1703Qj1 = h20.g0;
                if (c1703Qj1 != null) {
                    I20 i20 = new I20(j20);
                    c20.R = h20;
                    c20.U = 1;
                    if (c1703Qj1.a(i20, c20) == xu) {
                        return xu;
                    }
                }
            }
            h20.Z0(0L);
            return UG2.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        h20 = c20.R;
        Gg3.i(obj);
        h20.i0 = null;
        h20.Z0(0L);
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object U0(H20 h20, C5661l20 c5661l20, InterfaceC4174fU interfaceC4174fU) {
        D20 d20;
        C1703Qj1 c1703Qj1;
        J20 j20;
        H20 h21;
        J20 j21;
        h20.getClass();
        if (interfaceC4174fU instanceof D20) {
            d20 = (D20) interfaceC4174fU;
            int i = d20.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                d20.W = i - Integer.MIN_VALUE;
            } else {
                d20 = new D20(h20, interfaceC4174fU);
            }
        } else {
            d20 = new D20(h20, interfaceC4174fU);
        }
        Object obj = d20.U;
        XU xu = XU.O;
        int i2 = d20.W;
        if (i2 != 0) {
            if (i2 == 1) {
                c5661l20 = d20.S;
                h20 = d20.R;
                Gg3.i(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j21 = d20.T;
                c5661l20 = d20.S;
                h21 = d20.R;
                Gg3.i(obj);
            }
            j20 = j21;
            h20 = h21;
            h20.i0 = j20;
            h20.Y0(c5661l20.a);
            return UG2.a;
        }
        Gg3.i(obj);
        J20 j22 = h20.i0;
        if (j22 != null && (c1703Qj1 = h20.g0) != null) {
            I20 i20 = new I20(j22);
            d20.R = h20;
            d20.S = c5661l20;
            d20.W = 1;
            if (c1703Qj1.a(i20, d20) == xu) {
                return xu;
            }
        }
        j20 = new J20();
        C1703Qj1 c1703Qj2 = h20.g0;
        if (c1703Qj2 != null) {
            d20.R = h20;
            d20.S = c5661l20;
            d20.T = j20;
            d20.W = 2;
            if (c1703Qj2.a(j20, d20) == xu) {
                return xu;
            }
            h21 = h20;
            j21 = j20;
            j20 = j21;
            h20 = h21;
        }
        h20.i0 = j20;
        h20.Y0(c5661l20.a);
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object V0(H20 h20, C5929m20 c5929m20, InterfaceC4174fU interfaceC4174fU) {
        E20 e20;
        h20.getClass();
        if (interfaceC4174fU instanceof E20) {
            e20 = (E20) interfaceC4174fU;
            int i = e20.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                e20.V = i - Integer.MIN_VALUE;
            } else {
                e20 = new E20(h20, interfaceC4174fU);
            }
        } else {
            e20 = new E20(h20, interfaceC4174fU);
        }
        Object obj = e20.T;
        XU xu = XU.O;
        int i2 = e20.V;
        if (i2 == 0) {
            Gg3.i(obj);
            J20 j20 = h20.i0;
            if (j20 != null) {
                C1703Qj1 c1703Qj1 = h20.g0;
                if (c1703Qj1 != null) {
                    K20 k20 = new K20(j20);
                    e20.R = h20;
                    e20.S = c5929m20;
                    e20.V = 1;
                    if (c1703Qj1.a(k20, e20) == xu) {
                        return xu;
                    }
                }
            }
            h20.Z0(c5929m20.a);
            return UG2.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c5929m20 = e20.S;
        h20 = e20.R;
        Gg3.i(obj);
        h20.i0 = null;
        h20.Z0(c5929m20.a);
        return UG2.a;
    }

    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
        this.j0 = false;
        W0();
    }

    @Override // defpackage.CJ1
    public void L(C7613sJ1 c7613sJ1, EnumC7881tJ1 enumC7881tJ1, long j) {
        if (this.f0 && this.k0 == null) {
            B20 b20 = new B20(this, null);
            C7613sJ1 c7613sJ2 = AbstractC2456Xp2.a;
            C3738dq2 c3738dq2 = new C3738dq2(null, null, null, b20);
            Q0(c3738dq2);
            this.k0 = c3738dq2;
        }
        C3738dq2 c3738dq3 = this.k0;
        if (c3738dq3 != null) {
            c3738dq3.L(c7613sJ1, enumC7881tJ1, j);
        }
    }

    public final void W0() {
        J20 j20 = this.i0;
        if (j20 != null) {
            C1703Qj1 c1703Qj1 = this.g0;
            if (c1703Qj1 != null) {
                c1703Qj1.b(new I20(j20));
            }
            this.i0 = null;
        }
    }

    public abstract Object X0(F20 f20, InterfaceC4174fU interfaceC4174fU);

    public abstract void Y0(long j);

    public abstract void Z0(long j);

    public abstract boolean a1();

    public final void b1(InterfaceC0139Bi0 interfaceC0139Bi0, boolean z, C1703Qj1 c1703Qj1, EnumC1855Rv1 enumC1855Rv1, boolean z2) {
        C3738dq2 c3738dq2;
        this.e0 = interfaceC0139Bi0;
        boolean z3 = true;
        if (this.f0 != z) {
            this.f0 = z;
            if (!z) {
                W0();
                C3738dq2 c3738dq3 = this.k0;
                if (c3738dq3 != null) {
                    R0(c3738dq3);
                }
                this.k0 = null;
            }
            z2 = true;
        }
        if (!AbstractC2894ag3.b(this.g0, c1703Qj1)) {
            W0();
            this.g0 = c1703Qj1;
        }
        if (this.d0 != enumC1855Rv1) {
            this.d0 = enumC1855Rv1;
        } else {
            z3 = z2;
        }
        if (!z3 || (c3738dq2 = this.k0) == null) {
            return;
        }
        c3738dq2.S0();
    }

    @Override // defpackage.CJ1
    public final void m0() {
        C3738dq2 c3738dq2 = this.k0;
        if (c3738dq2 != null) {
            c3738dq2.m0();
        }
    }
}
