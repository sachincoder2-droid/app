package defpackage;

/* JADX INFO: renamed from: Ji, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0970Ji extends AbstractC2902ai1 implements BI0 {
    public float b0;
    public boolean c0;

    public final long Q0(long j, boolean z) {
        int iRound;
        int iH = C5772lS.h(j);
        if (iH == Integer.MAX_VALUE || (iRound = Math.round(iH * this.b0)) <= 0) {
            return 0L;
        }
        long jA = Mf3.a(iRound, iH);
        if (!z || AbstractC5848li3.m(j, jA)) {
            return jA;
        }
        return 0L;
    }

    public final long R0(long j, boolean z) {
        int iRound;
        int i = C5772lS.i(j);
        if (i == Integer.MAX_VALUE || (iRound = Math.round(i / this.b0)) <= 0) {
            return 0L;
        }
        long jA = Mf3.a(i, iRound);
        if (!z || AbstractC5848li3.m(j, jA)) {
            return jA;
        }
        return 0L;
    }

    public final long S0(long j, boolean z) {
        int iJ = C5772lS.j(j);
        int iRound = Math.round(iJ * this.b0);
        if (iRound <= 0) {
            return 0L;
        }
        long jA = Mf3.a(iRound, iJ);
        if (!z || AbstractC5848li3.m(j, jA)) {
            return jA;
        }
        return 0L;
    }

    public final long T0(long j, boolean z) {
        int iK = C5772lS.k(j);
        int iRound = Math.round(iK / this.b0);
        if (iRound <= 0) {
            return 0L;
        }
        long jA = Mf3.a(iK, iRound);
        if (!z || AbstractC5848li3.m(j, jA)) {
            return jA;
        }
        return 0L;
    }

    @Override // defpackage.BI0
    public final int b(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.b0) : interfaceC2299Wc1.Z(i);
    }

    @Override // defpackage.BI0
    public final int c(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.b0) : interfaceC2299Wc1.X(i);
    }

    @Override // defpackage.BI0
    public final int g(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.b0) : interfaceC2299Wc1.a0(i);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        long jQ0;
        if (this.c0) {
            jQ0 = Q0(j, true);
            if (C3568dC0.a(jQ0, 0L)) {
                jQ0 = R0(j, true);
                if (C3568dC0.a(jQ0, 0L)) {
                    jQ0 = S0(j, true);
                    if (C3568dC0.a(jQ0, 0L)) {
                        jQ0 = T0(j, true);
                        if (C3568dC0.a(jQ0, 0L)) {
                            jQ0 = Q0(j, false);
                            if (C3568dC0.a(jQ0, 0L)) {
                                jQ0 = R0(j, false);
                                if (C3568dC0.a(jQ0, 0L)) {
                                    jQ0 = S0(j, false);
                                    if (C3568dC0.a(jQ0, 0L)) {
                                        jQ0 = T0(j, false);
                                        if (C3568dC0.a(jQ0, 0L)) {
                                            jQ0 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            jQ0 = R0(j, true);
            if (C3568dC0.a(jQ0, 0L)) {
                jQ0 = Q0(j, true);
                if (C3568dC0.a(jQ0, 0L)) {
                    jQ0 = T0(j, true);
                    if (C3568dC0.a(jQ0, 0L)) {
                        jQ0 = S0(j, true);
                        if (C3568dC0.a(jQ0, 0L)) {
                            jQ0 = R0(j, false);
                            if (C3568dC0.a(jQ0, 0L)) {
                                jQ0 = Q0(j, false);
                                if (C3568dC0.a(jQ0, 0L)) {
                                    jQ0 = T0(j, false);
                                    if (C3568dC0.a(jQ0, 0L)) {
                                        jQ0 = S0(j, false);
                                        if (C3568dC0.a(jQ0, 0L)) {
                                            jQ0 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!C3568dC0.a(jQ0, 0L)) {
            int i = (int) (jQ0 >> 32);
            int i2 = (int) (4294967295L & jQ0);
            if (i < 0 || i2 < 0) {
                Bf3.r("width(" + i + ") and height(" + i2 + ") must be >= 0");
                throw null;
            }
            j = AbstractC5848li3.i(i, i, i2, i2);
        }
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(j);
        return interfaceC3145bd1.q(abstractC4380gE1B.O, abstractC4380gE1B.P, R50.O, new C3940ec(abstractC4380gE1B, 2));
    }

    @Override // defpackage.BI0
    public final int i(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.b0) : interfaceC2299Wc1.e(i);
    }
}
