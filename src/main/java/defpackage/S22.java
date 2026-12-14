package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class S22 {
    public final /* synthetic */ int a;

    public /* synthetic */ S22(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    public final R22 a(InterfaceC5400k32 interfaceC5400k32) {
        Q22 q22B;
        Q22 q22;
        Q22 q23;
        boolean z;
        R22 r22A;
        switch (this.a) {
            case 0:
                return new R22(interfaceC5400k32.e().a(interfaceC5400k32.e().c), interfaceC5400k32.j().a(interfaceC5400k32.j().d), interfaceC5400k32.k() == 1);
            case 1:
                return Ih3.a(interfaceC5400k32, Ki3.c0);
            case 2:
                return Ih3.a(interfaceC5400k32, Rg3.b0);
            default:
                R22 r22C = interfaceC5400k32.c();
                if (r22C == null) {
                    return Ih3.a(interfaceC5400k32, Ki3.c0);
                }
                boolean zA = interfaceC5400k32.a();
                Q22 q24 = r22C.b;
                Q22 q25 = r22C.a;
                if (zA) {
                    q22B = Ih3.b(interfaceC5400k32, interfaceC5400k32.e(), q25);
                    q22 = q22B;
                    q23 = q24;
                    q24 = q25;
                } else {
                    q22B = Ih3.b(interfaceC5400k32, interfaceC5400k32.j(), q24);
                    q22 = q25;
                    q23 = q22B;
                }
                if (!AbstractC2894ag3.b(q22B, q24)) {
                    boolean z2 = true;
                    if (interfaceC5400k32.k() != 1 && (interfaceC5400k32.k() != 3 || q22.b <= q23.b)) {
                        z2 = false;
                    }
                    r22C = new R22(q22, q23, z2);
                    boolean z3 = false;
                    Q22 q26 = r22C.a;
                    long j = q26.c;
                    Q22 q27 = r22C.b;
                    if (j != q27.c) {
                        boolean z4 = r22C.c;
                        if ((z4 ? q26 : q27).b == 0) {
                            if (z4) {
                                q26 = q27;
                            }
                            if (interfaceC5400k32.d().f.a.a.O.length() != q26.b) {
                                z = false;
                            } else {
                                C4696hQ1 c4696hQ1 = new C4696hQ1();
                                c4696hQ1.O = true;
                                interfaceC5400k32.l(new C4591h20(c4696hQ1, 2));
                                z = c4696hQ1.O;
                            }
                        } else {
                            z = false;
                        }
                    } else if (q26.b == q27.b) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        String str = interfaceC5400k32.b().f.a.a.O;
                        if (interfaceC5400k32.m() <= 1 && interfaceC5400k32.c() != null) {
                            if (!(str.length() == 0)) {
                                N22 n22B = interfaceC5400k32.b();
                                String str2 = n22B.f.a.a.O;
                                int length = str2.length();
                                int i = n22B.c;
                                if (i == 0) {
                                    int iA = AbstractC4882i63.a(0, str2);
                                    r22A = interfaceC5400k32.a() ? R22.a(r22C, Ih3.d(r22C.a, n22B, iA), null, true, 2) : R22.a(r22C, null, Ih3.d(r22C.b, n22B, iA), false, 1);
                                } else if (i == length) {
                                    int iC = AbstractC4882i63.c(length, str2);
                                    r22A = interfaceC5400k32.a() ? R22.a(r22C, Ih3.d(r22C.a, n22B, iC), null, false, 2) : R22.a(r22C, null, Ih3.d(r22C.b, n22B, iC), true, 1);
                                } else {
                                    R22 r22C2 = interfaceC5400k32.c();
                                    if (r22C2 != null && r22C2.c) {
                                        z3 = true;
                                    }
                                    int iC2 = interfaceC5400k32.a() ^ z3 ? AbstractC4882i63.c(i, str2) : AbstractC4882i63.a(i, str2);
                                    r22A = interfaceC5400k32.a() ? R22.a(r22C, Ih3.d(r22C.a, n22B, iC2), null, z3, 2) : R22.a(r22C, null, Ih3.d(r22C.b, n22B, iC2), z3, 1);
                                }
                                r22C = r22A;
                            }
                        }
                    }
                }
                return r22C;
        }
    }
}
