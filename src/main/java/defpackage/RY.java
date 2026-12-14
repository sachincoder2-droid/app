package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RY extends AbstractC4526gm2 implements InterfaceC2232Vl2 {
    public final InterfaceC0035Ai0 P;
    public final InterfaceC1484Og2 Q;
    public PY R = new PY();

    public RY(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC1484Og2 interfaceC1484Og2) {
        this.P = interfaceC0035Ai0;
        this.Q = interfaceC1484Og2;
    }

    @Override // defpackage.InterfaceC4258fm2
    public final AbstractC5061im2 d() {
        return this.R;
    }

    @Override // defpackage.InterfaceC4258fm2
    public final void f(AbstractC5061im2 abstractC5061im2) {
        this.R = (PY) abstractC5061im2;
    }

    @Override // defpackage.InterfaceC2232Vl2
    public final Object getValue() {
        InterfaceC0139Bi0 interfaceC0139Bi0F = AbstractC0757Hg2.k().f();
        if (interfaceC0139Bi0F != null) {
            interfaceC0139Bi0F.k(this);
        }
        AbstractC0133Bg2 abstractC0133Bg2K = AbstractC0757Hg2.k();
        return h((PY) AbstractC0757Hg2.j(this.R, abstractC0133Bg2K), abstractC0133Bg2K, true, this.P).f;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x00a4 A[EDGE_INSN: B:119:0x00a4->B:34:0x00a4 BREAK  A[LOOP:1: B:18:0x004b->B:33:0x009d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x009d A[Catch: all -> 0x003a, LOOP:1: B:18:0x004b->B:33:0x009d, LOOP_END, TryCatch #2 {all -> 0x003a, blocks: (B:10:0x0025, B:12:0x0031, B:15:0x003d, B:18:0x004b, B:20:0x005e, B:22:0x006a, B:24:0x0074, B:26:0x008a, B:29:0x0091, B:33:0x009d, B:34:0x00a4), top: B:113:0x0025 }] */
    public final PY h(PY py, AbstractC0133Bg2 abstractC0133Bg2, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0) {
        int i;
        InterfaceC1484Og2 interfaceC1484Og2;
        int i2;
        PY py2 = py;
        if (!py2.c(this, abstractC0133Bg2)) {
            C2431Xj1 c2431Xj1 = new C2431Xj1();
            C2231Vl1 c2231Vl1 = AbstractC1588Pg2.a;
            C3033bC0 c3033bC0 = (C3033bC0) c2231Vl1.i();
            if (c3033bC0 == null) {
                i = 0;
                c3033bC0 = new C3033bC0(0);
                c2231Vl1.x(c3033bC0);
            } else {
                i = 0;
            }
            C3033bC0 c3033bC1 = c3033bC0;
            int i3 = c3033bC1.a;
            C8266uk1 c8266uk1C = T03.c();
            int i4 = c8266uk1C.Q;
            if (i4 > 0) {
                Object[] objArr = c8266uk1C.O;
                int i5 = i;
                do {
                    ((C7371rQ) objArr[i5]).b();
                    i5++;
                } while (i5 < i4);
            }
            try {
                c3033bC1.a = i3 + 1;
                Object objD = E03.d(new QY(this, c3033bC1, c2431Xj1, i3, 0), interfaceC0035Ai0);
                c3033bC1.a = i3;
                int i6 = c8266uk1C.Q;
                if (i6 > 0) {
                    Object[] objArr2 = c8266uk1C.O;
                    do {
                        ((C7371rQ) objArr2[i]).a();
                        i++;
                    } while (i < i6);
                }
                Object obj = AbstractC0757Hg2.b;
                synchronized (obj) {
                    try {
                        AbstractC0133Bg2 abstractC0133Bg2K = AbstractC0757Hg2.k();
                        Object obj2 = py2.f;
                        if (obj2 == PY.h || (interfaceC1484Og2 = this.Q) == null || !interfaceC1484Og2.c(objD, obj2)) {
                            PY py3 = this.R;
                            synchronized (obj) {
                                AbstractC5061im2 abstractC5061im2M = AbstractC0757Hg2.m(py3, this);
                                abstractC5061im2M.a(py3);
                                abstractC5061im2M.a = abstractC0133Bg2K.d();
                                py2 = (PY) abstractC5061im2M;
                                py2.e = c2431Xj1;
                                py2.g = py2.d(this, abstractC0133Bg2K);
                                py2.f = objD;
                            }
                            return py2;
                        }
                        py2.e = c2431Xj1;
                        py2.g = py2.d(this, abstractC0133Bg2K);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C3033bC0 c3033bC2 = (C3033bC0) AbstractC1588Pg2.a.i();
                if (c3033bC2 != null && c3033bC2.a == 0) {
                    AbstractC0757Hg2.k().m();
                    synchronized (obj) {
                        AbstractC0133Bg2 abstractC0133Bg2K2 = AbstractC0757Hg2.k();
                        py2.c = abstractC0133Bg2K2.d();
                        py2.d = abstractC0133Bg2K2.h();
                    }
                }
                return py2;
            } catch (Throwable th2) {
                int i7 = c8266uk1C.Q;
                if (i7 > 0) {
                    Object[] objArr3 = c8266uk1C.O;
                    do {
                        ((C7371rQ) objArr3[i]).a();
                        i++;
                    } while (i < i7);
                }
                throw th2;
            }
        }
        if (z) {
            C8266uk1 c8266uk1C2 = T03.c();
            int i8 = c8266uk1C2.Q;
            if (i8 > 0) {
                Object[] objArr4 = c8266uk1C2.O;
                int i9 = 0;
                do {
                    ((C7371rQ) objArr4[i9]).b();
                    i9++;
                } while (i9 < i8);
            }
            try {
                C2431Xj1 c2431Xj2 = py2.e;
                C2231Vl1 c2231Vl2 = AbstractC1588Pg2.a;
                C3033bC0 c3033bC3 = (C3033bC0) c2231Vl2.i();
                if (c3033bC3 == null) {
                    c3033bC3 = new C3033bC0(0);
                    c2231Vl2.x(c3033bC3);
                }
                int i10 = c3033bC3.a;
                Object[] objArr5 = c2431Xj2.b;
                int[] iArr = c2431Xj2.c;
                long[] jArr = c2431Xj2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j = jArr[i11];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i11 != length) {
                                break;
                                break;
                            }
                            i11++;
                        } else {
                            int i12 = 8;
                            int i13 = 8 - ((~(i11 - length)) >>> 31);
                            int i14 = 0;
                            while (i14 < i13) {
                                if ((j & 255) < 128) {
                                    int i15 = (i11 << 3) + i14;
                                    InterfaceC4258fm2 interfaceC4258fm2 = (InterfaceC4258fm2) objArr5[i15];
                                    c3033bC3.a = i10 + iArr[i15];
                                    InterfaceC0139Bi0 interfaceC0139Bi0F = abstractC0133Bg2.f();
                                    if (interfaceC0139Bi0F != null) {
                                        interfaceC0139Bi0F.k(interfaceC4258fm2);
                                    }
                                    i2 = 8;
                                } else {
                                    i2 = i12;
                                }
                                j >>= i2;
                                i14++;
                                i12 = i2;
                            }
                            if (i13 != i12) {
                                break;
                            }
                            if (i11 != length) {
                                break;
                            }
                            i11++;
                        }
                    }
                }
                c3033bC3.a = i10;
                int i16 = c8266uk1C2.Q;
                if (i16 > 0) {
                    Object[] objArr6 = c8266uk1C2.O;
                    int i17 = 0;
                    do {
                        ((C7371rQ) objArr6[i17]).a();
                        i17++;
                    } while (i17 < i16);
                }
            } catch (Throwable th3) {
                int i18 = c8266uk1C2.Q;
                if (i18 > 0) {
                    Object[] objArr7 = c8266uk1C2.O;
                    int i19 = 0;
                    do {
                        ((C7371rQ) objArr7[i19]).a();
                        i19++;
                    } while (i19 < i18);
                }
                throw th3;
            }
        }
        return py2;
    }

    public final PY i() {
        AbstractC0133Bg2 abstractC0133Bg2K = AbstractC0757Hg2.k();
        return h((PY) AbstractC0757Hg2.j(this.R, abstractC0133Bg2K), abstractC0133Bg2K, false, this.P);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        PY py = (PY) AbstractC0757Hg2.i(this.R);
        sb.append(py.c(this, AbstractC0757Hg2.k()) ? String.valueOf(py.f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
