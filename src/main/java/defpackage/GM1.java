package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class GM1 {
    public final IK0 a;

    public GM1(InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.a = new IK0(interfaceC0035Ai0);
    }

    public abstract JM1 a(Object obj);

    public RJ2 b() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[PHI: r5
  0x0034: PHI (r5v2 RJ2) = (r5v9 RJ2), (r5v10 RJ2) binds: [B:21:0x0041, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    public final RJ2 c(JM1 jm1, RJ2 rj2) {
        RJ2 rj3;
        RJ2 c7471rm2;
        RJ2 rj4 = null;
        rj4 = null;
        rj4 = null;
        rj4 = null;
        rj4 = null;
        rj4 = null;
        if (rj2 instanceof C3530d40) {
            if (jm1.d) {
                C3530d40 c3530d40 = (C3530d40) rj2;
                c3530d40.a.setValue(jm1.a());
                rj4 = c3530d40;
            }
        } else if (rj2 instanceof C7471rm2) {
            if ((jm1.b || jm1.e != null) && !jm1.d) {
                C7471rm2 c7471rm3 = (C7471rm2) rj2;
                boolean zB = AbstractC2894ag3.b(jm1.a(), c7471rm3.a);
                rj3 = c7471rm3;
                if (zB) {
                    rj4 = rj3;
                }
            }
        } else if (rj2 instanceof FQ) {
            jm1.getClass();
            FQ fq = (FQ) rj2;
            InterfaceC0139Bi0 interfaceC0139Bi0 = fq.a;
            rj3 = fq;
            if (interfaceC0139Bi0 == null) {
                rj4 = rj3;
            }
        }
        if (rj4 != null) {
            return rj4;
        }
        if (jm1.d) {
            InterfaceC1484Og2 interfaceC1484Og2 = jm1.c;
            if (interfaceC1484Og2 == null) {
                interfaceC1484Og2 = H53.Y;
            }
            c7471rm2 = new C3530d40(T03.h(jm1.e, interfaceC1484Og2));
        } else {
            c7471rm2 = new C7471rm2(jm1.a());
        }
        return c7471rm2;
    }
}
