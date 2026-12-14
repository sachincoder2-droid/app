package defpackage;

/* JADX INFO: renamed from: fm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4257fm1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ ZP Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;
    public final /* synthetic */ InterfaceC0139Bi0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4257fm1(ZP zp, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, int i) {
        super(1);
        this.P = i;
        this.Q = zp;
        this.R = interfaceC0139Bi0;
        this.S = interfaceC0139Bi1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:72:0x013c  */
    /* JADX WARN: Code duplicated, block: B:74:0x005d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[LOOP:0: B:7:0x0032->B:78:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[LOOP:1: B:23:0x0072->B:83:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[LOOP:2: B:42:0x00ce->B:88:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[LOOP:3: B:58:0x010e->B:93:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C4616h70 c4616h70;
        C4616h70 c4616h71;
        B80 b80;
        B80 b81;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.S;
        InterfaceC0139Bi0 interfaceC0139Bi1 = this.R;
        Object obj2 = null;
        ZP zp = this.Q;
        switch (this.P) {
            case 0:
                C5819ld c5819ld = (C5819ld) obj;
                YP yp = (YP) ((C1192Ll1) c5819ld.c()).P;
                boolean zBooleanValue = ((Boolean) zp.c.getValue()).booleanValue();
                C0880Il1 c0880Il1 = C0880Il1.U;
                if (zBooleanValue) {
                    int i = AbstractC2439Xl1.W;
                    for (AbstractC2439Xl1 abstractC2439Xl1 : Z42.h(yp, c0880Il1)) {
                        if (abstractC2439Xl1 instanceof YP) {
                            InterfaceC0139Bi0 interfaceC0139Bi2 = ((YP) abstractC2439Xl1).a0;
                            c4616h71 = interfaceC0139Bi2 != null ? (C4616h70) interfaceC0139Bi2.k(c5819ld) : null;
                            if (c4616h71 != null) {
                                obj2 = c4616h71;
                                if (obj2 == null) {
                                    return (C4616h70) interfaceC0139Bi1.k(c5819ld);
                                }
                                return obj2;
                            }
                        } else if (abstractC2439Xl1 instanceof WP) {
                            ((WP) abstractC2439Xl1).getClass();
                        }
                        if (c4616h71 != null) {
                            obj2 = c4616h71;
                            if (obj2 == null) {
                                return (C4616h70) interfaceC0139Bi1.k(c5819ld);
                            }
                            return obj2;
                        }
                    }
                    if (obj2 == null) {
                        return (C4616h70) interfaceC0139Bi1.k(c5819ld);
                    }
                    return obj2;
                }
                int i2 = AbstractC2439Xl1.W;
                for (AbstractC2439Xl1 abstractC2439Xl2 : Z42.h(yp, c0880Il1)) {
                    if (abstractC2439Xl2 instanceof YP) {
                        InterfaceC0139Bi0 interfaceC0139Bi3 = ((YP) abstractC2439Xl2).Y;
                        c4616h70 = interfaceC0139Bi3 != null ? (C4616h70) interfaceC0139Bi3.k(c5819ld) : null;
                        if (c4616h70 != null) {
                            obj2 = c4616h70;
                            if (obj2 == null) {
                                return (C4616h70) interfaceC0139Bi0.k(c5819ld);
                            }
                            return obj2;
                        }
                    } else if (abstractC2439Xl2 instanceof WP) {
                        ((WP) abstractC2439Xl2).getClass();
                    }
                    if (c4616h70 != null) {
                        obj2 = c4616h70;
                        if (obj2 == null) {
                            return (C4616h70) interfaceC0139Bi0.k(c5819ld);
                        }
                        return obj2;
                    }
                }
                if (obj2 == null) {
                    return (C4616h70) interfaceC0139Bi0.k(c5819ld);
                }
                return obj2;
            default:
                C5819ld c5819ld2 = (C5819ld) obj;
                YP yp2 = (YP) ((C1192Ll1) c5819ld2.a()).P;
                boolean zBooleanValue2 = ((Boolean) zp.c.getValue()).booleanValue();
                C0880Il1 c0880Il2 = C0880Il1.U;
                if (zBooleanValue2) {
                    int i3 = AbstractC2439Xl1.W;
                    for (AbstractC2439Xl1 abstractC2439Xl3 : Z42.h(yp2, c0880Il2)) {
                        if (abstractC2439Xl3 instanceof YP) {
                            InterfaceC0139Bi0 interfaceC0139Bi4 = ((YP) abstractC2439Xl3).b0;
                            b81 = interfaceC0139Bi4 != null ? (B80) interfaceC0139Bi4.k(c5819ld2) : null;
                            if (b81 != null) {
                                obj2 = b81;
                                if (obj2 == null) {
                                    return (B80) interfaceC0139Bi1.k(c5819ld2);
                                }
                                return obj2;
                            }
                        } else if (abstractC2439Xl3 instanceof WP) {
                            ((WP) abstractC2439Xl3).getClass();
                        }
                        if (b81 != null) {
                            obj2 = b81;
                            if (obj2 == null) {
                                return (B80) interfaceC0139Bi1.k(c5819ld2);
                            }
                            return obj2;
                        }
                    }
                    if (obj2 == null) {
                        return (B80) interfaceC0139Bi1.k(c5819ld2);
                    }
                    return obj2;
                }
                int i4 = AbstractC2439Xl1.W;
                for (AbstractC2439Xl1 abstractC2439Xl4 : Z42.h(yp2, c0880Il2)) {
                    if (abstractC2439Xl4 instanceof YP) {
                        InterfaceC0139Bi0 interfaceC0139Bi5 = ((YP) abstractC2439Xl4).Z;
                        b80 = interfaceC0139Bi5 != null ? (B80) interfaceC0139Bi5.k(c5819ld2) : null;
                        if (b80 != null) {
                            obj2 = b80;
                            if (obj2 == null) {
                                return (B80) interfaceC0139Bi0.k(c5819ld2);
                            }
                            return obj2;
                        }
                    } else if (abstractC2439Xl4 instanceof WP) {
                        ((WP) abstractC2439Xl4).getClass();
                    }
                    if (b80 != null) {
                        obj2 = b80;
                        if (obj2 == null) {
                            return (B80) interfaceC0139Bi0.k(c5819ld2);
                        }
                        return obj2;
                    }
                }
                if (obj2 == null) {
                    return (B80) interfaceC0139Bi0.k(c5819ld2);
                }
                return obj2;
        }
    }
}
