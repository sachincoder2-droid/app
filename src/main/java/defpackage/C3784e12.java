package defpackage;

/* JADX INFO: renamed from: e12, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3784e12 implements InterfaceC1611Pm1 {
    public final C9141y12 O;
    public boolean P;

    public C3784e12(C9141y12 c9141y12, boolean z) {
        this.O = c9141y12;
        this.P = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC1611Pm1
    public final Object R(long j, long j2, InterfaceC4174fU interfaceC4174fU) {
        C3517d12 c3517d12;
        long jD;
        if (interfaceC4174fU instanceof C3517d12) {
            c3517d12 = (C3517d12) interfaceC4174fU;
            int i = c3517d12.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3517d12.U = i - Integer.MIN_VALUE;
            } else {
                c3517d12 = new C3517d12(this, interfaceC4174fU);
            }
        } else {
            c3517d12 = new C3517d12(this, interfaceC4174fU);
        }
        Object objB = c3517d12.S;
        XU xu = XU.O;
        int i2 = c3517d12.U;
        if (i2 == 0) {
            Gg3.i(objB);
            if (this.P) {
                c3517d12.R = j2;
                c3517d12.U = 1;
                objB = this.O.b(j2, c3517d12);
                if (objB == xu) {
                    return xu;
                }
            } else {
                jD = 0;
            }
            return new C5475kK2(jD);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j2 = c3517d12.R;
        Gg3.i(objB);
        jD = C5475kK2.d(j2, ((C5475kK2) objB).a);
        return new C5475kK2(jD);
    }

    @Override // defpackage.InterfaceC1611Pm1
    public final long S(int i, long j, long j2) {
        if (!this.P) {
            return 0L;
        }
        C9141y12 c9141y12 = this.O;
        if (c9141y12.a.b()) {
            return 0L;
        }
        return c9141y12.g(c9141y12.c(c9141y12.a.e(c9141y12.c(c9141y12.f(j2)))));
    }
}
