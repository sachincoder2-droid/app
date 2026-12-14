package defpackage;

import java.util.HashMap;

/* JADX INFO: renamed from: d20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3520d20 {
    public final InterfaceC0035Ai0 a = BQ.l0;
    public final long b = 180000;
    public final long c = 120000;
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(C4682hN c4682hN, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C2717a20 c2717a20;
        if (interfaceC4174fU instanceof C2717a20) {
            c2717a20 = (C2717a20) interfaceC4174fU;
            int i = c2717a20.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2717a20.T = i - Integer.MIN_VALUE;
            } else {
                c2717a20 = new C2717a20(this, interfaceC4174fU);
            }
        } else {
            c2717a20 = new C2717a20(this, interfaceC4174fU);
        }
        Object objA = c2717a20.R;
        Object obj = XU.O;
        int i2 = c2717a20.T;
        try {
            if (i2 == 0) {
                Gg3.i(objA);
                c2717a20.T = 1;
                objA = c4682hN.A(c2717a20);
                if (objA == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
            return (S10) objA;
        } catch (O10 unused) {
            return null;
        }
    }

    public final void b() {
        long jLongValue = ((Number) this.a.a()).longValue();
        long jMax = Math.max(this.b, this.c);
        HashMap map = this.e;
        AbstractC8159uM.v(map.entrySet(), new C2985b20(jLongValue, jMax), true);
        AbstractC8159uM.v(map.entrySet(), new C3252c20(jLongValue, this, 0), true);
    }
}
