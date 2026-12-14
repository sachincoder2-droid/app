package defpackage;

/* JADX INFO: renamed from: Je0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0955Je0 implements InterfaceC9308ye0 {
    public final /* synthetic */ InterfaceC9308ye0 O;
    public final /* synthetic */ InterfaceC0659Gi0 P;

    public C0955Je0(C1163Le0 c1163Le0, C8199uW c8199uW) {
        this.O = c1163Le0;
        this.P = c8199uW;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x009f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC9308ye0
    public final Object b(InterfaceC9576ze0 interfaceC9576ze0, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C0851Ie0 c0851Ie0;
        C0955Je0 c0955Je0;
        C8118uB2 c8118uB2;
        InterfaceC0659Gi0 interfaceC0659Gi0;
        C8205uX1 c8205uX1;
        Throwable th;
        C8205uX1 c8205uX2;
        InterfaceC0659Gi0 interfaceC0659Gi1;
        if (interfaceC4174fU instanceof C0851Ie0) {
            c0851Ie0 = (C0851Ie0) interfaceC4174fU;
            int i = c0851Ie0.S;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0851Ie0.S = i - Integer.MIN_VALUE;
            } else {
                c0851Ie0 = new C0851Ie0(this, interfaceC4174fU);
            }
        } else {
            c0851Ie0 = new C0851Ie0(this, interfaceC4174fU);
        }
        Object obj = c0851Ie0.R;
        XU xu = XU.O;
        int i2 = c0851Ie0.S;
        if (i2 == 0) {
            Gg3.i(obj);
            try {
                InterfaceC9308ye0 interfaceC9308ye0 = this.O;
                c0851Ie0.U = this;
                c0851Ie0.V = interfaceC9576ze0;
                c0851Ie0.S = 1;
                if (interfaceC9308ye0.b(interfaceC9576ze0, c0851Ie0) == xu) {
                    return xu;
                }
                c0955Je0 = this;
                c8205uX1 = new C8205uX1(interfaceC9576ze0, c0851Ie0.P);
                interfaceC0659Gi1 = c0955Je0.P;
                c0851Ie0.U = c8205uX1;
                c0851Ie0.V = null;
                c0851Ie0.S = 3;
                if (interfaceC0659Gi1.i(c8205uX1, null, c0851Ie0) == xu) {
                    return xu;
                }
                c8205uX2 = c8205uX1;
                c8205uX2.w();
                return UG2.a;
            } catch (Throwable th2) {
                th = th2;
                c0955Je0 = this;
                c8118uB2 = new C8118uB2(th);
                interfaceC0659Gi0 = c0955Je0.P;
                c0851Ie0.U = th;
                c0851Ie0.V = null;
                c0851Ie0.S = 2;
                if (AbstractC8373v83.e(c8118uB2, (C8199uW) interfaceC0659Gi0, th, c0851Ie0) == xu) {
                    return xu;
                }
                throw th;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                Throwable th3 = (Throwable) c0851Ie0.U;
                Gg3.i(obj);
                throw th3;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8205uX2 = (C8205uX1) c0851Ie0.U;
            try {
                Gg3.i(obj);
                c8205uX2.w();
                return UG2.a;
            } catch (Throwable th4) {
                th = th4;
                c8205uX2.w();
                throw th;
            }
        }
        interfaceC9576ze0 = c0851Ie0.V;
        c0955Je0 = (C0955Je0) c0851Ie0.U;
        try {
            Gg3.i(obj);
            c8205uX1 = new C8205uX1(interfaceC9576ze0, c0851Ie0.P);
            try {
                interfaceC0659Gi1 = c0955Je0.P;
                c0851Ie0.U = c8205uX1;
                c0851Ie0.V = null;
                c0851Ie0.S = 3;
                if (interfaceC0659Gi1.i(c8205uX1, null, c0851Ie0) == xu) {
                    return xu;
                }
                c8205uX2 = c8205uX1;
                c8205uX2.w();
                return UG2.a;
            } catch (Throwable th5) {
                th = th5;
                c8205uX2 = c8205uX1;
                c8205uX2.w();
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            c8118uB2 = new C8118uB2(th);
            interfaceC0659Gi0 = c0955Je0.P;
            c0851Ie0.U = th;
            c0851Ie0.V = null;
            c0851Ie0.S = 2;
            if (AbstractC8373v83.e(c8118uB2, (C8199uW) interfaceC0659Gi0, th, c0851Ie0) == xu) {
                return xu;
            }
            throw th;
        }
    }
}
