package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: iC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4906iC {
    public static final List a;

    static {
        C3348cO0 c3348cO0 = new C3348cO0();
        for (long j = -7; j < 8; j++) {
            for (long j2 = -7; j2 < 8; j2++) {
                c3348cO0.add(new C5911ly1(Long.valueOf(j), Long.valueOf(j2)));
            }
        }
        a = AbstractC6552oM.k0(AbstractC6820pM.c(c3348cO0), new C0002Aa(new C0002Aa(new C8751wa(18), 4), 5));
    }

    /* JADX WARN: Code duplicated, block: B:165:0x031c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0349  */
    /* JADX WARN: Code duplicated, block: B:211:0x0466 A[EDGE_INSN: B:211:0x0466->B:218:0x04dd BREAK  A[LOOP:11: B:213:0x0487->B:217:0x04d9]] */
    /* JADX WARN: Code duplicated, block: B:212:0x046a  */
    /* JADX WARN: Code duplicated, block: B:214:0x0489  */
    /* JADX WARN: Code duplicated, block: B:217:0x04d9 A[LOOP:11: B:213:0x0487->B:217:0x04d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:568:0x0466 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:569:0x04cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:91:0x0216  */
    /* JADX WARN: Code duplicated, block: B:93:0x021c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0222  */
    public static AbstractC4638hC a(C8387vC c8387vC, int i, C6879pa2 c6879pa2, boolean z) {
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2;
        List list;
        boolean[] zArr;
        int i3;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ArrayList arrayList3;
        boolean z7;
        C5911ly1 c5911ly1;
        ArrayList arrayList4;
        Iterator it;
        boolean z8;
        int i6;
        ArrayList arrayList5;
        int i7;
        Object objPrevious;
        Object next;
        int i8;
        int i9;
        boolean z9;
        int i10;
        long jNumberOfLeadingZeros;
        long[] jArr;
        ArrayList arrayList6;
        boolean[] zArr2;
        boolean[] zArr3;
        ArrayList arrayList7;
        int i11;
        int i12;
        long[] jArr2;
        ArrayList arrayList8;
        ArrayList arrayList9;
        int i13;
        int i14;
        long jNumberOfLeadingZeros2;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        int i15;
        long[] jArr3;
        int i16;
        long j9;
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        KA ka;
        long jMax;
        long j15;
        boolean zB = c8387vC.b();
        int i17 = c6879pa2.a;
        if (zB) {
            i2 = 1;
        } else if (i != c8387vC.f) {
            i2 = 2;
        } else if (c6879pa2.a()) {
            i2 = c(c8387vC, i, i17) ? 4 : 0;
        } else {
            i2 = 3;
        }
        if (i2 != 0) {
            return new C4370gC(i2);
        }
        int[] iArr = c8387vC.a;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        int[] iArr2 = c8387vC.b;
        int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
        boolean[] zArr4 = c8387vC.c;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr4, zArr4.length);
        long j16 = ((((long) i17) * 1794867) / 1000) + 618086;
        C5911ly1 c5911ly2 = i == 1 ? new C5911ly1(Long.valueOf(3031040 - j16), 2550170L) : new C5911ly1(Long.valueOf(j16), 480870L);
        long jLongValue = ((Number) c5911ly2.O).longValue();
        long jLongValue2 = ((Number) c5911ly2.P).longValue();
        long j17 = (((long) c6879pa2.c) * 18432) / 1000;
        int i18 = c6879pa2.b;
        long jB = (AbstractC8517vg3.b(i18) * j17) / 16384;
        long jB2 = (AbstractC8517vg3.b(i18 + 9000) * j17) / 16384;
        C5911ly1 c5911ly3 = i == 1 ? new C5911ly1(Long.valueOf(-jB), Long.valueOf(-jB2)) : new C5911ly1(Long.valueOf(jB), Long.valueOf(jB2));
        long jLongValue3 = ((Number) c5911ly3.O).longValue();
        long jLongValue4 = ((Number) c5911ly3.P).longValue();
        int i19 = 19;
        long[] jArr4 = new long[19];
        int i20 = 0;
        while (i20 < i19) {
            jArr4[i20] = iArrCopyOf[i20];
            i20++;
            zArr4 = zArr4;
            i19 = 19;
        }
        int i21 = i19;
        boolean[] zArr5 = zArr4;
        long[] jArr5 = new long[i21];
        int i22 = 0;
        while (i22 < i21) {
            jArr5[i22] = iArrCopyOf2[i22];
            i22++;
            i21 = 19;
        }
        int i23 = 20;
        long[] jArr6 = new long[20];
        long[] jArr7 = new long[20];
        long[] jArr8 = new long[20];
        long[] jArr9 = new long[20];
        long[] jArr10 = new long[20];
        KA ka2 = z ? new KA(0) : null;
        int i24 = 0;
        while (i24 < i23) {
            jArr10[i24] = i24 == 19 ? 84582L : 65126L;
            i24++;
            i23 = 20;
        }
        int i25 = i23;
        long[] jArr11 = new long[i25];
        int i26 = 0;
        while (true) {
            long j18 = 5;
            if (i26 >= i25) {
                break;
            }
            if (i26 == 19) {
                j18 = 14;
            }
            jArr11[i26] = j18;
            i26++;
            i25 = 20;
        }
        boolean[] zArr6 = new boolean[i25];
        for (int i27 = 0; i27 < 19; i27++) {
            jArr6[i27] = jArr4[i27];
            jArr7[i27] = jArr5[i27];
            zArr6[i27] = zArrCopyOf[i27];
        }
        jArr6[19] = jLongValue;
        jArr7[19] = jLongValue2;
        jArr8[19] = jLongValue3;
        jArr9[19] = jLongValue4;
        zArr6[19] = true;
        boolean[] zArr7 = new boolean[20];
        boolean[] zArr8 = new boolean[20];
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        if (z) {
            AbstractC9053xg3.a(jArr6, jArr7, zArr6, arrayList12, arrayList13);
        }
        int i28 = 0;
        int i29 = 9000;
        while (true) {
            if (i28 >= i29) {
                arrayList = arrayList12;
                arrayList2 = arrayList13;
                break;
            }
            int i30 = i28 + 1;
            for (int i31 = 0; i31 < 20; i31++) {
                if (zArr6[i31]) {
                    jArr6[i31] = jArr6[i31] + jArr8[i31];
                    jArr7[i31] = jArr7[i31] + jArr9[i31];
                }
            }
            AbstractC9053xg3.d(jArr6, jArr7, jArr8, jArr9, zArr6, i30, arrayList10, arrayList11);
            if (ka2 != null) {
                KA ka3 = ka2;
                ArrayList arrayList14 = ka3.a;
                if (arrayList14.size() < 600) {
                    int i32 = 0;
                    while (i32 < 20) {
                        if (zArr6[i32]) {
                            long j19 = jArr10[i32];
                            long j20 = jArr6[i32];
                            if (j20 < j19) {
                                long j21 = jArr8[i32];
                                if (j21 < 0) {
                                    jMax = -j21;
                                } else if (j20 > 3031040 - j19) {
                                    jMax = jArr8[i32];
                                    if (jMax <= 0) {
                                        jMax = 0;
                                    }
                                } else {
                                    jMax = 0;
                                }
                            } else if (j20 > 3031040 - j19) {
                                jMax = jArr8[i32];
                                if (jMax <= 0) {
                                    jMax = 0;
                                }
                            } else {
                                jMax = 0;
                            }
                            long j22 = jArr7[i32];
                            ka = ka3;
                            if (j22 < j19) {
                                long j23 = jArr9[i32];
                                if (j23 < 0) {
                                    jMax = Math.max(jMax, -j23);
                                } else if (j22 > 3031040 - j19) {
                                    j15 = jArr9[i32];
                                    if (j15 > 0) {
                                        jMax = Math.max(jMax, j15);
                                    }
                                }
                            } else if (j22 > 3031040 - j19) {
                                j15 = jArr9[i32];
                                if (j15 > 0) {
                                    jMax = Math.max(jMax, j15);
                                }
                            }
                            if (jMax >= 200) {
                                JA ja = new JA(jMax, i30, 3);
                                if (arrayList14.size() < 600) {
                                    arrayList14.add(ja);
                                }
                            }
                        } else {
                            ka = ka3;
                        }
                        i32++;
                        ka3 = ka;
                    }
                }
                ka2 = ka3;
            }
            for (int i33 = 0; i33 < 20; i33++) {
                if (zArr6[i33]) {
                    long j24 = jArr10[i33];
                    long j25 = jArr6[i33];
                    if (j25 < j24) {
                        jArr6[i33] = j24;
                        long j26 = jArr8[i33];
                        if (j26 < 0) {
                            jArr8[i33] = ((-j26) * 700) / 1024;
                            jArr9[i33] = (jArr9[i33] * 1000) / 1024;
                        }
                    } else {
                        long j27 = 3031040 - j24;
                        if (j25 > j27) {
                            jArr6[i33] = j27;
                            long j28 = jArr8[i33];
                            if (j28 > 0) {
                                jArr8[i33] = ((-j28) * 700) / 1024;
                                jArr9[i33] = (jArr9[i33] * 1000) / 1024;
                            }
                        }
                    }
                    long j29 = jArr7[i33];
                    if (j29 < j24) {
                        jArr7[i33] = j24;
                        long j30 = jArr9[i33];
                        if (j30 < 0) {
                            jArr9[i33] = ((-j30) * 700) / 1024;
                            jArr8[i33] = (jArr8[i33] * 1000) / 1024;
                        }
                    } else {
                        long j31 = 3031040 - j24;
                        if (j29 > j31) {
                            jArr7[i33] = j31;
                            long j32 = jArr9[i33];
                            if (j32 > 0) {
                                jArr9[i33] = ((-j32) * 700) / 1024;
                                jArr8[i33] = (jArr8[i33] * 1000) / 1024;
                            }
                        }
                    }
                }
            }
            int i34 = 1;
            Arrays.fill(zArr8, false);
            int i35 = 0;
            while (true) {
                if (i35 >= 20) {
                    break;
                }
                if (zArr6[i35]) {
                    int i36 = i35 + 1;
                    for (int i37 = 20; i36 < i37; i37 = 20) {
                        if (zArr6[i36]) {
                            boolean z10 = jArr8[i35] != 0 || jArr9[i35] != 0 || zArr7[i35] || zArr8[i35];
                            boolean z11 = jArr8[i36] != 0 || jArr9[i36] != 0 || zArr7[i36] || zArr8[i36];
                            if (z10 || z11) {
                                long j33 = jArr10[i35] + jArr10[i36];
                                long j34 = jArr6[i36] - jArr6[i35];
                                if (j34 < j33) {
                                    arrayList9 = arrayList13;
                                    i13 = i30;
                                    if ((-j34) >= j33) {
                                        jArr2 = jArr9;
                                        arrayList8 = arrayList12;
                                        i13 = i13;
                                    } else {
                                        long j35 = jArr7[i36] - jArr7[i35];
                                        if (j35 < j33) {
                                            jArr2 = jArr9;
                                            arrayList8 = arrayList12;
                                            if ((-j35) < j33) {
                                                long j36 = (j35 * j35) + (j34 * j34);
                                                if (j36 < j33 * j33) {
                                                    if (j36 <= 0) {
                                                        jNumberOfLeadingZeros2 = 0;
                                                    } else {
                                                        jNumberOfLeadingZeros2 = 1 << ((65 - Long.numberOfLeadingZeros(j36)) / 2);
                                                        while (true) {
                                                            long j37 = ((j36 / jNumberOfLeadingZeros2) + jNumberOfLeadingZeros2) >> 1;
                                                            if (j37 >= jNumberOfLeadingZeros2) {
                                                                break;
                                                            }
                                                            jNumberOfLeadingZeros2 = j37;
                                                        }
                                                    }
                                                    if (jNumberOfLeadingZeros2 == 0) {
                                                        j2 = 0;
                                                        j = 16384;
                                                    } else {
                                                        j = (j34 * 16384) / jNumberOfLeadingZeros2;
                                                        j2 = (j35 * 16384) / jNumberOfLeadingZeros2;
                                                    }
                                                    long j38 = (j33 - jNumberOfLeadingZeros2) + 2;
                                                    long j39 = jArr11[i36];
                                                    long j40 = (j38 * j39) / (jArr11[i35] + j39);
                                                    long j41 = j38 - j40;
                                                    jArr6[i35] = jArr6[i35] - AbstractC9053xg3.b(j40, j);
                                                    jArr7[i35] = jArr7[i35] - AbstractC9053xg3.b(j40, j2);
                                                    jArr6[i36] = AbstractC9053xg3.b(j41, j) + jArr6[i36];
                                                    jArr7[i36] = AbstractC9053xg3.b(j41, j2) + jArr7[i36];
                                                    zArr8[i35] = true;
                                                    zArr8[i36] = true;
                                                    if (ka2 != null) {
                                                        KA ka4 = ka2;
                                                        ArrayList arrayList15 = ka4.a;
                                                        if (arrayList15.size() >= 600) {
                                                            ka2 = ka4;
                                                        } else {
                                                            long j42 = (((jArr2[i35] - jArr2[i36]) * j2) + ((jArr8[i35] - jArr8[i36]) * j)) / 16384;
                                                            if (j42 < 200) {
                                                                ka2 = ka4;
                                                                zArr7 = zArr7;
                                                                zArr8 = zArr8;
                                                                i13 = i13;
                                                            } else {
                                                                ka2 = ka4;
                                                                int i38 = (i35 == 19 || i36 == 19) ? 2 : 1;
                                                                Math.min(i35, i36);
                                                                Math.max(i35, i36);
                                                                zArr8 = zArr8;
                                                                i13 = i13;
                                                                JA ja2 = new JA(j42, i13, i38);
                                                                if (arrayList15.size() < 600) {
                                                                    arrayList15.add(ja2);
                                                                }
                                                            }
                                                        }
                                                        j3 = jArr8[i35];
                                                        j4 = jArr8[i36];
                                                        j5 = jArr2[i35];
                                                        j6 = jArr2[i36];
                                                        j7 = (((j5 - j6) * j2) + ((j3 - j4) * j)) / 16384;
                                                        if (j7 <= 0) {
                                                            i14 = 1;
                                                            break;
                                                        }
                                                        j8 = (((j6 * j6) + (j4 * j4)) * jArr11[i36]) + (((j5 * j5) + (j3 * j3)) * jArr11[i35]);
                                                        i15 = 2;
                                                        jArr3 = new long[]{900, 0};
                                                        i16 = 0;
                                                        while (true) {
                                                            if (i16 < i15) {
                                                                i14 = 1;
                                                                break;
                                                            }
                                                            long j43 = (jArr3[i16] + 1024) * j7;
                                                            j9 = jArr11[i36];
                                                            j10 = jArr11[i35];
                                                            long j44 = (j10 + j9) * 1024;
                                                            long j45 = (j43 * j9) / j44;
                                                            long j46 = (j43 * j10) / j44;
                                                            j11 = j3 - ((j45 * j) / 16384);
                                                            j12 = j5 - ((j45 * j2) / 16384);
                                                            j13 = ((j46 * j) / 16384) + j4;
                                                            j14 = ((j46 * j2) / 16384) + j6;
                                                            if ((((j14 * j14) + (j13 * j13)) * j9) + (((j12 * j12) + (j11 * j11)) * j10) <= j8) {
                                                                jArr8[i35] = j11;
                                                                jArr2[i35] = j12;
                                                                jArr8[i36] = j13;
                                                                jArr2[i36] = j14;
                                                                i14 = 1;
                                                                break;
                                                            }
                                                            i16++;
                                                            i15 = 2;
                                                        }
                                                    }
                                                    j3 = jArr8[i35];
                                                    j4 = jArr8[i36];
                                                    j5 = jArr2[i35];
                                                    j6 = jArr2[i36];
                                                    j7 = (((j5 - j6) * j2) + ((j3 - j4) * j)) / 16384;
                                                    if (j7 <= 0) {
                                                        i14 = 1;
                                                        break;
                                                    }
                                                    j8 = (((j6 * j6) + (j4 * j4)) * jArr11[i36]) + (((j5 * j5) + (j3 * j3)) * jArr11[i35]);
                                                    i15 = 2;
                                                    jArr3 = new long[]{900, 0};
                                                    i16 = 0;
                                                    while (true) {
                                                        if (i16 < i15) {
                                                            i14 = 1;
                                                            break;
                                                        }
                                                        long j47 = (jArr3[i16] + 1024) * j7;
                                                        j9 = jArr11[i36];
                                                        j10 = jArr11[i35];
                                                        long j48 = (j10 + j9) * 1024;
                                                        long j49 = (j47 * j9) / j48;
                                                        long j410 = (j47 * j10) / j48;
                                                        j11 = j3 - ((j49 * j) / 16384);
                                                        j12 = j5 - ((j49 * j2) / 16384);
                                                        j13 = ((j410 * j) / 16384) + j4;
                                                        j14 = ((j410 * j2) / 16384) + j6;
                                                        if ((((j14 * j14) + (j13 * j13)) * j9) + (((j12 * j12) + (j11 * j11)) * j10) <= j8) {
                                                            jArr8[i35] = j11;
                                                            jArr2[i35] = j12;
                                                            jArr8[i36] = j13;
                                                            jArr2[i36] = j14;
                                                            i14 = 1;
                                                            break;
                                                        }
                                                        i16++;
                                                        i15 = 2;
                                                    }
                                                }
                                            }
                                        } else {
                                            jArr2 = jArr9;
                                            arrayList8 = arrayList12;
                                        }
                                        i13 = i13;
                                    }
                                } else {
                                    jArr2 = jArr9;
                                    arrayList8 = arrayList12;
                                    arrayList9 = arrayList13;
                                    i13 = i30;
                                }
                                i14 = 1;
                            } else {
                                jArr2 = jArr9;
                                arrayList8 = arrayList12;
                                arrayList9 = arrayList13;
                                i13 = i30;
                                i14 = 1;
                            }
                        } else {
                            jArr2 = jArr9;
                            arrayList8 = arrayList12;
                            arrayList9 = arrayList13;
                            i13 = i30;
                            i14 = 1;
                        }
                        i36 += i14;
                        i30 = i13;
                        arrayList13 = arrayList9;
                        jArr9 = jArr2;
                        arrayList12 = arrayList8;
                        zArr7 = zArr7;
                        zArr8 = zArr8;
                    }
                    jArr = jArr9;
                    arrayList6 = arrayList12;
                    zArr2 = zArr7;
                    zArr3 = zArr8;
                    arrayList7 = arrayList13;
                    i11 = i30;
                    i12 = 1;
                } else {
                    jArr = jArr9;
                    arrayList6 = arrayList12;
                    zArr2 = zArr7;
                    zArr3 = zArr8;
                    arrayList7 = arrayList13;
                    i11 = i30;
                    i12 = i34;
                }
                i35 += i12;
                i34 = i12;
                i30 = i11;
                arrayList13 = arrayList7;
                jArr9 = jArr;
                arrayList12 = arrayList6;
                zArr7 = zArr2;
                zArr8 = zArr3;
            }
            long[] jArr12 = jArr9;
            ArrayList arrayList16 = arrayList12;
            boolean[] zArr9 = zArr7;
            boolean[] zArr10 = zArr8;
            ArrayList arrayList17 = arrayList13;
            int i39 = i30;
            int i40 = 0;
            for (int i41 = 20; i40 < i41; i41 = 20) {
                if (zArr6[i40]) {
                    long j50 = jArr8[i40];
                    if (j50 == 0 && jArr12[i40] == 0) {
                        i10 = 1;
                    } else {
                        long j51 = jArr12[i40];
                        long j52 = (j51 * j51) + (j50 * j50);
                        if (j52 <= 0) {
                            jNumberOfLeadingZeros = 0;
                        } else {
                            jNumberOfLeadingZeros = 1 << ((65 - Long.numberOfLeadingZeros(j52)) / 2);
                            while (true) {
                                long j53 = ((j52 / jNumberOfLeadingZeros) + jNumberOfLeadingZeros) >> 1;
                                if (j53 >= jNumberOfLeadingZeros) {
                                    break;
                                }
                                jNumberOfLeadingZeros = j53;
                            }
                        }
                        if (jNumberOfLeadingZeros <= 5) {
                            jArr8[i40] = 0;
                            jArr12[i40] = 0;
                        } else {
                            long j54 = jArr8[i40];
                            jArr8[i40] = j54 - ((j54 * 5) / jNumberOfLeadingZeros);
                            long j55 = jArr12[i40];
                            jArr12[i40] = j55 - ((j55 * 5) / jNumberOfLeadingZeros);
                        }
                    }
                    i40 += i10;
                }
                i10 = 1;
                i40 += i10;
            }
            AbstractC9053xg3.d(jArr6, jArr7, jArr8, jArr12, zArr6, i39, arrayList10, arrayList11);
            if (z && i39 % 16 == 0) {
                arrayList2 = arrayList17;
                arrayList = arrayList16;
                AbstractC9053xg3.a(jArr6, jArr7, zArr6, arrayList, arrayList2);
            } else {
                arrayList2 = arrayList17;
                arrayList = arrayList16;
            }
            int i42 = 0;
            while (true) {
                i9 = 20;
                if (i42 >= 20) {
                    z9 = false;
                    break;
                }
                if (zArr6[i42] && (jArr8[i42] != 0 || jArr12[i42] != 0 || zArr10[i42])) {
                    z9 = true;
                    i9 = 20;
                    break;
                }
                i42++;
            }
            System.arraycopy(zArr10, 0, zArr9, 0, i9);
            if (!z9) {
                i28 = i39;
                break;
            }
            arrayList13 = arrayList2;
            i28 = i39;
            zArr7 = zArr9;
            zArr8 = zArr10;
            i29 = 9000;
            arrayList12 = arrayList;
            jArr9 = jArr12;
        }
        if (z && (arrayList.isEmpty() || i28 % 16 != 0)) {
            AbstractC9053xg3.a(jArr6, jArr7, zArr6, arrayList, arrayList2);
        }
        long[] jArr13 = new long[19];
        for (int i43 = 0; i43 < 19; i43++) {
            jArr13[i43] = jArr6[i43];
        }
        long[] jArr14 = new long[19];
        for (int i44 = 0; i44 < 19; i44++) {
            jArr14[i44] = jArr7[i44];
        }
        boolean[] zArr11 = new boolean[19];
        int i45 = 0;
        for (int i46 = 19; i45 < i46; i46 = 19) {
            zArr11[i45] = zArr6[i45];
            i45++;
        }
        if (ka2 == null || (list = ka2.a) == null) {
            list = Q50.O;
        }
        C8711wQ c8711wQ = new C8711wQ(jArr13, jArr14, zArr11, arrayList10, arrayList11, arrayList, arrayList2, list);
        int i47 = 1 - i;
        int i48 = 19;
        int[] iArr3 = new int[19];
        int i49 = 0;
        while (true) {
            zArr = (boolean[]) c8711wQ.d;
            if (i49 >= i48) {
                break;
            }
            iArr3[i49] = zArr[i49] ? (int) ((long[]) c8711wQ.b)[i49] : 0;
            i49++;
            i48 = 19;
        }
        int[] iArr4 = new int[i48];
        int i50 = 0;
        while (i50 < i48) {
            iArr4[i50] = zArr[i50] ? (int) ((long[]) c8711wQ.c)[i50] : 0;
            i50++;
            i48 = 19;
        }
        boolean[] zArrCopyOf2 = Arrays.copyOf(zArr, zArr.length);
        ArrayList arrayList18 = new ArrayList();
        List list2 = (List) c8711wQ.e;
        for (Object obj : list2) {
            if (((Number) obj).intValue() < 19) {
                arrayList18.add(obj);
            }
        }
        ArrayList arrayList19 = new ArrayList();
        for (Object obj2 : arrayList18) {
            int iIntValue = ((Number) obj2).intValue();
            if ((iIntValue < 9 ? 0 : iIntValue < 18 ? 1 : 2) == i) {
                arrayList19.add(obj2);
            }
        }
        ArrayList arrayList20 = new ArrayList();
        for (Object obj3 : arrayList18) {
            int iIntValue2 = ((Number) obj3).intValue();
            if ((iIntValue2 < 9 ? 0 : iIntValue2 < 18 ? 1 : 2) == i47) {
                arrayList20.add(obj3);
            }
        }
        boolean zContains = arrayList18.contains(18);
        boolean zContains2 = list2.contains(19);
        boolean z12 = c8387vC.d(i) > 0;
        boolean zE = c8387vC.e(i);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i51 = c8387vC.d;
        boolean z13 = c8387vC.e;
        if (zContains2) {
            Iterator it2 = AbstractC6552oM.j0(arrayList19).iterator();
            while (it2.hasNext()) {
                linkedHashSet.add(Integer.valueOf(((Number) it2.next()).intValue()));
                z13 = z13;
            }
            boolean z14 = z13;
            int i52 = i == 0 ? 0 : 9;
            YB0 it3 = AbstractC9316yf3.o(i52, i52 + 9).iterator();
            do {
                if (!it3.Q) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!(!zArr5[((Number) next).intValue()]));
            Integer num = (Integer) next;
            if (num != null) {
                linkedHashSet.add(Integer.valueOf(num.intValue()));
            }
            if (zContains || zE) {
                linkedHashSet.add(18);
                i8 = 6;
                i3 = -1;
                z4 = false;
            } else {
                i3 = i51;
                z4 = z14;
                i8 = 1;
            }
            i5 = i8;
            z3 = false;
        } else {
            boolean z15 = z13;
            if (!zE) {
                i3 = i51;
                i4 = 1;
            } else if (!arrayList19.isEmpty()) {
                i3 = i51;
                i4 = 3;
                z15 = true;
            } else {
                linkedHashSet.add(18);
                i4 = 5;
                i3 = -1;
                z15 = false;
            }
            if (!zContains) {
                z2 = true;
                i5 = i4;
            } else if (z12) {
                z2 = true;
                i3 = i;
                if (!arrayList19.isEmpty()) {
                    z15 = true;
                    i5 = 3;
                } else {
                    z15 = false;
                    i5 = 2;
                }
            } else {
                z2 = true;
                linkedHashSet.add(18);
                i3 = -1;
                z15 = false;
                i5 = 4;
            }
            z3 = (arrayList19.isEmpty() ^ z2) || (zContains && z12);
            z4 = z15;
        }
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            zArrCopyOf2[((Integer) it4.next()).intValue()] = false;
        }
        boolean z16 = (zArrCopyOf2[18] || !z4 || linkedHashSet.contains(18)) ? false : true;
        int[] iArr5 = {i, i47};
        boolean z17 = z3;
        int i53 = i3;
        int i54 = 0;
        boolean z18 = false;
        while (i54 < 2) {
            int i55 = iArr5[i54];
            boolean z19 = zContains2;
            C8711wQ c8711wQ2 = c8711wQ;
            int i56 = i55 == 0 ? 0 : 9;
            Iterable iterableO = AbstractC9316yf3.o(i56, i56 + 9);
            int i57 = i56;
            if ((iterableO instanceof Collection) && ((Collection) iterableO).isEmpty()) {
                i6 = 0;
            } else {
                YB0 it5 = iterableO.iterator();
                i6 = 0;
                while (it5.Q) {
                    int iA = it5.a();
                    if (zArrCopyOf2[iA] || linkedHashSet.contains(Integer.valueOf(iA))) {
                        i6++;
                        if (i6 < 0) {
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                }
            }
            if (i6 != 0 || z16) {
                arrayList5 = arrayList18;
                i7 = 1;
            } else {
                ListIterator listIterator = arrayList18.listIterator(arrayList18.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        arrayList5 = arrayList18;
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    int iIntValue3 = ((Number) objPrevious).intValue();
                    arrayList5 = arrayList18;
                    if ((iIntValue3 < 9 ? 0 : iIntValue3 < 18 ? 1 : 2) == i55) {
                        break;
                    }
                    arrayList18 = arrayList5;
                }
                Integer num2 = (Integer) objPrevious;
                linkedHashSet.add(Integer.valueOf(num2 != null ? num2.intValue() : i57));
                if (i55 == i) {
                    z17 = false;
                }
                i7 = 1;
                z18 = true;
            }
            i54 += i7;
            c8711wQ = c8711wQ2;
            zContains2 = z19;
            zContains = zContains;
            arrayList18 = arrayList5;
        }
        boolean z20 = zContains;
        boolean z21 = zContains2;
        C8711wQ c8711wQ3 = c8711wQ;
        List listK0 = AbstractC6552oM.k0(linkedHashSet, new C0002Aa(new C8751wa(17), 3));
        Iterator it6 = listK0.iterator();
        while (it6.hasNext()) {
            int iIntValue4 = ((Number) it6.next()).intValue();
            Iterator it7 = a.iterator();
            while (true) {
                if (!it7.hasNext()) {
                    arrayList3 = arrayList20;
                    z7 = z4;
                    c5911ly1 = new C5911ly1(1515520L, 1515520L);
                    break;
                }
                C5911ly1 c5911ly4 = (C5911ly1) it7.next();
                long jLongValue5 = (((Number) c5911ly4.O).longValue() * 130508) + 1515520;
                long jLongValue6 = (((Number) c5911ly4.P).longValue() * 130508) + 1515520;
                int i58 = 0;
                while (true) {
                    if (i58 >= 19) {
                        arrayList3 = arrayList20;
                        z7 = z4;
                        c5911ly1 = new C5911ly1(Long.valueOf(jLongValue5), Long.valueOf(jLongValue6));
                        break;
                    }
                    if (zArrCopyOf2[i58]) {
                        z8 = z4;
                        long j56 = ((long) iArr3[i58]) - jLongValue5;
                        arrayList4 = arrayList20;
                        it = it7;
                        long j57 = ((long) iArr4[i58]) - jLongValue6;
                        if ((j57 * j57) + (j56 * j56) < 16969751824L) {
                            break;
                        }
                    } else {
                        arrayList4 = arrayList20;
                        it = it7;
                        z8 = z4;
                    }
                    i58++;
                    z4 = z8;
                    it7 = it;
                    arrayList20 = arrayList4;
                }
                z4 = z8;
                it7 = it;
                arrayList20 = arrayList4;
            }
            long jLongValue7 = ((Number) c5911ly1.O).longValue();
            long jLongValue8 = ((Number) c5911ly1.P).longValue();
            iArr3[iIntValue4] = (int) jLongValue7;
            iArr4[iIntValue4] = (int) jLongValue8;
            zArrCopyOf2[iIntValue4] = true;
            z4 = z7;
            arrayList20 = arrayList3;
        }
        ArrayList arrayList21 = arrayList20;
        boolean z22 = z4;
        int i59 = i == 0 ? 0 : 9;
        Iterable iterableO2 = AbstractC9316yf3.o(i59, i59 + 9);
        if (!(iterableO2 instanceof Collection) || !((Collection) iterableO2).isEmpty()) {
            YB0 it8 = iterableO2.iterator();
            while (true) {
                if (!it8.Q) {
                    z5 = true;
                    break;
                }
                if (zArrCopyOf2[it8.a()]) {
                    z5 = false;
                    break;
                }
            }
        } else {
            z5 = true;
            break;
        }
        int i60 = i47 == 0 ? 0 : 9;
        Iterable iterableO3 = AbstractC9316yf3.o(i60, i60 + 9);
        if (!(iterableO3 instanceof Collection) || !((Collection) iterableO3).isEmpty()) {
            YB0 it9 = iterableO3.iterator();
            while (true) {
                if (!it9.Q) {
                    z6 = true;
                    break;
                }
                if (zArrCopyOf2[it9.a()]) {
                    z6 = false;
                    break;
                }
            }
        } else {
            z6 = true;
            break;
        }
        boolean z23 = zArrCopyOf2[18];
        boolean z24 = !z23 && z22;
        int i61 = (z5 && z24) ? i : (z6 && z24) ? i47 : -1;
        if (z17 && i61 < 0) {
            i47 = i;
        }
        int i62 = z23 ? -1 : i53;
        if (z23) {
            z22 = false;
        }
        C8387vC c8387vC2 = new C8387vC(iArr3, iArr4, zArrCopyOf2, i62, z22, i47, i61, c8387vC.h + 1);
        ArrayList arrayList22 = new ArrayList();
        for (Object obj4 : arrayList19) {
            if (!linkedHashSet.contains(Integer.valueOf(((Number) obj4).intValue()))) {
                arrayList22.add(obj4);
            }
        }
        return new C4102fC(c8387vC2, new C7414ra2(i, c6879pa2, arrayList22, arrayList21, z20, z21, listK0, i5, z18, i47 == i && i61 < 0, i61), c8711wQ3);
    }

    public static C8387vC b() {
        long j;
        int i;
        int i2;
        int[] iArr = new int[19];
        int[] iArr2 = new int[19];
        boolean[] zArr = new boolean[19];
        for (int i3 = 0; i3 < 19; i3++) {
            zArr[i3] = true;
        }
        int i4 = (int) 1515520;
        iArr[18] = i4;
        iArr2[18] = i4;
        int i5 = 9;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 16384;
            if (i6 >= 6) {
                break;
            }
            int i8 = i6 * 6000;
            int i9 = i6 % 2;
            long jB = ((AbstractC8517vg3.b(i8 + 9000) * 130508) / 16384) + 1515520;
            long jB2 = ((AbstractC8517vg3.b(i8) * 130508) / 16384) + 1515520;
            if (i9 == 0) {
                i2 = i5;
                i5 = i7;
                i7++;
            } else {
                i2 = i5 + 1;
            }
            iArr[i5] = (int) jB;
            iArr2[i5] = (int) jB2;
            i6++;
            i5 = i2;
        }
        int i10 = 2;
        long jNumberOfLeadingZeros = 1 << ((65 - Long.numberOfLeadingZeros(51097014192L)) / 2);
        while (true) {
            long j2 = ((51097014192L / jNumberOfLeadingZeros) + jNumberOfLeadingZeros) >> 1;
            if (j2 >= jNumberOfLeadingZeros) {
                break;
            }
            jNumberOfLeadingZeros = j2;
        }
        long j3 = jNumberOfLeadingZeros + 256;
        int i11 = 0;
        while (i11 < 12) {
            int i12 = i11 * 3000;
            long j4 = i11 % 2 == 0 ? 261272L : j3;
            boolean z = i11 % 4 >= i10;
            long jB3 = ((AbstractC8517vg3.b(i12 + 9000) * j4) / j) + 1515520;
            long jB4 = ((AbstractC8517vg3.b(i12) * j4) / 16384) + 1515520;
            if (z) {
                i = i5 + 1;
            } else {
                i = i5;
                i5 = i7;
                i7++;
            }
            iArr[i5] = (int) jB3;
            iArr2[i5] = (int) jB4;
            i11++;
            i5 = i;
            j = 16384;
            i10 = 2;
        }
        return new C8387vC(iArr, iArr2, zArr, -1, false, 0, -1, 0);
    }

    public static boolean c(C8387vC c8387vC, int i, int i2) {
        long jI = ((((long) AbstractC9316yf3.i(i2, 0, 1000)) * 1794867) / 1000) + 618086;
        C5911ly1 c5911ly1 = i == 1 ? new C5911ly1(Long.valueOf(3031040 - jI), 2550170L) : new C5911ly1(Long.valueOf(jI), 480870L);
        long jLongValue = ((Number) c5911ly1.O).longValue();
        long jLongValue2 = ((Number) c5911ly1.P).longValue();
        for (int i3 = 0; i3 < 19; i3++) {
            if (c8387vC.c[i3]) {
                long j = ((long) c8387vC.a[i3]) - jLongValue;
                long j2 = ((long) c8387vC.b[i3]) - jLongValue2;
                if ((j2 * j2) + (j * j) < 22412485264L) {
                    return true;
                }
            }
        }
        return false;
    }
}
