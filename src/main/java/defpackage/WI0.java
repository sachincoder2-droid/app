package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WI0 implements InterfaceC3998eo2 {
    public final /* synthetic */ XI0 a;
    public final /* synthetic */ Object b;

    public WI0(XI0 xi0, Object obj) {
        this.a = xi0;
        this.b = obj;
    }

    @Override // defpackage.InterfaceC3998eo2
    public final void a() {
        XI0 xi0 = this.a;
        xi0.b();
        HI0 hi0 = (HI0) xi0.X.remove(this.b);
        if (hi0 != null) {
            if (xi0.c0 <= 0) {
                throw new IllegalStateException("No pre-composed items to dispose".toString());
            }
            HI0 hi1 = xi0.O;
            int iIndexOf = hi1.p().indexOf(hi0);
            int size = hi1.p().size();
            int i = xi0.c0;
            if (iIndexOf < size - i) {
                throw new IllegalStateException("Item is not in pre-composed item range".toString());
            }
            xi0.b0++;
            xi0.c0 = i - 1;
            int size2 = (hi1.p().size() - xi0.c0) - xi0.b0;
            hi1.Z = true;
            hi1.I(iIndexOf, size2, 1);
            hi1.Z = false;
            xi0.a(size2);
        }
    }

    @Override // defpackage.InterfaceC3998eo2
    public final int b() {
        HI0 hi0 = (HI0) this.a.X.get(this.b);
        if (hi0 != null) {
            return hi0.n().size();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [Fa1] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [ai1] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [ai1] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // defpackage.InterfaceC3998eo2
    public final void c(C0524Fa1 c0524Fa1) {
        C8711wQ c8711wQ;
        AbstractC2902ai1 abstractC2902ai1;
        EnumC2779aF2 enumC2779aF2;
        HI0 hi0 = (HI0) this.a.X.get(this.b);
        if (hi0 == null || (c8711wQ = hi0.k0) == null || (abstractC2902ai1 = (AbstractC2902ai1) c8711wQ.f) == null) {
            return;
        }
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.O;
        if (!abstractC2902ai2.a0) {
            Cf3.d("visitSubtreeIf called on an unattached node");
            throw null;
        }
        C8266uk1 c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
        AbstractC2902ai1 abstractC2902ai3 = abstractC2902ai2.T;
        if (abstractC2902ai3 == null) {
            S03.a(c8266uk1, abstractC2902ai2);
        } else {
            c8266uk1.c(abstractC2902ai3);
        }
        while (c8266uk1.m()) {
            AbstractC2902ai1 abstractC2902ai4 = (AbstractC2902ai1) c8266uk1.o(c8266uk1.Q - 1);
            if ((abstractC2902ai4.R & 262144) != 0) {
                AbstractC2902ai1 abstractC2902ai5 = abstractC2902ai4;
                while (true) {
                    if (abstractC2902ai5 != null) {
                        if ((abstractC2902ai5.Q & 262144) != 0) {
                            ?? c8266uk2 = 0;
                            ?? B = abstractC2902ai5;
                            while (B != 0) {
                                if (B instanceof InterfaceC3047bF2) {
                                    InterfaceC3047bF2 interfaceC3047bF2 = (InterfaceC3047bF2) B;
                                    boolean zEquals = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode".equals(interfaceC3047bF2.s());
                                    EnumC2779aF2 enumC2779aF3 = EnumC2779aF2.P;
                                    if (zEquals) {
                                        c0524Fa1.k(interfaceC3047bF2);
                                        enumC2779aF2 = enumC2779aF3;
                                    } else {
                                        enumC2779aF2 = EnumC2779aF2.O;
                                    }
                                    if (enumC2779aF2 != EnumC2779aF2.Q) {
                                        if (enumC2779aF2 == enumC2779aF3) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((B.Q & 262144) != 0 && (B instanceof AbstractC5260jY)) {
                                    AbstractC2902ai1 abstractC2902ai6 = ((AbstractC5260jY) B).c0;
                                    int i = 0;
                                    B = B;
                                    c8266uk2 = c8266uk2;
                                    while (abstractC2902ai6 != null) {
                                        if ((abstractC2902ai6.Q & 262144) != 0) {
                                            i++;
                                            c8266uk2 = c8266uk2;
                                            if (i == 1) {
                                                B = abstractC2902ai6;
                                            } else {
                                                if (c8266uk2 == 0) {
                                                    c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
                                                }
                                                if (B != 0) {
                                                    c8266uk2.c(B);
                                                    B = 0;
                                                }
                                                c8266uk2.c(abstractC2902ai6);
                                            }
                                        }
                                        abstractC2902ai6 = abstractC2902ai6.T;
                                        B = B;
                                        c8266uk2 = c8266uk2;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                B = S03.b(c8266uk2);
                            }
                        }
                        abstractC2902ai5 = abstractC2902ai5.T;
                    }
                }
            }
            S03.a(c8266uk1, abstractC2902ai4);
        }
    }

    @Override // defpackage.InterfaceC3998eo2
    public final void d(int i, long j) {
        XI0 xi0 = this.a;
        HI0 hi0 = (HI0) xi0.X.get(this.b);
        if (hi0 == null || !hi0.E()) {
            return;
        }
        int size = hi0.n().size();
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index (" + i + ") is out of bound of [0, " + size + ')');
        }
        if (!(!hi0.F())) {
            throw new IllegalArgumentException("Pre-measure called on node that is not placed".toString());
        }
        HI0 hi1 = xi0.O;
        hi1.Z = true;
        ((C6608oa) KI0.a(hi0)).q((HI0) hi0.n().get(i), j);
        hi1.Z = false;
    }
}
