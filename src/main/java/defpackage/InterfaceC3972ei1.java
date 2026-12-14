package defpackage;

/* JADX INFO: renamed from: ei1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3972ei1 extends InterfaceC4508gi1, InterfaceC4458gY {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [ai1] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [ai1] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [ei1, gY] */
    @Override // defpackage.InterfaceC4508gi1
    default Object f(HM1 hm1) {
        C8711wQ c8711wQ;
        AbstractC2902ai1 abstractC2902ai1 = ((AbstractC2902ai1) this).O;
        boolean z = abstractC2902ai1.a0;
        if (!z) {
            Cf3.c("ModifierLocal accessed from an unattached node");
            throw null;
        }
        if (!z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.S;
        HI0 hi0H = S03.h(this);
        while (hi0H != null) {
            if ((((AbstractC2902ai1) hi0H.k0.f).R & 32) != 0) {
                while (abstractC2902ai2 != null) {
                    if ((abstractC2902ai2.Q & 32) != 0) {
                        ?? B = abstractC2902ai2;
                        ?? c8266uk1 = 0;
                        while (B != 0) {
                            if (B instanceof InterfaceC3972ei1) {
                                InterfaceC3972ei1 interfaceC3972ei1 = (InterfaceC3972ei1) B;
                                if (interfaceC3972ei1.l().a(hm1)) {
                                    return interfaceC3972ei1.l().b(hm1);
                                }
                            } else if ((B.Q & 32) != 0 && (B instanceof AbstractC5260jY)) {
                                AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) B).c0;
                                int i = 0;
                                B = B;
                                c8266uk1 = c8266uk1;
                                while (abstractC2902ai3 != null) {
                                    if ((abstractC2902ai3.Q & 32) != 0) {
                                        i++;
                                        c8266uk1 = c8266uk1;
                                        if (i == 1) {
                                            B = abstractC2902ai3;
                                        } else {
                                            if (c8266uk1 == 0) {
                                                c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (B != 0) {
                                                c8266uk1.c(B);
                                                B = 0;
                                            }
                                            c8266uk1.c(abstractC2902ai3);
                                        }
                                    }
                                    abstractC2902ai3 = abstractC2902ai3.T;
                                    B = B;
                                    c8266uk1 = c8266uk1;
                                }
                                if (i == 1) {
                                }
                            }
                            B = S03.b(c8266uk1);
                        }
                    }
                    abstractC2902ai2 = abstractC2902ai2.S;
                }
            }
            hi0H = hi0H.s();
            abstractC2902ai2 = (hi0H == null || (c8711wQ = hi0H.k0) == null) ? null : (C2568Yr2) c8711wQ.e;
        }
        return hm1.a.a();
    }

    default V53 l() {
        return S50.b;
    }
}
