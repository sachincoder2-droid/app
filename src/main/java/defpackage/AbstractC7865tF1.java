package defpackage;

/* JADX INFO: renamed from: tF1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7865tF1 {
    public static final C7204qm2 a = new C7204qm2(C0828Hy1.a0);

    public static final void a(JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        Object obj = C9082xn1.a;
        c7639sQ.d0(1315007550);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? c7639sQ.g(obj) : c7639sQ.i(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(jn) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            GM1 gm1 = a;
            C6516oD c6516oD = (C6516oD) c7639sQ.l(gm1);
            boolean zG = c7639sQ.g(c6516oD);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C6516oD(c6516oD);
                c7639sQ.l0(objQ);
            }
            C6516oD c6516oD2 = (C6516oD) objQ;
            c6516oD2.b.setValue(obj);
            AbstractC4242fi3.a(gm1.a(c6516oD2), jn, c7639sQ, (i2 & 112) | 8);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new O8(jn, i, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void b(ZL0 zl0, C9560zb c9560zb, InterfaceC4174fU interfaceC4174fU) {
        C7329rF1 c7329rF1;
        if (interfaceC4174fU instanceof C7329rF1) {
            c7329rF1 = (C7329rF1) interfaceC4174fU;
            int i = c7329rF1.S;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7329rF1.S = i - Integer.MIN_VALUE;
            } else {
                c7329rF1 = new C7329rF1(interfaceC4174fU);
            }
        } else {
            c7329rF1 = new C7329rF1(interfaceC4174fU);
        }
        Object obj = c7329rF1.R;
        int i2 = c7329rF1.S;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            throw new C6288nN();
        }
        Gg3.i(obj);
        if (!zl0.O.a0) {
            throw new IllegalArgumentException("establishTextInputSession called from an unattached node".toString());
        }
        InterfaceC1443Nw1 interfaceC1443Nw1I = S03.i(zl0);
        C9457zB1 c9457zB1 = (C9457zB1) S03.h(zl0).i0;
        c9457zB1.getClass();
        C6516oD c6516oD = (C6516oD) AbstractC4510gi3.o(c9457zB1, a);
        c7329rF1.S = 1;
        c(interfaceC1443Nw1I, c6516oD, c9560zb, c7329rF1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void c(InterfaceC1443Nw1 interfaceC1443Nw1, C6516oD c6516oD, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        C7597sF1 c7597sF1;
        if (interfaceC4174fU instanceof C7597sF1) {
            c7597sF1 = (C7597sF1) interfaceC4174fU;
            int i = c7597sF1.S;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7597sF1.S = i - Integer.MIN_VALUE;
            } else {
                c7597sF1 = new C7597sF1(interfaceC4174fU);
            }
        } else {
            c7597sF1 = new C7597sF1(interfaceC4174fU);
        }
        Object obj = c7597sF1.R;
        int i2 = c7597sF1.S;
        if (i2 != 0) {
            if (i2 == 1) {
                Gg3.i(obj);
                throw new C6288nN();
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            throw new C6288nN();
        }
        Gg3.i(obj);
        if (c6516oD == null) {
            c7597sF1.S = 1;
            ((C6608oa) interfaceC1443Nw1).F(interfaceC0555Fi0, c7597sF1);
        } else {
            c7597sF1.S = 2;
            c6516oD.a(interfaceC1443Nw1, interfaceC0555Fi0, c7597sF1);
        }
    }
}
