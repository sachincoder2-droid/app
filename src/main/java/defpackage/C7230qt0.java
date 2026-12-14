package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: qt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7230qt0 implements InterfaceC0145Bj2 {
    public final WU O;
    public final InterfaceC6031mP2 P;
    public final InterfaceC0139Bi0 Q;
    public final InterfaceC0139Bi0 R;
    public final InterfaceC0139Bi0 S;
    public final InterfaceC0035Ai0 T;
    public final long U;
    public final InterfaceC0139Bi0 V;
    public final C0772Hk1 W;
    public final AtomicInteger X;
    public volatile C4420gO1 Y;
    public volatile boolean Z;
    public volatile long a0;
    public volatile String b0;

    public C7230qt0(WU wu, InterfaceC6031mP2 interfaceC6031mP2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, C2862aa1 c2862aa1, int i) {
        C6724p01 c6724p01 = C6724p01.p0;
        C5622kt0 c5622kt0 = C5622kt0.W;
        InterfaceC0139Bi0 interfaceC0139Bi2 = (i & 128) != 0 ? C0283Cs0.T : c2862aa1;
        this.O = wu;
        this.P = interfaceC6031mP2;
        this.Q = interfaceC0139Bi0;
        this.R = c6724p01;
        this.S = interfaceC0139Bi1;
        this.T = c5622kt0;
        this.U = 1500L;
        this.V = interfaceC0139Bi2;
        this.W = AbstractC9162y53.a();
        this.X = new AtomicInteger();
        this.b0 = "";
    }

    @Override // defpackage.InterfaceC0145Bj2
    public final void a() {
        if (this.Z) {
            return;
        }
        AbstractC5030if3.f(this.O, AbstractC5651l00.b, 0, new C6962pt0(this, null), 2);
    }

    @Override // defpackage.InterfaceC0145Bj2
    public final void b() {
        this.X.incrementAndGet();
        C4420gO1 c4420gO1 = this.Y;
        if (c4420gO1 != null) {
            c4420gO1.d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0115 A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:13:0x003d, B:56:0x013e, B:45:0x010f, B:47:0x0115, B:49:0x011d, B:53:0x0128, B:59:0x0148), top: B:70:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:49:0x011d A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:13:0x003d, B:56:0x013e, B:45:0x010f, B:47:0x0115, B:49:0x011d, B:53:0x0128, B:59:0x0148), top: B:70:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:55:0x013d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0146  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x013b -> B:56:0x013e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.InterfaceC0145Bj2
    public final java.lang.Object c(java.lang.String r19, defpackage.InterfaceC4174fU r20) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7230qt0.c(java.lang.String, fU):java.lang.Object");
    }

    @Override // defpackage.InterfaceC0145Bj2
    public final void close() {
        this.Z = true;
        C4420gO1 c4420gO1 = this.Y;
        if (c4420gO1 != null) {
            c4420gO1.d();
        }
    }

    public final String d() {
        return ((Number) this.T.a()).longValue() < this.a0 ? this.b0 : "";
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00db  */
    /* JADX WARN: Code duplicated, block: B:43:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x011e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x011f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0124 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x015c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0183  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x015c, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0141 -> B:53:0x0146). Please report as a decompilation issue!!! */
    public final Object e(int i, InterfaceC4174fU interfaceC4174fU, String str, String str2) throws Throwable {
        C5890lt0 c5890lt0;
        C7230qt0 c7230qt0;
        int i2;
        String str3;
        C5890lt0 c5890lt1;
        C7230qt0 c7230qt1;
        int i3;
        String str4;
        C4420gO1 c4420gO1;
        Throwable th;
        C7230qt0 c7230qt2;
        String str5;
        C4696hQ1 c4696hQ1;
        int i4;
        String str6;
        int i5;
        C7095qN2 c7095qN2;
        C0452Ei1 c0452Ei1;
        int i6;
        boolean z;
        String str7;
        int i7;
        C4696hQ1 c4696hQ2;
        Object objH;
        if (interfaceC4174fU instanceof C5890lt0) {
            c5890lt0 = (C5890lt0) interfaceC4174fU;
            int i8 = c5890lt0.Z;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c5890lt0.Z = i8 - Integer.MIN_VALUE;
                c7230qt0 = this;
            } else {
                c7230qt0 = this;
                c5890lt0 = new C5890lt0(c7230qt0, interfaceC4174fU);
            }
        } else {
            c7230qt0 = this;
            c5890lt0 = new C5890lt0(c7230qt0, interfaceC4174fU);
        }
        Object obj = c5890lt0.X;
        XU xu = XU.O;
        int i9 = c5890lt0.Z;
        C4420gO1 c4420gO2 = null;
        int i10 = 2;
        int i11 = 1;
        if (i9 == 0) {
            Gg3.i(obj);
            i2 = i;
            str3 = str2;
            c5890lt1 = c5890lt0;
            c7230qt1 = c7230qt0;
            i3 = 0;
            str4 = str;
            if (i3 < i10) {
                return new C0556Fi1("gave up");
            }
            try {
                c4696hQ2 = new C4696hQ1();
                long jLongValue = ((Number) c7230qt1.T.a()).longValue();
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C6426nt0 c6426nt0 = new C6426nt0(c7230qt1, str4, i2, c4696hQ2, jLongValue, str3, null);
                c5890lt1.R = c7230qt1;
                c5890lt1.S = str4;
                c5890lt1.T = str3;
                c5890lt1.U = c4696hQ2;
                c5890lt1.V = i2;
                c5890lt1.W = i3;
                c5890lt1.Z = i11;
                objH = AbstractC5030if3.h(executorC8203uX, c6426nt0, c5890lt1);
                if (objH == xu) {
                    return xu;
                }
                c7230qt2 = c7230qt1;
                C5890lt0 c5890lt2 = c5890lt1;
                i4 = i2;
                obj = objH;
                str6 = str4;
                c5890lt0 = c5890lt2;
                str5 = str3;
                i5 = i3;
                c4696hQ1 = c4696hQ2;
                c7095qN2 = (C7095qN2) obj;
                c7230qt2.Y = c4420gO2;
                if (c7230qt2.X.get() != i4) {
                    return C0452Ei1.a;
                }
                if (c7230qt2.Z) {
                    return new C0556Fi1("closed");
                }
                c0452Ei1 = C0452Ei1.c;
                if (c7095qN2 == null) {
                    if (c4696hQ1.O) {
                        return c0452Ei1;
                    }
                    return C0452Ei1.b;
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = c7230qt2.R;
                String name = c7230qt2.P.getName();
                int i12 = c7095qN2.a;
                boolean z2 = c4696hQ1.O;
                String strP0 = AbstractC5868ln2.p0(120, c7095qN2.b);
                XU xu2 = xu;
                StringBuilder sbB = AbstractC2868ab2.b("VOICE ", name, " fault=");
                sbB.append(AbstractC7055qD2.u(i12));
                sbB.append(" started=");
                sbB.append(z2);
                sbB.append(" ");
                sbB.append(strP0);
                interfaceC0139Bi0.k(sbB.toString());
                if (c4696hQ1.O) {
                    return c0452Ei1;
                }
                i6 = c7095qN2.a;
                if (i6 == 3) {
                }
                z = true;
                if (c7095qN2.c > 0) {
                    str7 = AbstractC7055qD2.u(i6) + ": " + AbstractC5868ln2.p0(80, c7095qN2.b);
                    if (c7230qt2.d().length() != 0) {
                        z = false;
                    }
                    c7230qt2.a0 = ((Number) c7230qt2.T.a()).longValue() + c7095qN2.c;
                    c7230qt2.b0 = str7;
                    if (z) {
                        InterfaceC0139Bi0 interfaceC0139Bi1 = c7230qt2.R;
                        StringBuilder sbM = AbstractC0094Ax.m("VOICE ", c7230qt2.P.getName(), " standing down for ", c7095qN2.c / ((long) 1000));
                        sbM.append("s: ");
                        sbM.append(str7);
                        interfaceC0139Bi1.k(sbM.toString());
                        c7230qt2.S.k(c7095qN2);
                    }
                }
                int i13 = c7095qN2.a;
                return new C0556Fi1(AbstractC7055qD2.u(i13) + ": " + AbstractC5868ln2.p0(80, c7095qN2.b));
            } catch (Throwable th2) {
                th = th2;
                c4420gO1 = null;
                c7230qt1.Y = c4420gO1;
                throw th;
            }
        }
        if (i9 == 1) {
            i5 = c5890lt0.W;
            i4 = c5890lt0.V;
            c4696hQ1 = c5890lt0.U;
            str5 = c5890lt0.T;
            String str8 = c5890lt0.S;
            c7230qt1 = c5890lt0.R;
            try {
                Gg3.i(obj);
                str6 = str8;
                c7230qt2 = c7230qt1;
                try {
                    c7095qN2 = (C7095qN2) obj;
                    c7230qt2.Y = c4420gO2;
                    if (c7230qt2.X.get() != i4) {
                        return C0452Ei1.a;
                    }
                    if (c7230qt2.Z) {
                        return new C0556Fi1("closed");
                    }
                    c0452Ei1 = C0452Ei1.c;
                    if (c7095qN2 == null) {
                        if (c4696hQ1.O) {
                            return c0452Ei1;
                        }
                        return C0452Ei1.b;
                    }
                    InterfaceC0139Bi0 interfaceC0139Bi2 = c7230qt2.R;
                    String name2 = c7230qt2.P.getName();
                    int i14 = c7095qN2.a;
                    boolean z3 = c4696hQ1.O;
                    String strP1 = AbstractC5868ln2.p0(120, c7095qN2.b);
                    XU xu3 = xu;
                    StringBuilder sbB2 = AbstractC2868ab2.b("VOICE ", name2, " fault=");
                    sbB2.append(AbstractC7055qD2.u(i14));
                    sbB2.append(" started=");
                    sbB2.append(z3);
                    sbB2.append(" ");
                    sbB2.append(strP1);
                    interfaceC0139Bi2.k(sbB2.toString());
                    if (c4696hQ1.O) {
                        return c0452Ei1;
                    }
                    i6 = c7095qN2.a;
                    if (i6 == 3 || i5 != 0) {
                        z = true;
                        if (c7095qN2.c > 0) {
                            str7 = AbstractC7055qD2.u(i6) + ": " + AbstractC5868ln2.p0(80, c7095qN2.b);
                            if (c7230qt2.d().length() != 0 && AbstractC8011tn2.u(c7230qt2.b0, AbstractC7055qD2.q(c7095qN2.a), false)) {
                                z = false;
                            }
                            c7230qt2.a0 = ((Number) c7230qt2.T.a()).longValue() + c7095qN2.c;
                            c7230qt2.b0 = str7;
                            if (z) {
                                InterfaceC0139Bi0 interfaceC0139Bi3 = c7230qt2.R;
                                StringBuilder sbM2 = AbstractC0094Ax.m("VOICE ", c7230qt2.P.getName(), " standing down for ", c7095qN2.c / ((long) 1000));
                                sbM2.append("s: ");
                                sbM2.append(str7);
                                interfaceC0139Bi3.k(sbM2.toString());
                                try {
                                    c7230qt2.S.k(c7095qN2);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                        int i15 = c7095qN2.a;
                        return new C0556Fi1(AbstractC7055qD2.u(i15) + ": " + AbstractC5868ln2.p0(80, c7095qN2.b));
                    }
                    long j = c7230qt2.U;
                    c5890lt0.R = c7230qt2;
                    c5890lt0.S = str6;
                    c5890lt0.T = str5;
                    c5890lt0.U = null;
                    c5890lt0.V = i4;
                    c5890lt0.W = i5;
                    i10 = 2;
                    c5890lt0.Z = 2;
                    xu = xu3;
                    if (R03.b(j, c5890lt0) == xu) {
                        return xu;
                    }
                    i2 = i4;
                    c7230qt1 = c7230qt2;
                    c5890lt1 = c5890lt0;
                    str4 = str6;
                    i7 = 1;
                } catch (Throwable th3) {
                    th = th3;
                    c7230qt1 = c7230qt2;
                    c4420gO1 = null;
                    c7230qt1.Y = c4420gO1;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                c4420gO1 = null;
                c7230qt1.Y = c4420gO1;
                throw th;
            }
        } else {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i5 = c5890lt0.W;
            int i16 = c5890lt0.V;
            String str9 = c5890lt0.T;
            String str10 = c5890lt0.S;
            C7230qt0 c7230qt3 = c5890lt0.R;
            Gg3.i(obj);
            i7 = 1;
            i2 = i16;
            c7230qt1 = c7230qt3;
            c5890lt1 = c5890lt0;
            str4 = str10;
            str5 = str9;
        }
        i3 = i5 + 1;
        i11 = i7;
        str3 = str5;
        c4420gO2 = null;
        if (i3 < i10) {
            return new C0556Fi1("gave up");
        }
        c4696hQ2 = new C4696hQ1();
        long jLongValue2 = ((Number) c7230qt1.T.a()).longValue();
        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
        C6426nt0 c6426nt1 = new C6426nt0(c7230qt1, str4, i2, c4696hQ2, jLongValue2, str3, null);
        c5890lt1.R = c7230qt1;
        c5890lt1.S = str4;
        c5890lt1.T = str3;
        c5890lt1.U = c4696hQ2;
        c5890lt1.V = i2;
        c5890lt1.W = i3;
        c5890lt1.Z = i11;
        objH = AbstractC5030if3.h(executorC8203uX2, c6426nt1, c5890lt1);
        if (objH == xu) {
            return xu;
        }
        c7230qt2 = c7230qt1;
        C5890lt0 c5890lt3 = c5890lt1;
        i4 = i2;
        obj = objH;
        str6 = str4;
        c5890lt0 = c5890lt3;
        str5 = str3;
        i5 = i3;
        c4696hQ1 = c4696hQ2;
        c7095qN2 = (C7095qN2) obj;
        c7230qt2.Y = c4420gO2;
        if (c7230qt2.X.get() != i4) {
            return C0452Ei1.a;
        }
        if (c7230qt2.Z) {
            return new C0556Fi1("closed");
        }
        c0452Ei1 = C0452Ei1.c;
        if (c7095qN2 == null) {
            if (c4696hQ1.O) {
                return c0452Ei1;
            }
            return C0452Ei1.b;
        }
        InterfaceC0139Bi0 interfaceC0139Bi4 = c7230qt2.R;
        String name3 = c7230qt2.P.getName();
        int i17 = c7095qN2.a;
        boolean z4 = c4696hQ1.O;
        String strP2 = AbstractC5868ln2.p0(120, c7095qN2.b);
        XU xu4 = xu;
        StringBuilder sbB3 = AbstractC2868ab2.b("VOICE ", name3, " fault=");
        sbB3.append(AbstractC7055qD2.u(i17));
        sbB3.append(" started=");
        sbB3.append(z4);
        sbB3.append(" ");
        sbB3.append(strP2);
        interfaceC0139Bi4.k(sbB3.toString());
        if (c4696hQ1.O) {
            return c0452Ei1;
        }
        i6 = c7095qN2.a;
        if (i6 == 3) {
        }
        z = true;
        if (c7095qN2.c > 0) {
            str7 = AbstractC7055qD2.u(i6) + ": " + AbstractC5868ln2.p0(80, c7095qN2.b);
            if (c7230qt2.d().length() != 0) {
                z = false;
            }
            c7230qt2.a0 = ((Number) c7230qt2.T.a()).longValue() + c7095qN2.c;
            c7230qt2.b0 = str7;
            if (z) {
                InterfaceC0139Bi0 interfaceC0139Bi5 = c7230qt2.R;
                StringBuilder sbM3 = AbstractC0094Ax.m("VOICE ", c7230qt2.P.getName(), " standing down for ", c7095qN2.c / ((long) 1000));
                sbM3.append("s: ");
                sbM3.append(str7);
                interfaceC0139Bi5.k(sbM3.toString());
                c7230qt2.S.k(c7095qN2);
            }
        }
        int i18 = c7095qN2.a;
        return new C0556Fi1(AbstractC7055qD2.u(i18) + ": " + AbstractC5868ln2.p0(80, c7095qN2.b));
    }
}
