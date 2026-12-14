package defpackage;

/* JADX INFO: renamed from: zK1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9493zK1 implements GY {
    public final /* synthetic */ GY O;
    public boolean P;
    public boolean Q;
    public final C0772Hk1 R = new C0772Hk1(false);

    public C9493zK1(GY gy) {
        this.O = gy;
    }

    @Override // defpackage.GY
    public final float B0(float f) {
        return this.O.B0(f);
    }

    @Override // defpackage.GY
    public final float C(float f) {
        return this.O.C(f);
    }

    @Override // defpackage.GY
    public final int K(long j) {
        return this.O.K(j);
    }

    @Override // defpackage.GY
    public final float M(long j) {
        return this.O.M(j);
    }

    @Override // defpackage.GY
    public final int V(float f) {
        return this.O.V(f);
    }

    @Override // defpackage.GY
    public final float a() {
        return this.O.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(InterfaceC4174fU interfaceC4174fU) {
        C8957xK1 c8957xK1;
        C9493zK1 c9493zK1;
        if (interfaceC4174fU instanceof C8957xK1) {
            c8957xK1 = (C8957xK1) interfaceC4174fU;
            int i = c8957xK1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8957xK1.U = i - Integer.MIN_VALUE;
            } else {
                c8957xK1 = new C8957xK1(this, interfaceC4174fU);
            }
        } else {
            c8957xK1 = new C8957xK1(this, interfaceC4174fU);
        }
        Object obj = c8957xK1.S;
        XU xu = XU.O;
        int i2 = c8957xK1.U;
        if (i2 == 0) {
            Gg3.i(obj);
            c8957xK1.R = this;
            c8957xK1.U = 1;
            if (this.R.d(c8957xK1, null) == xu) {
                return xu;
            }
            c9493zK1 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c9493zK1 = c8957xK1.R;
            Gg3.i(obj);
        }
        c9493zK1.P = false;
        c9493zK1.Q = false;
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(InterfaceC4174fU interfaceC4174fU) {
        C9225yK1 c9225yK1;
        C9493zK1 c9493zK1;
        if (interfaceC4174fU instanceof C9225yK1) {
            c9225yK1 = (C9225yK1) interfaceC4174fU;
            int i = c9225yK1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9225yK1.U = i - Integer.MIN_VALUE;
            } else {
                c9225yK1 = new C9225yK1(this, interfaceC4174fU);
            }
        } else {
            c9225yK1 = new C9225yK1(this, interfaceC4174fU);
        }
        Object obj = c9225yK1.S;
        XU xu = XU.O;
        int i2 = c9225yK1.U;
        if (i2 == 0) {
            Gg3.i(obj);
            if (this.P || this.Q) {
                c9493zK1 = this;
            } else {
                c9225yK1.R = this;
                c9225yK1.U = 1;
                if (this.R.d(c9225yK1, null) == xu) {
                    return xu;
                }
                c9493zK1 = this;
            }
            return Boolean.valueOf(c9493zK1.P);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c9493zK1 = c9225yK1.R;
        Gg3.i(obj);
        c9493zK1.R.f(null);
        return Boolean.valueOf(c9493zK1.P);
    }

    @Override // defpackage.GY
    public final long h0(long j) {
        return this.O.h0(j);
    }

    @Override // defpackage.GY
    public final float l0(long j) {
        return this.O.l0(j);
    }

    @Override // defpackage.GY
    public final float p() {
        return this.O.p();
    }

    @Override // defpackage.GY
    public final long r0(float f) {
        return this.O.r0(f);
    }

    @Override // defpackage.GY
    public final long w(float f) {
        return this.O.w(f);
    }

    @Override // defpackage.GY
    public final long x(long j) {
        return this.O.x(j);
    }

    @Override // defpackage.GY
    public final float z0(int i) {
        return this.O.z0(i);
    }
}
