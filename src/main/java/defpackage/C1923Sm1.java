package defpackage;

/* JADX INFO: renamed from: Sm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1923Sm1 {
    public C2235Vm1 a;
    public InterfaceC0035Ai0 b = new QA0(this, 18);
    public WU c;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(long j, long j2, InterfaceC4174fU interfaceC4174fU) {
        C1715Qm1 c1715Qm1;
        long j3;
        if (interfaceC4174fU instanceof C1715Qm1) {
            c1715Qm1 = (C1715Qm1) interfaceC4174fU;
            int i = c1715Qm1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1715Qm1.T = i - Integer.MIN_VALUE;
            } else {
                c1715Qm1 = new C1715Qm1(this, interfaceC4174fU);
            }
        } else {
            c1715Qm1 = new C1715Qm1(this, interfaceC4174fU);
        }
        C1715Qm1 c1715Qm2 = c1715Qm1;
        Object objR = c1715Qm2.R;
        XU xu = XU.O;
        int i2 = c1715Qm2.T;
        if (i2 == 0) {
            Gg3.i(objR);
            C2235Vm1 c2235Vm1 = this.a;
            C2235Vm1 c2235Vm2 = null;
            if (c2235Vm1 != null && c2235Vm1.a0) {
                c2235Vm2 = (C2235Vm1) Wb3.b(c2235Vm1);
            }
            if (c2235Vm2 != null) {
                c1715Qm2.T = 1;
                objR = c2235Vm2.R(j, j2, c1715Qm2);
                if (objR == xu) {
                    return xu;
                }
            } else {
                j3 = 0;
            }
            return new C5475kK2(j3);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(objR);
        j3 = ((C5475kK2) objR).a;
        return new C5475kK2(j3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, InterfaceC4174fU interfaceC4174fU) {
        C1819Rm1 c1819Rm1;
        long j2;
        if (interfaceC4174fU instanceof C1819Rm1) {
            c1819Rm1 = (C1819Rm1) interfaceC4174fU;
            int i = c1819Rm1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1819Rm1.T = i - Integer.MIN_VALUE;
            } else {
                c1819Rm1 = new C1819Rm1(this, interfaceC4174fU);
            }
        } else {
            c1819Rm1 = new C1819Rm1(this, interfaceC4174fU);
        }
        Object objA0 = c1819Rm1.R;
        XU xu = XU.O;
        int i2 = c1819Rm1.T;
        if (i2 == 0) {
            Gg3.i(objA0);
            C2235Vm1 c2235Vm1 = this.a;
            C2235Vm1 c2235Vm2 = null;
            if (c2235Vm1 != null && c2235Vm1.a0) {
                c2235Vm2 = (C2235Vm1) Wb3.b(c2235Vm1);
            }
            if (c2235Vm2 != null) {
                c1819Rm1.T = 1;
                objA0 = c2235Vm2.a0(j, c1819Rm1);
                if (objA0 == xu) {
                    return xu;
                }
            } else {
                j2 = 0;
            }
            return new C5475kK2(j2);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(objA0);
        j2 = ((C5475kK2) objA0).a;
        return new C5475kK2(j2);
    }

    public final WU c() {
        WU wu = (WU) this.b.a();
        if (wu != null) {
            return wu;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }
}
