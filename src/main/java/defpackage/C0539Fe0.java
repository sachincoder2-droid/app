package defpackage;

/* JADX INFO: renamed from: Fe0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0539Fe0 implements InterfaceC9308ye0 {
    public final /* synthetic */ int O;
    public final Object P;

    public /* synthetic */ C0539Fe0(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    @Override // defpackage.InterfaceC9308ye0
    public final Object b(InterfaceC9576ze0 interfaceC9576ze0, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        P p;
        Throwable th;
        C8205uX1 c8205uX1;
        switch (this.O) {
            case 0:
                Object objP = interfaceC9576ze0.p(this.P, interfaceC4174fU);
                return objP == XU.O ? objP : UG2.a;
            case 1:
                if (interfaceC4174fU instanceof P) {
                    p = (P) interfaceC4174fU;
                    int i = p.U;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        p.U = i - Integer.MIN_VALUE;
                    } else {
                        p = new P(this, interfaceC4174fU);
                    }
                } else {
                    p = new P(this, interfaceC4174fU);
                }
                Object obj = p.S;
                XU xu = XU.O;
                int i2 = p.U;
                UG2 ug2 = UG2.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c8205uX1 = p.R;
                    try {
                        Gg3.i(obj);
                        c8205uX1.w();
                        return ug2;
                    } catch (Throwable th2) {
                        th = th2;
                        c8205uX1.w();
                        throw th;
                    }
                }
                Gg3.i(obj);
                C8205uX1 c8205uX2 = new C8205uX1(interfaceC9576ze0, p.P);
                try {
                    p.R = c8205uX2;
                    p.U = 1;
                    Object objJ = ((InterfaceC0555Fi0) this.P).j(c8205uX2, p);
                    if (objJ != xu) {
                        objJ = ug2;
                    }
                    if (objJ == xu) {
                        return xu;
                    }
                    c8205uX1 = c8205uX2;
                    c8205uX1.w();
                    return ug2;
                } catch (Throwable th3) {
                    th = th3;
                    c8205uX1 = c8205uX2;
                    c8205uX1.w();
                    throw th;
                }
            default:
                InterfaceC9308ye0[] interfaceC9308ye0Arr = (InterfaceC9308ye0[]) this.P;
                Object objA = Sh3.a(interfaceC4174fU, interfaceC9576ze0, new C8918xA2(interfaceC9308ye0Arr, 9), new E9(3, null), interfaceC9308ye0Arr);
                return objA == XU.O ? objA : UG2.a;
        }
    }

    public C0539Fe0() {
        this.O = 0;
        this.P = EnumC4469ga2.O;
    }
}
