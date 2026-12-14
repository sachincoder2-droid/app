package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class FR0 extends AbstractC4380gE1 implements InterfaceC9061xi1, InterfaceC3145bd1 {
    public boolean T;
    public boolean U;
    public boolean V;
    public final GR0 W = new GR0(this, 0);
    public C2327Wj1 X;
    public C2327Wj1 Y;

    public static void L0(AbstractC0472En1 abstractC0472En1) {
        II0 ii0;
        AbstractC0472En1 abstractC0472En2 = abstractC0472En1.b0;
        HI0 hi0 = abstractC0472En2 != null ? abstractC0472En2.Z : null;
        HI0 hi1 = abstractC0472En1.Z;
        if (!AbstractC2894ag3.b(hi0, hi1)) {
            hi1.l0.r.i0.g();
            return;
        }
        InterfaceC3019b9 interfaceC3019b9O = hi1.l0.r.o();
        if (interfaceC3019b9O == null || (ii0 = ((NI0) interfaceC3019b9O).i0) == null) {
            return;
        }
        ii0.g();
    }

    @Override // defpackage.InterfaceC3145bd1
    public final InterfaceC2877ad1 D0(int i, int i2, Map map, InterfaceC0139Bi0 interfaceC0139Bi0) {
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new C5308ji(i, i2, map, interfaceC0139Bi0, this, 1);
        }
        Cf3.d("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    public abstract FR0 E0();

    public abstract InterfaceC7876tI0 F0();

    public abstract boolean G0();

    public abstract HI0 H0();

    public abstract InterfaceC2877ad1 I0();

    public abstract FR0 J0();

    public abstract long K0();

    public abstract void M0();

    @Override // defpackage.InterfaceC9061xi1
    public final void R(boolean z) {
        this.T = z;
    }

    @Override // defpackage.AbstractC4380gE1
    public final int c0(C4012es0 c4012es0) {
        int iT0;
        if (G0() && (iT0 = t0(c4012es0)) != Integer.MIN_VALUE) {
            return iT0 + ((int) (this.S & 4294967295L));
        }
        return Integer.MIN_VALUE;
    }

    public abstract int t0(C4012es0 c4012es0);

    @Override // defpackage.JC0
    public boolean u() {
        return false;
    }

    public final void x0(C4916iE1 c4916iE1) {
        C2327Wj1 c2327Wj1;
        C2327Wj1 c2327Wj2;
        FR0 fr0J0;
        C2587Yw1 snapshotObserver;
        Object[] objArr;
        float[] fArr;
        long[] jArr;
        C2327Wj1 c2327Wj3;
        long[] jArr2;
        int i;
        int i2;
        long j;
        int i3;
        int i4;
        int i5;
        long j2;
        int i6;
        int i7;
        float[] fArr2;
        int i8;
        float[] fArr3;
        if (!this.V && c4916iE1.O.e() != null) {
            C2327Wj1 c2327Wj4 = this.Y;
            if (c2327Wj4 == null) {
                c2327Wj4 = new C2327Wj1();
                this.Y = c2327Wj4;
            }
            C2327Wj1 c2327Wj5 = this.X;
            if (c2327Wj5 == null) {
                c2327Wj5 = new C2327Wj1();
                this.X = c2327Wj5;
            }
            Object[] objArr2 = c2327Wj5.b;
            float[] fArr4 = c2327Wj5.c;
            long[] jArr3 = c2327Wj5.a;
            int length = jArr3.length - 2;
            char c = 7;
            long j3 = -9187201950435737472L;
            int i9 = 8;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j4 = jArr3[i10];
                    if ((((~j4) << c) & j4 & j3) != j3) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((j4 & 255) < 128) {
                                int i13 = (i10 << 3) + i12;
                                Object obj = objArr2[i13];
                                float f = fArr4[i13];
                                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                                int i14 = iHashCode ^ (iHashCode << 16);
                                int i15 = i14 >>> 7;
                                int i16 = i14 & 127;
                                int i17 = c2327Wj4.d;
                                int i18 = i15 & i17;
                                int i19 = 0;
                                while (true) {
                                    long[] jArr4 = c2327Wj4.a;
                                    int i20 = i18 >> 3;
                                    jArr2 = jArr3;
                                    int i21 = (i18 & 7) << 3;
                                    long j5 = (jArr4[i20] >>> i21) | ((jArr4[i20 + 1] << (64 - i21)) & ((-i21) >> 63));
                                    long j6 = i16;
                                    i3 = i11;
                                    i4 = i12;
                                    long j7 = j5 ^ (j6 * 72340172838076673L);
                                    long j8 = (j7 - 72340172838076673L) & (~j7) & (-9187201950435737472L);
                                    while (j8 != 0) {
                                        int iNumberOfTrailingZeros = (i18 + (Long.numberOfTrailingZeros(j8) >> 3)) & i17;
                                        int i22 = i16;
                                        if (AbstractC2894ag3.b(c2327Wj4.b[iNumberOfTrailingZeros], obj)) {
                                            c2327Wj3 = c2327Wj4;
                                            c2327Wj5 = c2327Wj5;
                                            i = length;
                                            i5 = i10;
                                            j = j4;
                                            i6 = iNumberOfTrailingZeros;
                                            break;
                                        }
                                        j8 &= j8 - 1;
                                        i16 = i22;
                                    }
                                    int i23 = i16;
                                    if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                                        int iB = c2327Wj4.b(i15);
                                        if (c2327Wj4.f != 0 || ((c2327Wj4.a[iB >> 3] >> ((iB & 7) << 3)) & 255) == 254) {
                                            j2 = j6;
                                            c2327Wj3 = c2327Wj4;
                                            c2327Wj5 = c2327Wj5;
                                            i = length;
                                            i5 = i10;
                                            j = j4;
                                        } else {
                                            int i24 = c2327Wj4.d;
                                            if (i24 <= 8 || Long.compareUnsigned(((long) c2327Wj4.e) * 32, ((long) i24) * 25) > 0) {
                                                j2 = j6;
                                                c2327Wj3 = c2327Wj4;
                                                i = length;
                                                i7 = i15;
                                                i5 = i10;
                                                j = j4;
                                                int i25 = 0;
                                                int iE = BY1.e(c2327Wj3.d);
                                                long[] jArr5 = c2327Wj3.a;
                                                Object[] objArr3 = c2327Wj3.b;
                                                float[] fArr5 = c2327Wj3.c;
                                                int i26 = c2327Wj3.d;
                                                c2327Wj3.d(iE);
                                                long[] jArr6 = c2327Wj3.a;
                                                Object[] objArr4 = c2327Wj3.b;
                                                float[] fArr6 = c2327Wj3.c;
                                                int i27 = c2327Wj3.d;
                                                int i28 = 0;
                                                while (i28 < i26) {
                                                    if (((jArr5[i28 >> 3] >> ((i28 & 7) << 3)) & 255) < 128) {
                                                        Object obj2 = objArr3[i28];
                                                        int iHashCode2 = (obj2 != null ? obj2.hashCode() : i25) * (-862048943);
                                                        int i29 = iHashCode2 ^ (iHashCode2 << 16);
                                                        int iB2 = c2327Wj3.b(i29 >>> 7);
                                                        fArr2 = fArr6;
                                                        long j9 = i29 & 127;
                                                        int i30 = iB2 >> 3;
                                                        int i31 = (iB2 & 7) << 3;
                                                        long j10 = (jArr6[i30] & (~(255 << i31))) | (j9 << i31);
                                                        jArr6[i30] = j10;
                                                        jArr6[(((iB2 - 7) & i27) + (i27 & 7)) >> 3] = j10;
                                                        objArr4[iB2] = obj2;
                                                        fArr2[iB2] = fArr5[i28];
                                                    } else {
                                                        fArr2 = fArr6;
                                                    }
                                                    i28++;
                                                    fArr6 = fArr2;
                                                    jArr5 = jArr5;
                                                    objArr3 = objArr3;
                                                    i25 = 0;
                                                }
                                            } else {
                                                long[] jArr7 = c2327Wj4.a;
                                                int i32 = c2327Wj4.d;
                                                Object[] objArr5 = c2327Wj4.b;
                                                float[] fArr7 = c2327Wj4.c;
                                                BY1.a(jArr7, i32);
                                                int iB3 = -1;
                                                int i33 = 0;
                                                while (i33 != i32) {
                                                    int i34 = i33 >> 3;
                                                    int i35 = (i33 & 7) << 3;
                                                    long j11 = (jArr7[i34] >> i35) & 255;
                                                    if (j11 == 128) {
                                                        int i36 = i33;
                                                        i33++;
                                                        iB3 = i36;
                                                    } else if (j11 != 254) {
                                                        i33++;
                                                    } else {
                                                        Object obj3 = objArr5[i33];
                                                        int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * (-862048943);
                                                        int i37 = iHashCode3 ^ (iHashCode3 << 16);
                                                        int i38 = i37 >>> 7;
                                                        int iB4 = c2327Wj4.b(i38);
                                                        int i39 = i38 & i32;
                                                        int i40 = length;
                                                        if (((iB4 - i39) & i32) / 8 == ((i33 - i39) & i32) / 8) {
                                                            jArr7[i34] = (jArr7[i34] & (~(255 << i35))) | (((long) (i37 & 127)) << i35);
                                                            jArr7[jArr7.length - 1] = (jArr7[0] & 72057594037927935L) | Long.MIN_VALUE;
                                                            i33++;
                                                            i10 = i10;
                                                            length = i40;
                                                            j4 = j4;
                                                            j6 = j6;
                                                        } else {
                                                            long j12 = j6;
                                                            int i41 = i10;
                                                            long j13 = j4;
                                                            int i42 = iB4 >> 3;
                                                            long j14 = jArr7[i42];
                                                            int i43 = (iB4 & 7) << 3;
                                                            if (((j14 >> i43) & 255) == 128) {
                                                                jArr7[i42] = ((~(255 << i43)) & j14) | (((long) (i37 & 127)) << i43);
                                                                jArr7[i34] = (jArr7[i34] & (~(255 << i35))) | (128 << i35);
                                                                objArr5[iB4] = objArr5[i33];
                                                                objArr5[i33] = null;
                                                                fArr7[iB4] = fArr7[i33];
                                                                fArr7[i33] = 0.0f;
                                                                i8 = i15;
                                                                fArr3 = fArr7;
                                                                iB3 = i33;
                                                            } else {
                                                                i8 = i15;
                                                                fArr3 = fArr7;
                                                                jArr7[i42] = (((long) (i37 & 127)) << i43) | (j14 & (~(255 << i43)));
                                                                if (iB3 == -1) {
                                                                    iB3 = BY1.b(jArr7, i33 + 1, i32);
                                                                }
                                                                objArr5[iB3] = objArr5[iB4];
                                                                objArr5[iB4] = objArr5[i33];
                                                                objArr5[i33] = objArr5[iB3];
                                                                fArr3[iB3] = fArr3[iB4];
                                                                fArr3[iB4] = fArr3[i33];
                                                                fArr3[i33] = fArr3[iB3];
                                                                i33--;
                                                            }
                                                            jArr7[jArr7.length - 1] = (jArr7[0] & 72057594037927935L) | Long.MIN_VALUE;
                                                            i33++;
                                                            fArr7 = fArr3;
                                                            i10 = i41;
                                                            c2327Wj4 = c2327Wj4;
                                                            length = i40;
                                                            j4 = j13;
                                                            j6 = j12;
                                                            i15 = i8;
                                                        }
                                                    }
                                                }
                                                j2 = j6;
                                                c2327Wj3 = c2327Wj4;
                                                i = length;
                                                i7 = i15;
                                                i5 = i10;
                                                j = j4;
                                                c2327Wj3.f = BY1.c(c2327Wj3.d) - c2327Wj3.e;
                                            }
                                            iB = c2327Wj3.b(i7);
                                        }
                                        c2327Wj3.e++;
                                        int i44 = c2327Wj3.f;
                                        long[] jArr8 = c2327Wj3.a;
                                        int i45 = iB >> 3;
                                        long j15 = jArr8[i45];
                                        int i46 = (iB & 7) << 3;
                                        c2327Wj3.f = i44 - (((j15 >> i46) & 255) != 128 ? 0 : 1);
                                        int i47 = c2327Wj3.d;
                                        long j16 = (j15 & (~(255 << i46))) | (j2 << i46);
                                        jArr8[i45] = j16;
                                        jArr8[(((iB - 7) & i47) + (i47 & 7)) >> 3] = j16;
                                        i6 = ~iB;
                                        break;
                                    }
                                    i19 += 8;
                                    i18 = (i18 + i19) & i17;
                                    c2327Wj4 = c2327Wj4;
                                    i11 = i3;
                                    jArr3 = jArr2;
                                    i16 = i23;
                                    i12 = i4;
                                }
                                if (i6 < 0) {
                                    i6 = ~i6;
                                }
                                c2327Wj3.b[i6] = obj;
                                c2327Wj3.c[i6] = f;
                                i2 = 8;
                            } else {
                                c2327Wj3 = c2327Wj4;
                                c2327Wj5 = c2327Wj5;
                                jArr2 = jArr3;
                                i = length;
                                i2 = i9;
                                j = j4;
                                i3 = i11;
                                i4 = i12;
                                i5 = i10;
                            }
                            j4 = j >> i2;
                            i9 = i2;
                            i10 = i5;
                            objArr2 = objArr2;
                            fArr4 = fArr4;
                            i11 = i3;
                            jArr3 = jArr2;
                            c2327Wj5 = c2327Wj5;
                            length = i;
                            i12 = i4 + 1;
                            c2327Wj4 = c2327Wj3;
                        }
                        c2327Wj1 = c2327Wj4;
                        c2327Wj2 = c2327Wj5;
                        objArr = objArr2;
                        fArr = fArr4;
                        jArr = jArr3;
                        int i48 = length;
                        int i49 = i10;
                        if (i11 != i9) {
                            break;
                        }
                        i10 = i49;
                        length = i48;
                    } else {
                        c2327Wj1 = c2327Wj4;
                        c2327Wj2 = c2327Wj5;
                        objArr = objArr2;
                        fArr = fArr4;
                        jArr = jArr3;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                    c2327Wj4 = c2327Wj1;
                    objArr2 = objArr;
                    fArr4 = fArr;
                    jArr3 = jArr;
                    c2327Wj5 = c2327Wj2;
                    i9 = 8;
                    c = 7;
                    j3 = -9187201950435737472L;
                }
            } else {
                c2327Wj1 = c2327Wj4;
                c2327Wj2 = c2327Wj5;
            }
            c2327Wj2.a();
            InterfaceC1443Nw1 interfaceC1443Nw1 = H0().W;
            if (interfaceC1443Nw1 != null && (snapshotObserver = ((C6608oa) interfaceC1443Nw1).getSnapshotObserver()) != null) {
                snapshotObserver.a(c4916iE1, C7872tH0.q0, new C1458Oa0(16, c4916iE1, this));
            }
            C2327Wj1 c2327Wj6 = c2327Wj2;
            Object[] objArr6 = c2327Wj6.b;
            long[] jArr9 = c2327Wj6.a;
            int length2 = jArr9.length - 2;
            if (length2 >= 0) {
                int i50 = 0;
                while (true) {
                    long j17 = jArr9[i50];
                    if ((((~j17) << 7) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i51 = 8 - ((~(i50 - length2)) >>> 31);
                        long j18 = j17;
                        for (int i52 = 0; i52 < i51; i52++) {
                            if ((j18 & 255) < 128) {
                                AbstractC9355yo2.m(objArr6[(i50 << 3) + i52]);
                                if (c2327Wj1.c(null) < 0 && (fr0J0 = J0()) != null) {
                                    do {
                                        C2327Wj1 c2327Wj7 = fr0J0.X;
                                        if (c2327Wj7 != null && c2327Wj7.c(null) >= 0) {
                                            break;
                                        } else {
                                            fr0J0 = fr0J0.J0();
                                        }
                                    } while (fr0J0 != null);
                                }
                            }
                            j18 >>= 8;
                        }
                        if (i51 != 8) {
                            break;
                        }
                    }
                    if (i50 == length2) {
                        break;
                    } else {
                        i50++;
                    }
                }
            }
            c2327Wj1.a();
        }
    }
}
