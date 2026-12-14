package defpackage;

/* JADX INFO: renamed from: z83, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9445z83 {
    public static C6986pz0 a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final EnumC0647Gf0 b(InterfaceC6634of0 interfaceC6634of0) {
        AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) interfaceC6634of0;
        AbstractC2902ai1 abstractC2902ai1B = abstractC2902ai1.O;
        C8266uk1 c8266uk1 = null;
        while (true) {
            int i = 0;
            if (abstractC2902ai1B == null) {
                AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.O;
                if (!abstractC2902ai2.a0) {
                    throw new IllegalStateException("visitChildren called on an unattached node".toString());
                }
                C8266uk1 c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
                AbstractC2902ai1 abstractC2902ai3 = abstractC2902ai2.T;
                if (abstractC2902ai3 == null) {
                    S03.a(c8266uk2, abstractC2902ai2);
                } else {
                    c8266uk2.c(abstractC2902ai3);
                }
                while (c8266uk2.m()) {
                    AbstractC2902ai1 abstractC2902ai1B2 = (AbstractC2902ai1) c8266uk2.o(c8266uk2.Q - 1);
                    if ((abstractC2902ai1B2.R & 1024) == 0) {
                        S03.a(c8266uk2, abstractC2902ai1B2);
                    } else {
                        while (abstractC2902ai1B2 != null) {
                            if ((abstractC2902ai1B2.Q & 1024) != 0) {
                                C8266uk1 c8266uk3 = null;
                                while (abstractC2902ai1B2 != null) {
                                    if (abstractC2902ai1B2 instanceof C0751Hf0) {
                                        EnumC0647Gf0 enumC0647Gf0R0 = ((C0751Hf0) abstractC2902ai1B2).R0();
                                        int iOrdinal = enumC0647Gf0R0.ordinal();
                                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            return enumC0647Gf0R0;
                                        }
                                    } else if ((abstractC2902ai1B2.Q & 1024) != 0 && (abstractC2902ai1B2 instanceof AbstractC5260jY)) {
                                        int i2 = 0;
                                        for (AbstractC2902ai1 abstractC2902ai4 = ((AbstractC5260jY) abstractC2902ai1B2).c0; abstractC2902ai4 != null; abstractC2902ai4 = abstractC2902ai4.T) {
                                            if ((abstractC2902ai4.Q & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    abstractC2902ai1B2 = abstractC2902ai4;
                                                } else {
                                                    if (c8266uk3 == null) {
                                                        c8266uk3 = new C8266uk1(new AbstractC2902ai1[16]);
                                                    }
                                                    if (abstractC2902ai1B2 != null) {
                                                        c8266uk3.c(abstractC2902ai1B2);
                                                        abstractC2902ai1B2 = null;
                                                    }
                                                    c8266uk3.c(abstractC2902ai4);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    abstractC2902ai1B2 = S03.b(c8266uk3);
                                }
                                break;
                            }
                            abstractC2902ai1B2 = abstractC2902ai1B2.T;
                        }
                    }
                }
                return EnumC0647Gf0.Q;
            }
            if (abstractC2902ai1B instanceof C0751Hf0) {
                EnumC0647Gf0 enumC0647Gf0R1 = ((C0751Hf0) abstractC2902ai1B).R0();
                int iOrdinal2 = enumC0647Gf0R1.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 1 || iOrdinal2 == 2) {
                    return enumC0647Gf0R1;
                }
            } else if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                for (AbstractC2902ai1 abstractC2902ai5 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai5 != null; abstractC2902ai5 = abstractC2902ai5.T) {
                    if ((abstractC2902ai5.Q & 1024) != 0) {
                        i++;
                        if (i == 1) {
                            abstractC2902ai1B = abstractC2902ai5;
                        } else {
                            if (c8266uk1 == null) {
                                c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                            }
                            if (abstractC2902ai1B != null) {
                                c8266uk1.c(abstractC2902ai1B);
                                abstractC2902ai1B = null;
                            }
                            c8266uk1.c(abstractC2902ai5);
                        }
                    }
                }
                if (i == 1) {
                }
            }
            abstractC2902ai1B = S03.b(c8266uk1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [ai1] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [ai1] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [uk1] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [uk1] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static final void c(C0751Hf0 c0751Hf0) {
        C8711wQ c8711wQ;
        AbstractC2902ai1 abstractC2902ai1 = c0751Hf0.O;
        if (!abstractC2902ai1.a0) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        HI0 hi0H = S03.h(c0751Hf0);
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1;
        while (hi0H != null) {
            if ((((AbstractC2902ai1) hi0H.k0.f).R & 5120) != 0) {
                while (abstractC2902ai2 != null) {
                    int i = abstractC2902ai2.Q;
                    if ((i & 5120) != 0) {
                        if (abstractC2902ai2 != abstractC2902ai1 && (i & 1024) != 0) {
                            return;
                        }
                        if ((i & 4096) != 0) {
                            ?? B = abstractC2902ai2;
                            ?? c8266uk1 = 0;
                            while (B != 0) {
                                if (B instanceof InterfaceC6634of0) {
                                    InterfaceC6634of0 interfaceC6634of0 = (InterfaceC6634of0) B;
                                    interfaceC6634of0.Z(b(interfaceC6634of0));
                                } else if ((B.Q & 4096) != 0 && (B instanceof AbstractC5260jY)) {
                                    AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) B).c0;
                                    int i2 = 0;
                                    B = B;
                                    c8266uk1 = c8266uk1;
                                    while (abstractC2902ai3 != null) {
                                        if ((abstractC2902ai3.Q & 4096) != 0) {
                                            i2++;
                                            c8266uk1 = c8266uk1;
                                            if (i2 == 1) {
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
                                    if (i2 == 1) {
                                    }
                                }
                                B = S03.b(c8266uk1);
                            }
                        }
                    }
                    abstractC2902ai2 = abstractC2902ai2.S;
                }
            }
            hi0H = hi0H.s();
            abstractC2902ai2 = (hi0H == null || (c8711wQ = hi0H.k0) == null) ? null : (C2568Yr2) c8711wQ.e;
        }
    }
}
