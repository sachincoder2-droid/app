package defpackage;

import androidx.compose.foundation.d;
import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: qY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7137qY0 {
    static {
        AbstractC4242fi3.e(C4643hD0.p0);
    }

    public static final void a(AM am, H92 h92, C7334rG2 c7334rG2, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-2127166334);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(am) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(h92) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.g(c7334rG2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.i(jn) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.X();
            if ((i & 1) != 0 && !c7639sQ.D()) {
                c7639sQ.V();
            }
            c7639sQ.s();
            InterfaceC2598Yz0 interfaceC2598Yz0B = AbstractC3649dW1.b(false, 0.0f, 0L, c7639sQ, 0, 7);
            long j = am.a;
            boolean zF = c7639sQ.f(j);
            Object objQ = c7639sQ.Q();
            if (zF || objQ == C6300nQ.a) {
                objQ = new UA2(j, C8427vM.b(0.4f, j));
                c7639sQ.l0(objQ);
            }
            AbstractC4242fi3.b(new JM1[]{BM.a.a(am), d.a.a(interfaceC2598Yz0B), AbstractC5254jW1.a.a(C4146fN.b), I92.a.a(h92), VA2.a.a((UA2) objQ), AbstractC7602sG2.a.a(c7334rG2)}, ZF2.m(-1066563262, c7639sQ, new S8(21, c7334rG2, jn)), c7639sQ, 56);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8(am, h92, c7334rG2, jn, i, 10);
        }
    }
}
