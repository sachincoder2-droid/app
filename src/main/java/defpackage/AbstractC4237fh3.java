package defpackage;

/* JADX INFO: renamed from: fh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4237fh3 {
    public static final InterfaceC3170bi1 a(InterfaceC3170bi1 interfaceC3170bi1, LJ0 lj0, RF0 rf0, boolean z, EnumC8144uI0 enumC8144uI0, EnumC1855Rv1 enumC1855Rv1, boolean z2, C7639sQ c7639sQ, int i) {
        if (!z2) {
            c7639sQ.b0(-1890658823);
            c7639sQ.r(false);
            return interfaceC3170bi1;
        }
        c7639sQ.b0(-1890632411);
        boolean z3 = true;
        boolean z4 = ((((i & 112) ^ 48) > 32 && c7639sQ.g(lj0)) || (i & 48) == 32) | ((((i & 896) ^ 384) > 256 && c7639sQ.g(rf0)) || (i & 384) == 256) | ((((i & 7168) ^ 3072) > 2048 && c7639sQ.h(z)) || (i & 3072) == 2048) | ((((57344 & i) ^ 24576) > 16384 && c7639sQ.g(enumC8144uI0)) || (i & 24576) == 16384);
        if ((((458752 & i) ^ 196608) <= 131072 || !c7639sQ.g(enumC1855Rv1)) && (i & 196608) != 131072) {
            z3 = false;
        }
        boolean z5 = z4 | z3;
        Object objQ = c7639sQ.Q();
        if (z5 || objQ == C6300nQ.a) {
            objQ = new KJ0(lj0, rf0, z, enumC8144uI0, enumC1855Rv1);
            c7639sQ.l0(objQ);
        }
        InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1.k((KJ0) objQ);
        c7639sQ.r(false);
        return interfaceC3170bi1K;
    }

    public static final JX1 b(C7639sQ c7639sQ) {
        c7639sQ.b0(-796080049);
        JX1 jx1 = (JX1) AbstractC6374ng3.d(new Object[0], JX1.d, C0828Hy1.k0, c7639sQ, 3072, 4);
        jx1.c = (LX1) c7639sQ.l(NX1.a);
        c7639sQ.r(false);
        return jx1;
    }

    public static void c(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                throw new NullPointerException(AbstractC6494o8.j("at index ", i2));
            }
        }
    }
}
