package defpackage;

/* JADX INFO: renamed from: bN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3076bN extends AbstractC4452gW1 {
    public final C4249fk1 l0;

    public C3076bN(C1703Qj1 c1703Qj1, boolean z, float f, C7939tY c7939tY, C8207uY c8207uY) {
        super(c1703Qj1, z, f, c7939tY, c8207uY);
        this.l0 = new C4249fk1();
    }

    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
        this.l0.a();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0058 A[LOOP:0: B:5:0x0012->B:15:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x005b A[EDGE_INSN: B:23:0x005b->B:16:0x005b BREAK  A[LOOP:0: B:5:0x0012->B:15:0x0058], SYNTHETIC] */
    @Override // defpackage.AbstractC4452gW1
    public final void Q0(BK1 bk1, long j, float f) {
        C4249fk1 c4249fk1 = this.l0;
        Object[] objArr = c4249fk1.b;
        Object[] objArr2 = c4249fk1.c;
        long[] jArr = c4249fk1.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j2 = jArr[i];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j2) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            WV1 wv1 = (WV1) objArr2[i4];
                            wv1.k.setValue(Boolean.TRUE);
                            wv1.i.j0(UG2.a);
                        }
                        j2 >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        boolean z = this.c0;
        WV1 wv2 = new WV1(z ? new C1935Sp1(bk1.a) : null, f, z);
        c4249fk1.i(bk1, wv2);
        AbstractC5030if3.f(E0(), null, 0, new C2808aN(wv2, this, bk1, null), 3);
        B53.a(this);
    }

    @Override // defpackage.AbstractC4452gW1
    public final void R0(InterfaceC2990b30 interfaceC2990b30) {
        float f;
        long[] jArr;
        Object[] objArr;
        Object[] objArr2;
        long[] jArr2;
        Object[] objArr3;
        Object[] objArr4;
        int i;
        C3076bN c3076bN = this;
        float f2 = ((OV1) c3076bN.f0.a()).d;
        if (f2 == 0.0f) {
            return;
        }
        C4249fk1 c4249fk1 = c3076bN.l0;
        Object[] objArr5 = c4249fk1.b;
        Object[] objArr6 = c4249fk1.c;
        long[] jArr3 = c4249fk1.a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr3[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((255 & j) < 128) {
                        int i6 = (i2 << 3) + i5;
                        Object obj = objArr5[i6];
                        WV1 wv1 = (WV1) objArr6[i6];
                        long jB = C8427vM.b(f2, c3076bN.e0.a());
                        if (wv1.d == null) {
                            long jD = interfaceC2990b30.d();
                            float f3 = XV1.a;
                            wv1.d = Float.valueOf(Math.max(C2088Ub2.d(jD), C2088Ub2.b(jD)) * 0.3f);
                        }
                        if (wv1.a == null) {
                            wv1.a = new C1935Sp1(interfaceC2990b30.b0());
                        }
                        if (wv1.e == null) {
                            wv1.e = new C1935Sp1(R73.a(C2088Ub2.d(interfaceC2990b30.d()) / 2.0f, C2088Ub2.b(interfaceC2990b30.d()) / 2.0f));
                        }
                        float fFloatValue = (!((Boolean) wv1.k.getValue()).booleanValue() || ((Boolean) wv1.j.getValue()).booleanValue()) ? ((Number) wv1.f.d()).floatValue() : 1.0f;
                        jArr2 = jArr3;
                        float fJ = ZF2.j(wv1.d.floatValue(), wv1.b, ((Number) wv1.g.d()).floatValue());
                        float fE = C1935Sp1.e(wv1.a.a);
                        objArr3 = objArr5;
                        float fE2 = C1935Sp1.e(wv1.e.a);
                        C2505Yc c2505Yc = wv1.h;
                        objArr4 = objArr6;
                        i = length;
                        long jA = R73.a(ZF2.j(fE, fE2, ((Number) c2505Yc.d()).floatValue()), ZF2.j(C1935Sp1.f(wv1.a.a), C1935Sp1.f(wv1.e.a), ((Number) c2505Yc.d()).floatValue()));
                        long jB2 = C8427vM.b(C8427vM.d(jB) * fFloatValue, jB);
                        if (wv1.c) {
                            float fD = C2088Ub2.d(interfaceC2990b30.d());
                            float fB = C2088Ub2.b(interfaceC2990b30.d());
                            C7398rW2 c7398rW2H = interfaceC2990b30.H();
                            long jC = c7398rW2H.C();
                            c7398rW2H.t().o();
                            try {
                                ((LW1) c7398rW2H.P).w(0.0f, 0.0f, fD, fB, 1);
                                interfaceC2990b30.G(jB2, fJ, (120 & 4) != 0 ? interfaceC2990b30.b0() : jA, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                                AbstractC3708dj.p(c7398rW2H, jC);
                            } catch (Throwable th) {
                                AbstractC3708dj.p(c7398rW2H, jC);
                                throw th;
                            }
                        } else {
                            interfaceC2990b30.G(jB2, fJ, (120 & 4) != 0 ? interfaceC2990b30.b0() : jA, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                        }
                    } else {
                        f2 = f2;
                        jArr2 = jArr3;
                        objArr3 = objArr5;
                        objArr4 = objArr6;
                        i = length;
                    }
                    j >>= 8;
                    i5++;
                    c3076bN = this;
                    objArr5 = objArr3;
                    jArr3 = jArr2;
                    length = i;
                    objArr6 = objArr4;
                    i3 = 8;
                    f2 = f2;
                }
                f = f2;
                jArr = jArr3;
                objArr2 = objArr6;
                int i7 = length;
                int i8 = i3;
                objArr = objArr5;
                if (i4 != i8) {
                    return;
                } else {
                    length = i7;
                }
            } else {
                f = f2;
                jArr = jArr3;
                objArr = objArr5;
                objArr2 = objArr6;
            }
            if (i2 == length) {
                return;
            }
            i2++;
            c3076bN = this;
            f2 = f;
            objArr5 = objArr;
            jArr3 = jArr;
            objArr6 = objArr2;
        }
    }

    @Override // defpackage.AbstractC4452gW1
    public final void T0(BK1 bk1) {
        WV1 wv1 = (WV1) this.l0.e(bk1);
        if (wv1 != null) {
            wv1.k.setValue(Boolean.TRUE);
            wv1.i.j0(UG2.a);
        }
    }
}
