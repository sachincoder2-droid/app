package defpackage;

import androidx.compose.ui.focus.b;

/* JADX INFO: renamed from: Hf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0751Hf0 extends AbstractC2902ai1 implements InterfaceC9247yQ, InterfaceC0376Dp1, InterfaceC3972ei1 {
    public boolean b0;
    public boolean c0;
    public EnumC0647Gf0 d0;

    public static final boolean S0(C0751Hf0 c0751Hf0) {
        AbstractC2902ai1 abstractC2902ai1 = c0751Hf0.O;
        if (!abstractC2902ai1.a0) {
            Cf3.d("visitSubtreeIf called on an unattached node");
            throw null;
        }
        C8266uk1 c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.T;
        if (abstractC2902ai2 == null) {
            S03.a(c8266uk1, abstractC2902ai1);
        } else {
            c8266uk1.c(abstractC2902ai2);
        }
        while (c8266uk1.m()) {
            AbstractC2902ai1 abstractC2902ai3 = (AbstractC2902ai1) c8266uk1.o(c8266uk1.Q - 1);
            if ((abstractC2902ai3.R & 1024) != 0) {
                for (AbstractC2902ai1 abstractC2902ai4 = abstractC2902ai3; abstractC2902ai4 != null; abstractC2902ai4 = abstractC2902ai4.T) {
                    if ((abstractC2902ai4.Q & 1024) != 0) {
                        C8266uk1 c8266uk2 = null;
                        AbstractC2902ai1 abstractC2902ai1B = abstractC2902ai4;
                        while (abstractC2902ai1B != null) {
                            if (abstractC2902ai1B instanceof C0751Hf0) {
                                C0751Hf0 c0751Hf1 = (C0751Hf0) abstractC2902ai1B;
                                if (c0751Hf1.d0 != null) {
                                    int iOrdinal = c0751Hf1.R0().ordinal();
                                    if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                        return true;
                                    }
                                    if (iOrdinal == 3) {
                                        return false;
                                    }
                                    throw new C6288nN();
                                }
                            } else if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                int i = 0;
                                for (AbstractC2902ai1 abstractC2902ai5 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai5 != null; abstractC2902ai5 = abstractC2902ai5.T) {
                                    if ((abstractC2902ai5.Q & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            abstractC2902ai1B = abstractC2902ai5;
                                        } else {
                                            if (c8266uk2 == null) {
                                                c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (abstractC2902ai1B != null) {
                                                c8266uk2.c(abstractC2902ai1B);
                                                abstractC2902ai1B = null;
                                            }
                                            c8266uk2.c(abstractC2902ai5);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC2902ai1B = S03.b(c8266uk2);
                        }
                    }
                }
            }
            S03.a(c8266uk1, abstractC2902ai3);
        }
        return false;
    }

    public static final boolean T0(C0751Hf0 c0751Hf0) {
        C8711wQ c8711wQ;
        AbstractC2902ai1 abstractC2902ai1 = c0751Hf0.O;
        if (!abstractC2902ai1.a0) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.S;
        HI0 hi0H = S03.h(c0751Hf0);
        while (hi0H != null) {
            if ((((AbstractC2902ai1) hi0H.k0.f).R & 1024) != 0) {
                while (abstractC2902ai2 != null) {
                    if ((abstractC2902ai2.Q & 1024) != 0) {
                        AbstractC2902ai1 abstractC2902ai1B = abstractC2902ai2;
                        C8266uk1 c8266uk1 = null;
                        while (abstractC2902ai1B != null) {
                            if (abstractC2902ai1B instanceof C0751Hf0) {
                                C0751Hf0 c0751Hf1 = (C0751Hf0) abstractC2902ai1B;
                                if (c0751Hf1.d0 != null) {
                                    int iOrdinal = c0751Hf1.R0().ordinal();
                                    if (iOrdinal == 0) {
                                        return false;
                                    }
                                    if (iOrdinal == 1) {
                                        return true;
                                    }
                                    if (iOrdinal == 2 || iOrdinal == 3) {
                                        return false;
                                    }
                                    throw new C6288nN();
                                }
                            } else if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                int i = 0;
                                for (AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai3 != null; abstractC2902ai3 = abstractC2902ai3.T) {
                                    if ((abstractC2902ai3.Q & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            abstractC2902ai1B = abstractC2902ai3;
                                        } else {
                                            if (c8266uk1 == null) {
                                                c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (abstractC2902ai1B != null) {
                                                c8266uk1.c(abstractC2902ai1B);
                                                abstractC2902ai1B = null;
                                            }
                                            c8266uk1.c(abstractC2902ai3);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC2902ai1B = S03.b(c8266uk1);
                        }
                    }
                    abstractC2902ai2 = abstractC2902ai2.S;
                }
            }
            hi0H = hi0H.s();
            abstractC2902ai2 = (hi0H == null || (c8711wQ = hi0H.k0) == null) ? null : (C2568Yr2) c8711wQ.e;
        }
        return false;
    }

    @Override // defpackage.AbstractC2902ai1
    public final boolean F0() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002e  */
    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
        int iOrdinal = R0().ordinal();
        if (iOrdinal == 0) {
            ((b) ((C6608oa) S03.i(this)).getFocusOwner()).a(8, true, false);
            L83.t(this);
        } else if (iOrdinal == 1) {
            C7416rb c7416rbV = L83.v(this);
            try {
                if (c7416rbV.P) {
                    C7416rb.d(c7416rbV);
                }
                c7416rbV.P = true;
                V0(EnumC0647Gf0.Q);
                C7416rb.f(c7416rbV);
            } catch (Throwable th) {
                C7416rb.f(c7416rbV);
                throw th;
            }
        } else if (iOrdinal == 2) {
            ((b) ((C6608oa) S03.i(this)).getFocusOwner()).a(8, true, false);
            L83.t(this);
        }
        this.d0 = null;
    }

    @Override // defpackage.InterfaceC0376Dp1
    public final void O() {
        EnumC0647Gf0 enumC0647Gf0R0 = R0();
        U0();
        if (enumC0647Gf0R0 != R0()) {
            AbstractC9445z83.c(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [ai1] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [ai1] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [uk1] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final C9581zf0 Q0() {
        C8711wQ c8711wQ;
        C9581zf0 c9581zf0 = new C9581zf0();
        c9581zf0.a = true;
        C0335Df0 c0335Df0 = C0335Df0.b;
        c9581zf0.b = c0335Df0;
        c9581zf0.c = c0335Df0;
        c9581zf0.d = c0335Df0;
        c9581zf0.e = c0335Df0;
        c9581zf0.f = c0335Df0;
        c9581zf0.g = c0335Df0;
        c9581zf0.h = c0335Df0;
        c9581zf0.i = c0335Df0;
        c9581zf0.j = Z80.o0;
        c9581zf0.k = Z80.p0;
        AbstractC2902ai1 abstractC2902ai1 = this.O;
        if (!abstractC2902ai1.a0) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        HI0 hi0H = S03.h(this);
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1;
        loop0: while (hi0H != null) {
            if ((((AbstractC2902ai1) hi0H.k0.f).R & 3072) != 0) {
                while (abstractC2902ai2 != null) {
                    int i = abstractC2902ai2.Q;
                    if ((i & 3072) != 0) {
                        if (abstractC2902ai2 != abstractC2902ai1 && (i & 1024) != 0) {
                            break loop0;
                        }
                        if ((i & 2048) != 0) {
                            ?? B = abstractC2902ai2;
                            ?? c8266uk1 = 0;
                            while (B != 0) {
                                if (B instanceof InterfaceC0127Bf0) {
                                    ((InterfaceC0127Bf0) B).X(c9581zf0);
                                } else if ((B.Q & 2048) != 0 && (B instanceof AbstractC5260jY)) {
                                    AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) B).c0;
                                    int i2 = 0;
                                    B = B;
                                    c8266uk1 = c8266uk1;
                                    while (abstractC2902ai3 != null) {
                                        if ((abstractC2902ai3.Q & 2048) != 0) {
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
        return c9581zf0;
    }

    public final EnumC0647Gf0 R0() {
        EnumC0647Gf0 enumC0647Gf0;
        HI0 hi0;
        InterfaceC1443Nw1 interfaceC1443Nw1;
        InterfaceC9045xf0 focusOwner;
        AbstractC0472En1 abstractC0472En1 = this.O.V;
        C7416rb c7416rb = (abstractC0472En1 == null || (hi0 = abstractC0472En1.Z) == null || (interfaceC1443Nw1 = hi0.W) == null || (focusOwner = ((C6608oa) interfaceC1443Nw1).getFocusOwner()) == null) ? null : ((b) focusOwner).h;
        if (c7416rb != null && (enumC0647Gf0 = (EnumC0647Gf0) ((C4249fk1) c7416rb.Q).e(this)) != null) {
            return enumC0647Gf0;
        }
        EnumC0647Gf0 enumC0647Gf1 = this.d0;
        return enumC0647Gf1 == null ? EnumC0647Gf0.Q : enumC0647Gf1;
    }

    public final void U0() {
        EnumC0647Gf0 enumC0647Gf0 = this.d0;
        if (enumC0647Gf0 == null) {
            if (!(!(enumC0647Gf0 != null))) {
                throw new IllegalStateException("Re-initializing focus target node.".toString());
            }
            C7416rb c7416rbV = L83.v(this);
            try {
                if (c7416rbV.P) {
                    C7416rb.d(c7416rbV);
                }
                c7416rbV.P = true;
                V0((T0(this) && S0(this)) ? EnumC0647Gf0.P : EnumC0647Gf0.Q);
                C7416rb.f(c7416rbV);
            } catch (Throwable th) {
                C7416rb.f(c7416rbV);
                throw th;
            }
        }
        int iOrdinal = R0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 2) {
            C5766lQ1 c5766lQ1 = new C5766lQ1();
            N73.c(this, new C1458Oa0(1, c5766lQ1, this));
            Object obj = c5766lQ1.O;
            if ((obj == null ? null : (InterfaceC9313yf0) obj).a()) {
                return;
            }
            ((b) ((C6608oa) S03.i(this)).getFocusOwner()).a(8, true, true);
        }
    }

    public final void V0(EnumC0647Gf0 enumC0647Gf0) {
        ((C4249fk1) L83.v(this).Q).i(this, enumC0647Gf0);
    }
}
