package defpackage;

import java.util.HashSet;

/* JADX INFO: renamed from: di1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3705di1 {
    public final InterfaceC1443Nw1 a;
    public final C8266uk1 b = new C8266uk1(new C1617Po[16]);
    public final C8266uk1 c = new C8266uk1(new HM1[16]);
    public final C8266uk1 d = new C8266uk1(new HI0[16]);
    public final C8266uk1 e = new C8266uk1(new HM1[16]);
    public boolean f;

    public C3705di1(InterfaceC1443Nw1 interfaceC1443Nw1) {
        this.a = interfaceC1443Nw1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [ai1] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [ai1] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static void b(AbstractC2902ai1 abstractC2902ai1, HM1 hm1, HashSet hashSet) {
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
            if ((abstractC2902ai4.R & 32) != 0) {
                AbstractC2902ai1 abstractC2902ai5 = abstractC2902ai4;
                while (true) {
                    if (abstractC2902ai5 != null) {
                        if ((abstractC2902ai5.Q & 32) != 0) {
                            ?? c8266uk2 = 0;
                            ?? B = abstractC2902ai5;
                            while (B != 0) {
                                if (B instanceof InterfaceC3972ei1) {
                                    InterfaceC3972ei1 interfaceC3972ei1 = (InterfaceC3972ei1) B;
                                    if (interfaceC3972ei1 instanceof C1617Po) {
                                        C1617Po c1617Po = (C1617Po) interfaceC3972ei1;
                                        if ((c1617Po.b0 instanceof InterfaceC3437ci1) && c1617Po.d0.contains(hm1)) {
                                            hashSet.add(interfaceC3972ei1);
                                        }
                                    }
                                    if (!(!interfaceC3972ei1.l().a(hm1))) {
                                        break;
                                    }
                                } else if ((B.Q & 32) != 0 && (B instanceof AbstractC5260jY)) {
                                    AbstractC2902ai1 abstractC2902ai6 = ((AbstractC5260jY) B).c0;
                                    int i = 0;
                                    B = B;
                                    c8266uk2 = c8266uk2;
                                    while (abstractC2902ai6 != null) {
                                        if ((abstractC2902ai6.Q & 32) != 0) {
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

    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        QA0 qa0 = new QA0(this, 16);
        C8266uk1 c8266uk1 = ((C6608oa) this.a).e1;
        if (c8266uk1.i(qa0)) {
            return;
        }
        c8266uk1.c(qa0);
    }
}
