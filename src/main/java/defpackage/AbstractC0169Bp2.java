package defpackage;

import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.ui.graphics.a;
import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: Bp2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0169Bp2 {
    public static final EQ a = AbstractC4242fi3.d(C8823wp2.Q);

    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, E92 e92, long j, long j2, float f, float f2, C6685or c6685or, JN jn, C7639sQ c7639sQ, int i, int i2) {
        E92 e93 = (i2 & 2) != 0 ? AbstractC5416k63.a : e92;
        long jB = (i2 & 8) != 0 ? BM.b(j, c7639sQ) : j2;
        float f3 = (i2 & 16) != 0 ? 0 : f;
        float f4 = (i2 & 32) != 0 ? 0 : f2;
        C6685or c6685or2 = (i2 & 64) != 0 ? null : c6685or;
        EQ eq = a;
        float f5 = ((K10) c7639sQ.l(eq)).O + f3;
        AbstractC4242fi3.b(new JM1[]{AbstractC6494o8.e(jB, RS.a), eq.a(new K10(f5))}, ZF2.m(-70914509, c7639sQ, new C9359yp2(interfaceC3170bi1, e93, j, f5, c6685or2, f4, jn)), c7639sQ, 56);
    }

    public static final void b(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, boolean z2, E92 e92, long j, float f, C6685or c6685or, C1703Qj1 c1703Qj1, JN jn, C7639sQ c7639sQ, int i, int i2) {
        boolean z3 = (i2 & 8) != 0 ? true : z2;
        long jB = BM.b(j, c7639sQ);
        float f2 = 0;
        float f3 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 0 : f;
        C6685or c6685or2 = (i2 & 512) != 0 ? null : c6685or;
        EQ eq = a;
        float f4 = ((K10) c7639sQ.l(eq)).O + f2;
        AbstractC4242fi3.b(new JM1[]{AbstractC6494o8.e(jB, RS.a), eq.a(new K10(f4))}, ZF2.m(-1164547968, c7639sQ, new C0065Ap2(interfaceC3170bi1, e92, j, f4, c6685or2, z, c1703Qj1, z3, interfaceC0035Ai0, f3, jn)), c7639sQ, 56);
    }

    public static final InterfaceC3170bi1 c(InterfaceC3170bi1 interfaceC3170bi1, E92 e92, long j, C6685or c6685or, float f) {
        InterfaceC3170bi1 borderModifierNodeElement = C2527Yh1.b;
        InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1.k(f > 0.0f ? a.b(borderModifierNodeElement, 0.0f, 0.0f, 0.0f, f, 0.0f, e92, false, 124895) : borderModifierNodeElement);
        if (c6685or != null) {
            borderModifierNodeElement = new BorderModifierNodeElement(c6685or.a, c6685or.b, e92);
        }
        return AbstractC7183qh3.a(androidx.compose.foundation.a.b(interfaceC3170bi1K.k(borderModifierNodeElement), j, e92), e92);
    }

    public static final long d(long j, float f, C7639sQ c7639sQ) {
        AM am = (AM) c7639sQ.l(BM.a);
        boolean zBooleanValue = ((Boolean) c7639sQ.l(BM.b)).booleanValue();
        if (!C8427vM.c(j, am.p) || !zBooleanValue) {
            return j;
        }
        boolean zA = K10.a(f, 0);
        long j2 = am.p;
        return zA ? j2 : Qh3.g(C8427vM.b(((((float) Math.log(f + 1)) * 4.5f) + 2.0f) / 100.0f, am.t), j2);
    }
}
