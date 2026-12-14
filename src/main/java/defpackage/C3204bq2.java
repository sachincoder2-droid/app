package defpackage;

/* JADX INFO: renamed from: bq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3204bq2 implements GY, InterfaceC4174fU {
    public final InterfaceC4174fU O;
    public final /* synthetic */ C3738dq2 P;
    public InterfaceC2077Tz Q;
    public EnumC7881tJ1 R = EnumC7881tJ1.P;
    public final /* synthetic */ C3738dq2 S;

    public C3204bq2(C3738dq2 c3738dq2, C2181Uz c2181Uz) {
        this.S = c3738dq2;
        this.O = c2181Uz;
        this.P = c3738dq2;
    }

    @Override // defpackage.GY
    public final float B0(float f) {
        return f / this.P.a();
    }

    @Override // defpackage.GY
    public final float C(float f) {
        return this.P.a() * f;
    }

    @Override // defpackage.GY
    public final int K(long j) {
        return this.P.K(j);
    }

    @Override // defpackage.GY
    public final float M(long j) {
        return this.P.M(j);
    }

    @Override // defpackage.GY
    public final int V(float f) {
        return this.P.V(f);
    }

    @Override // defpackage.GY
    public final float a() {
        return this.P.a();
    }

    public final Object b(EnumC7881tJ1 enumC7881tJ1, InterfaceC4174fU interfaceC4174fU) {
        C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(interfaceC4174fU));
        c2181Uz.w();
        this.R = enumC7881tJ1;
        this.Q = c2181Uz;
        return c2181Uz.u();
    }

    public final long e() {
        C3738dq2 c3738dq2 = this.S;
        c3738dq2.getClass();
        long jH0 = c3738dq2.h0(S03.h(c3738dq2).h0.g());
        long j = c3738dq2.k0;
        return AbstractC4986iW.a(Math.max(0.0f, C2088Ub2.d(jH0) - ((int) (j >> 32))) / 2.0f, Math.max(0.0f, C2088Ub2.b(jH0) - ((int) (j & 4294967295L))) / 2.0f);
    }

    public final JL2 g() {
        C3738dq2 c3738dq2 = this.S;
        c3738dq2.getClass();
        return S03.h(c3738dq2).h0;
    }

    @Override // defpackage.InterfaceC4174fU
    public final PU h() {
        return O50.O;
    }

    @Override // defpackage.GY
    public final long h0(long j) {
        return this.P.h0(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [long] */
    /* JADX WARN: Type inference failed for: r7v1, types: [SD0] */
    /* JADX WARN: Type inference failed for: r7v4, types: [SD0] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [Fi0] */
    public final Object i(long j, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        C2560Yp2 c2560Yp2;
        InterfaceC2077Tz interfaceC2077Tz;
        if (interfaceC4174fU instanceof C2560Yp2) {
            c2560Yp2 = (C2560Yp2) interfaceC4174fU;
            int i = c2560Yp2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2560Yp2.U = i - Integer.MIN_VALUE;
            } else {
                c2560Yp2 = new C2560Yp2(this, interfaceC4174fU);
            }
        } else {
            c2560Yp2 = new C2560Yp2(this, interfaceC4174fU);
        }
        Object objJ = c2560Yp2.S;
        XU xu = XU.O;
        int i2 = c2560Yp2.U;
        try {
            if (i2 == 0) {
                Gg3.i(objJ);
                if (j <= 0 && (interfaceC2077Tz = this.Q) != null) {
                    interfaceC2077Tz.l(new NU1(new C8149uJ1(j)));
                }
                C2020Tk2 c2020Tk2F = AbstractC5030if3.f(this.S.E0(), null, 0, new C2664Zp2(j, null, this), 3);
                c2560Yp2.R = c2020Tk2F;
                c2560Yp2.U = 1;
                objJ = interfaceC0555Fi0.j(this, c2560Yp2);
                j = c2020Tk2F;
                if (objJ == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C2020Tk2 c2020Tk2 = c2560Yp2.R;
                Gg3.i(objJ);
                j = c2020Tk2;
            }
            j.g(C1557Oz.O);
            return objJ;
        } catch (Throwable th) {
            j.g(C1557Oz.O);
            throw th;
        }
    }

    @Override // defpackage.InterfaceC4174fU
    public final void l(Object obj) {
        C3738dq2 c3738dq2 = this.S;
        synchronized (c3738dq2.h0) {
            c3738dq2.h0.n(this);
        }
        this.O.l(obj);
    }

    @Override // defpackage.GY
    public final float l0(long j) {
        return this.P.l0(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(long j, C0909Is2 c0909Is2, InterfaceC4174fU interfaceC4174fU) {
        C2936aq2 c2936aq2;
        if (interfaceC4174fU instanceof C2936aq2) {
            c2936aq2 = (C2936aq2) interfaceC4174fU;
            int i = c2936aq2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2936aq2.T = i - Integer.MIN_VALUE;
            } else {
                c2936aq2 = new C2936aq2(this, interfaceC4174fU);
            }
        } else {
            c2936aq2 = new C2936aq2(this, interfaceC4174fU);
        }
        Object objI = c2936aq2.R;
        Object obj = XU.O;
        int i2 = c2936aq2.T;
        try {
            if (i2 == 0) {
                Gg3.i(objI);
                c2936aq2.T = 1;
                objI = i(j, c0909Is2, c2936aq2);
                if (objI == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objI);
            }
            return objI;
        } catch (C8149uJ1 unused) {
            return null;
        }
    }

    @Override // defpackage.GY
    public final float p() {
        return this.P.p();
    }

    @Override // defpackage.GY
    public final long r0(float f) {
        return this.P.r0(f);
    }

    @Override // defpackage.GY
    public final long w(float f) {
        return this.P.w(f);
    }

    @Override // defpackage.GY
    public final long x(long j) {
        return this.P.x(j);
    }

    @Override // defpackage.GY
    public final float z0(int i) {
        return this.P.z0(i);
    }
}
