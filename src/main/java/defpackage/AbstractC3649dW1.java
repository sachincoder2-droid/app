package defpackage;

/* JADX INFO: renamed from: dW1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3649dW1 {
    public static final C7204qm2 a = new C7204qm2(C0828Hy1.i0);
    public static final EQ b = AbstractC4242fi3.d(C0828Hy1.h0);
    public static final C4720hW1 c;
    public static final C4720hW1 d;

    static {
        long j = C8427vM.h;
        c = new C4720hW1(Float.NaN, j, true);
        d = new C4720hW1(Float.NaN, j, false);
    }

    public static final C4720hW1 a(float f, long j, boolean z) {
        if (K10.a(f, Float.NaN) && C8427vM.c(j, C8427vM.h)) {
            return z ? c : d;
        }
        return new C4720hW1(f, j, z);
    }

    public static final InterfaceC2598Yz0 b(boolean z, float f, long j, C7639sQ c7639sQ, int i, int i2) {
        InterfaceC2598Yz0 interfaceC2598Yz0A;
        boolean z2 = true;
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            f = Float.NaN;
        }
        if ((i2 & 4) != 0) {
            j = C8427vM.h;
        }
        c7639sQ.b0(-1280632857);
        if (((Boolean) c7639sQ.l(a)).booleanValue()) {
            RF2 rf2 = AbstractC3916eW1.a;
            InterfaceC6123mk1 interfaceC6123mk1O = T03.o(new C8427vM(j), c7639sQ);
            boolean z3 = (((i & 14) ^ 6) > 4 && c7639sQ.h(z)) || (i & 6) == 4;
            if ((((i & 112) ^ 48) <= 32 || !c7639sQ.d(f)) && (i & 48) != 32) {
                z2 = false;
            }
            boolean z4 = z3 | z2;
            Object objQ = c7639sQ.Q();
            if (z4 || objQ == C6300nQ.a) {
                objQ = new C6526oF1(z, f, interfaceC6123mk1O);
                c7639sQ.l0(objQ);
            }
            interfaceC2598Yz0A = (C6526oF1) objQ;
        } else {
            interfaceC2598Yz0A = a(f, j, z);
        }
        c7639sQ.r(false);
        return interfaceC2598Yz0A;
    }
}
