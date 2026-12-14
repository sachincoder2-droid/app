package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: xQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8979xQ implements InterfaceC7907tQ {
    public final AbstractC8175uQ O;
    public final InterfaceC5041ii P;
    public final AtomicReference Q = new AtomicReference(null);
    public final Object R = new Object();
    public final C5052ik1 S;
    public final C2508Yc2 T;
    public final RF0 U;
    public final C5319jk1 V;
    public final C5319jk1 W;
    public final RF0 X;
    public final C7855tD Y;
    public final C7855tD Z;
    public final RF0 a0;
    public RF0 b0;
    public boolean c0;
    public C8979xQ d0;
    public int e0;
    public final C5597kn f0;
    public final C7639sQ g0;
    public boolean h0;

    public C8979xQ(AbstractC8175uQ abstractC8175uQ, C8406vG2 c8406vG2) {
        this.O = abstractC8175uQ;
        this.P = c8406vG2;
        C5052ik1 c5052ik1 = new C5052ik1(new C5319jk1());
        this.S = c5052ik1;
        C2508Yc2 c2508Yc2 = new C2508Yc2();
        if (abstractC8175uQ.c()) {
            c2508Yc2.X = new C1495Oj1();
        }
        if (abstractC8175uQ.e()) {
            c2508Yc2.e();
        }
        this.T = c2508Yc2;
        this.U = new RF0(10);
        this.V = new C5319jk1();
        this.W = new C5319jk1();
        this.X = new RF0(10);
        C7855tD c7855tD = new C7855tD();
        this.Y = c7855tD;
        C7855tD c7855tD2 = new C7855tD();
        this.Z = c7855tD2;
        this.a0 = new RF0(10);
        this.b0 = new RF0(10);
        C5597kn c5597kn = new C5597kn();
        c5597kn.a = false;
        this.f0 = c5597kn;
        C7639sQ c7639sQ = new C7639sQ(c8406vG2, abstractC8175uQ, c2508Yc2, c5052ik1, c7855tD, c7855tD2, this);
        abstractC8175uQ.l(c7639sQ);
        this.g0 = c7639sQ;
        boolean z = abstractC8175uQ instanceof HO1;
        int i = AbstractC6024mO.a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x0053, LOOP:0: B:11:0x0023->B:23:0x005d, LOOP_END, TryCatch #0 {all -> 0x0053, blocks: (B:4:0x0003, B:6:0x0012, B:8:0x0016, B:11:0x0023, B:13:0x0033, B:15:0x003f, B:17:0x0048, B:20:0x0055, B:23:0x005d, B:24:0x0060), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0065 A[EDGE_INSN: B:31:0x0065->B:25:0x0065 BREAK  A[LOOP:0: B:11:0x0023->B:23:0x005d], SYNTHETIC] */
    public final void A(Object obj) {
        synchronized (this.R) {
            try {
                t(obj);
                Object objE = ((C4249fk1) this.X.P).e(obj);
                if (objE != null) {
                    if (objE instanceof C5319jk1) {
                        C5319jk1 c5319jk1 = (C5319jk1) objE;
                        Object[] objArr = c5319jk1.b;
                        long[] jArr = c5319jk1.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i != length) {
                                        break;
                                        break;
                                    }
                                    i++;
                                } else {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            t((RY) objArr[(i << 3) + i3]);
                                        }
                                        j >>= 8;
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
                    } else {
                        t((RY) objE);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC7907tQ
    public final void a() {
        synchronized (this.R) {
            try {
                C7639sQ c7639sQ = this.g0;
                if (!(!c7639sQ.E)) {
                    Se3.e("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                    throw null;
                }
                if (!this.h0) {
                    this.h0 = true;
                    int i = AbstractC6024mO.a;
                    C7855tD c7855tD = c7639sQ.K;
                    if (c7855tD != null) {
                        g(c7855tD);
                    }
                    boolean z = this.T.P > 0;
                    if (z || (!this.S.O.g())) {
                        C8711wQ c8711wQ = new C8711wQ(this.S);
                        if (z) {
                            this.P.getClass();
                            C2878ad2 c2878ad2H = this.T.h();
                            try {
                                AbstractC5255jW2.k(c2878ad2H, c8711wQ);
                                c2878ad2H.e(true);
                                this.P.clear();
                                this.P.d();
                                c8711wQ.e();
                            } catch (Throwable th) {
                                c2878ad2H.e(false);
                                throw th;
                            }
                        }
                        c8711wQ.d();
                    }
                    C7639sQ c7639sQ2 = this.g0;
                    c7639sQ2.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        c7639sQ2.b.o(c7639sQ2);
                        c7639sQ2.D.a.clear();
                        c7639sQ2.r.clear();
                        c7639sQ2.e.a.y();
                        c7639sQ2.u = null;
                        c7639sQ2.a.clear();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.O.p(this);
    }

    @Override // defpackage.InterfaceC7907tQ
    public final void b(InterfaceC0555Fi0 interfaceC0555Fi0) {
        l((JN) interfaceC0555Fi0);
    }

    public final void c() {
        this.Q.set(null);
        this.Y.a.y();
        this.Z.a.y();
        C5052ik1 c5052ik1 = this.S;
        if (!(!c5052ik1.O.g())) {
            return;
        }
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        if (!(!c5052ik1.O.g())) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = c5052ik1.iterator();
            while (true) {
                C1083Kk0 c1083Kk0 = (C1083Kk0) it;
                if (!c1083Kk0.hasNext()) {
                    Trace.endSection();
                    return;
                } else {
                    InterfaceC7917tS1 interfaceC7917tS1 = (InterfaceC7917tS1) c1083Kk0.next();
                    c1083Kk0.remove();
                    interfaceC7917tS1.c();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void d(Object obj, boolean z) {
        int i;
        Object objE = ((C4249fk1) this.U.P).e(obj);
        if (objE == null) {
            return;
        }
        boolean z2 = objE instanceof C5319jk1;
        C5319jk1 c5319jk1 = this.V;
        C5319jk1 c5319jk2 = this.W;
        RF0 rf0 = this.a0;
        if (!z2) {
            BO1 bo1 = (BO1) objE;
            if (rf0.F(obj, bo1) || bo1.b(obj) == 1) {
                return;
            }
            if (bo1.g == null || z) {
                c5319jk1.a(bo1);
                return;
            } else {
                c5319jk2.a(bo1);
                return;
            }
        }
        C5319jk1 c5319jk3 = (C5319jk1) objE;
        Object[] objArr = c5319jk3.b;
        long[] jArr = c5319jk3.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((j & 255) < 128) {
                        BO1 bo2 = (BO1) objArr[(i2 << 3) + i5];
                        if (!rf0.F(obj, bo2) && bo2.b(obj) != 1) {
                            if (bo2.g == null || z) {
                                c5319jk1.a(bo2);
                            } else {
                                c5319jk2.a(bo2);
                            }
                        }
                        i = 8;
                    } else {
                        i = i3;
                    }
                    j >>= i;
                    i5++;
                    i3 = i;
                }
                if (i4 != i3) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:194:0x00d4 A[EDGE_INSN: B:194:0x00d4->B:37:0x00d4 BREAK  A[LOOP:2: B:24:0x007b->B:35:0x00bf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0194 A[EDGE_INSN: B:216:0x0194->B:72:0x0194 BREAK  A[LOOP:13: B:59:0x0150->B:70:0x018c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bf A[LOOP:2: B:24:0x007b->B:35:0x00bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x018c A[LOOP:13: B:59:0x0150->B:70:0x018c, LOOP_END] */
    public final void e(Set set, boolean z) {
        RF0 rf0;
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        boolean zC;
        Object[] objArr;
        long[] jArr3;
        Object[] objArr2;
        long[] jArr4;
        long[] jArr5;
        int i3;
        long[] jArr6;
        int i4;
        int i5;
        int i6;
        boolean zG;
        Object[] objArr3;
        int i7;
        Object[] objArr4;
        Object[] objArr5;
        RF0 rf1;
        Object[] objArr6;
        RF0 rf2;
        int i8;
        int i9;
        int i10;
        boolean z2 = set instanceof FY1;
        RF0 rf3 = this.X;
        char c = 7;
        long j = -9187201950435737472L;
        int i11 = 8;
        if (z2) {
            C5319jk1 c5319jk1 = ((FY1) set).O;
            Object[] objArr7 = c5319jk1.b;
            long[] jArr7 = c5319jk1.a;
            int length = jArr7.length - 2;
            if (length >= 0) {
                int i12 = 0;
                while (true) {
                    long j2 = jArr7[i12];
                    if ((((~j2) << c) & j2 & j) != j) {
                        int i13 = 8 - ((~(i12 - length)) >>> 31);
                        int i14 = 0;
                        while (i14 < i13) {
                            if ((j2 & 255) < 128) {
                                Object obj = objArr7[(i12 << 3) + i14];
                                if (obj instanceof BO1) {
                                    ((BO1) obj).b(null);
                                } else {
                                    d(obj, z);
                                    Object objE = ((C4249fk1) rf3.P).e(obj);
                                    if (objE != null) {
                                        if (objE instanceof C5319jk1) {
                                            C5319jk1 c5319jk2 = (C5319jk1) objE;
                                            Object[] objArr8 = c5319jk2.b;
                                            long[] jArr8 = c5319jk2.a;
                                            int length2 = jArr8.length - 2;
                                            if (length2 >= 0) {
                                                objArr6 = objArr7;
                                                rf2 = rf3;
                                                int i15 = 0;
                                                while (true) {
                                                    long j3 = jArr8[i15];
                                                    i8 = i13;
                                                    i9 = i14;
                                                    if ((((~j3) << c) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                        if (i15 != length2) {
                                                            break;
                                                            break;
                                                        }
                                                        i15++;
                                                        i13 = i8;
                                                        i14 = i9;
                                                        c = 7;
                                                    } else {
                                                        int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                                        for (int i17 = 0; i17 < i16; i17++) {
                                                            if ((j3 & 255) < 128) {
                                                                d((RY) objArr8[(i15 << 3) + i17], z);
                                                            }
                                                            j3 >>= 8;
                                                        }
                                                        if (i16 != 8) {
                                                            break;
                                                        }
                                                        if (i15 != length2) {
                                                            break;
                                                        }
                                                        i15++;
                                                        i13 = i8;
                                                        i14 = i9;
                                                        c = 7;
                                                    }
                                                }
                                            }
                                        } else {
                                            objArr6 = objArr7;
                                            rf2 = rf3;
                                            i8 = i13;
                                            i9 = i14;
                                            d((RY) objE, z);
                                        }
                                    }
                                    i10 = 8;
                                }
                                objArr6 = objArr7;
                                rf2 = rf3;
                                i8 = i13;
                                i9 = i14;
                                i10 = 8;
                            } else {
                                objArr6 = objArr7;
                                rf2 = rf3;
                                i8 = i13;
                                i9 = i14;
                                i10 = i11;
                            }
                            j2 >>= i10;
                            i14 = i9 + 1;
                            i11 = i10;
                            rf3 = rf2;
                            i13 = i8;
                            c = 7;
                            objArr7 = objArr6;
                        }
                        objArr5 = objArr7;
                        rf1 = rf3;
                        if (i13 != i11) {
                            break;
                        }
                    } else {
                        objArr5 = objArr7;
                        rf1 = rf3;
                    }
                    if (i12 == length) {
                        break;
                    }
                    i12++;
                    objArr7 = objArr5;
                    rf3 = rf1;
                    c = 7;
                    j = -9187201950435737472L;
                    i11 = 8;
                }
            }
        } else {
            RF0 rf4 = rf3;
            for (Object obj2 : set) {
                if (obj2 instanceof BO1) {
                    ((BO1) obj2).b(null);
                    rf0 = rf4;
                } else {
                    d(obj2, z);
                    rf0 = rf4;
                    Object objE2 = ((C4249fk1) rf0.P).e(obj2);
                    if (objE2 != null) {
                        if (objE2 instanceof C5319jk1) {
                            C5319jk1 c5319jk3 = (C5319jk1) objE2;
                            Object[] objArr9 = c5319jk3.b;
                            long[] jArr9 = c5319jk3.a;
                            int length3 = jArr9.length - 2;
                            if (length3 >= 0) {
                                int i18 = 0;
                                while (true) {
                                    long j4 = jArr9[i18];
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i18 != length3) {
                                            break;
                                            break;
                                        }
                                        i18++;
                                    } else {
                                        int i19 = 8 - ((~(i18 - length3)) >>> 31);
                                        for (int i20 = 0; i20 < i19; i20++) {
                                            if ((j4 & 255) < 128) {
                                                d((RY) objArr9[(i18 << 3) + i20], z);
                                            }
                                            j4 >>= 8;
                                        }
                                        if (i19 != 8) {
                                            break;
                                        } else if (i18 != length3) {
                                            break;
                                        } else {
                                            i18++;
                                        }
                                    }
                                }
                            }
                        } else {
                            d((RY) objE2, z);
                        }
                    }
                }
                rf4 = rf0;
            }
        }
        RF0 rf5 = this.U;
        C5319jk1 c5319jk4 = this.V;
        if (z) {
            C5319jk1 c5319jk5 = this.W;
            if (c5319jk5.h()) {
                C4249fk1 c4249fk1 = (C4249fk1) rf5.P;
                long[] jArr10 = c4249fk1.a;
                int length4 = jArr10.length - 2;
                if (length4 >= 0) {
                    int i21 = 0;
                    while (true) {
                        long j5 = jArr10[i21];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i22 = 8 - ((~(i21 - length4)) >>> 31);
                            int i23 = 0;
                            while (i23 < i22) {
                                if ((j5 & 255) < 128) {
                                    int i24 = (i21 << 3) + i23;
                                    Object obj3 = c4249fk1.b[i24];
                                    Object obj4 = c4249fk1.c[i24];
                                    if (obj4 instanceof C5319jk1) {
                                        C5319jk1 c5319jk6 = (C5319jk1) obj4;
                                        Object[] objArr10 = c5319jk6.b;
                                        long[] jArr11 = c5319jk6.a;
                                        int length5 = jArr11.length - 2;
                                        jArr6 = jArr10;
                                        i4 = length4;
                                        if (length5 >= 0) {
                                            int i25 = 0;
                                            while (true) {
                                                long j6 = jArr11[i25];
                                                i6 = i22;
                                                long[] jArr12 = jArr11;
                                                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i26 = 8 - ((~(i25 - length5)) >>> 31);
                                                    int i27 = 0;
                                                    while (i27 < i26) {
                                                        if ((j6 & 255) < 128) {
                                                            i7 = i21;
                                                            int i28 = (i25 << 3) + i27;
                                                            objArr4 = objArr10;
                                                            BO1 bo1 = (BO1) objArr10[i28];
                                                            if (c5319jk5.c(bo1) || c5319jk4.c(bo1)) {
                                                                c5319jk6.k(i28);
                                                            }
                                                        } else {
                                                            i7 = i21;
                                                            objArr4 = objArr10;
                                                        }
                                                        j6 >>= 8;
                                                        i27++;
                                                        i21 = i7;
                                                        objArr10 = objArr4;
                                                    }
                                                    i5 = i21;
                                                    objArr3 = objArr10;
                                                    if (i26 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    i5 = i21;
                                                    objArr3 = objArr10;
                                                }
                                                if (i25 == length5) {
                                                    break;
                                                }
                                                i25++;
                                                i22 = i6;
                                                jArr11 = jArr12;
                                                i21 = i5;
                                                objArr10 = objArr3;
                                            }
                                        } else {
                                            i5 = i21;
                                            i6 = i22;
                                        }
                                        zG = c5319jk6.g();
                                    } else {
                                        jArr6 = jArr10;
                                        i4 = length4;
                                        i5 = i21;
                                        i6 = i22;
                                        BO1 bo2 = (BO1) obj4;
                                        zG = c5319jk5.c(bo2) || c5319jk4.c(bo2);
                                    }
                                    if (zG) {
                                        c4249fk1.h(i24);
                                    }
                                } else {
                                    jArr6 = jArr10;
                                    i4 = length4;
                                    i5 = i21;
                                    i6 = i22;
                                }
                                j5 >>= 8;
                                i23++;
                                length4 = i4;
                                jArr10 = jArr6;
                                i22 = i6;
                                i21 = i5;
                            }
                            jArr5 = jArr10;
                            int i29 = length4;
                            int i30 = i21;
                            if (i22 != 8) {
                                break;
                            }
                            length4 = i29;
                            i3 = i30;
                        } else {
                            jArr5 = jArr10;
                            i3 = i21;
                        }
                        if (i3 == length4) {
                            break;
                        }
                        i21 = i3 + 1;
                        jArr10 = jArr5;
                    }
                }
                c5319jk5.b();
                j();
                return;
            }
        }
        if (c5319jk4.h()) {
            C4249fk1 c4249fk2 = (C4249fk1) rf5.P;
            long[] jArr13 = c4249fk2.a;
            int length6 = jArr13.length - 2;
            if (length6 >= 0) {
                int i31 = 0;
                while (true) {
                    long j7 = jArr13[i31];
                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i32 = 8 - ((~(i31 - length6)) >>> 31);
                        int i33 = 0;
                        while (i33 < i32) {
                            if ((j7 & 255) < 128) {
                                int i34 = (i31 << 3) + i33;
                                Object obj5 = c4249fk2.b[i34];
                                Object obj6 = c4249fk2.c[i34];
                                if (obj6 instanceof C5319jk1) {
                                    C5319jk1 c5319jk7 = (C5319jk1) obj6;
                                    Object[] objArr11 = c5319jk7.b;
                                    long[] jArr14 = c5319jk7.a;
                                    int length7 = jArr14.length - 2;
                                    if (length7 >= 0) {
                                        long[] jArr15 = jArr13;
                                        i = length6;
                                        int i35 = 0;
                                        while (true) {
                                            long j8 = jArr14[i35];
                                            i2 = i32;
                                            jArr2 = jArr15;
                                            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i36 = 8 - ((~(i35 - length7)) >>> 31);
                                                int i37 = 0;
                                                while (i37 < i36) {
                                                    if ((j8 & 255) < 128) {
                                                        jArr4 = jArr14;
                                                        int i38 = (i35 << 3) + i37;
                                                        objArr2 = objArr11;
                                                        if (c5319jk4.c((BO1) objArr11[i38])) {
                                                            c5319jk7.k(i38);
                                                        }
                                                    } else {
                                                        objArr2 = objArr11;
                                                        jArr4 = jArr14;
                                                    }
                                                    j8 >>= 8;
                                                    i37++;
                                                    jArr14 = jArr4;
                                                    objArr11 = objArr2;
                                                }
                                                objArr = objArr11;
                                                jArr3 = jArr14;
                                                if (i36 != 8) {
                                                    break;
                                                }
                                            } else {
                                                objArr = objArr11;
                                                jArr3 = jArr14;
                                            }
                                            if (i35 == length7) {
                                                break;
                                            }
                                            i35++;
                                            i32 = i2;
                                            jArr15 = jArr2;
                                            jArr14 = jArr3;
                                            objArr11 = objArr;
                                        }
                                    } else {
                                        jArr2 = jArr13;
                                        i = length6;
                                        i2 = i32;
                                    }
                                    zC = c5319jk7.g();
                                } else {
                                    jArr2 = jArr13;
                                    i = length6;
                                    i2 = i32;
                                    zC = c5319jk4.c((BO1) obj6);
                                }
                                if (zC) {
                                    c4249fk2.h(i34);
                                }
                            } else {
                                jArr2 = jArr13;
                                i = length6;
                                i2 = i32;
                            }
                            j7 >>= 8;
                            i33++;
                            length6 = i;
                            i32 = i2;
                            jArr13 = jArr2;
                        }
                        jArr = jArr13;
                        int i39 = length6;
                        if (i32 != 8) {
                            break;
                        } else {
                            length6 = i39;
                        }
                    } else {
                        jArr = jArr13;
                    }
                    if (i31 == length6) {
                        break;
                    }
                    i31++;
                    jArr13 = jArr;
                }
            }
            j();
            c5319jk4.b();
        }
    }

    public final void f() {
        synchronized (this.R) {
            try {
                g(this.Y);
                o();
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.S.O.g()) {
                            C5052ik1 c5052ik1 = this.S;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c5052ik1.O.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c5052ik1.iterator();
                                    while (((Y42) ((C1083Kk0) it).Q).hasNext()) {
                                        InterfaceC7917tS1 interfaceC7917tS1 = (InterfaceC7917tS1) ((Y42) ((C1083Kk0) it).Q).next();
                                        ((C1083Kk0) it).remove();
                                        interfaceC7917tS1.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e) {
                        c();
                        throw e;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final void g(C7855tD c7855tD) throws Throwable {
        C8711wQ c8711wQ;
        boolean z;
        long[] jArr;
        int i;
        boolean z2;
        C8711wQ c8711wQ2;
        long[] jArr2;
        int i2;
        int i3;
        char c;
        long j;
        int i4;
        boolean zG;
        long[] jArr3;
        long[] jArr4;
        InterfaceC5041ii interfaceC5041ii = this.P;
        C7855tD c7855tD2 = this.Z;
        C8711wQ c8711wQ3 = new C8711wQ(this.S);
        try {
            if (c7855tD.a.A()) {
                if (c7855tD2.a.A()) {
                    c8711wQ3.d();
                    return;
                }
                return;
            }
            try {
                Trace.beginSection("Compose:applyChanges");
                try {
                    interfaceC5041ii.getClass();
                    C2878ad2 c2878ad2H = this.T.h();
                    int i5 = 0;
                    try {
                        c7855tD.x(interfaceC5041ii, c2878ad2H, c8711wQ3);
                        boolean z3 = true;
                        c2878ad2H.e(true);
                        interfaceC5041ii.d();
                        Trace.endSection();
                        c8711wQ3.e();
                        ArrayList arrayList = (ArrayList) c8711wQ3.e;
                        if (!arrayList.isEmpty()) {
                            Trace.beginSection("Compose:sideeffects");
                            try {
                                int size = arrayList.size();
                                for (int i6 = 0; i6 < size; i6++) {
                                    ((InterfaceC0035Ai0) arrayList.get(i6)).a();
                                }
                                arrayList.clear();
                                Trace.endSection();
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        }
                        if (this.c0) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.c0 = false;
                                C4249fk1 c4249fk1 = (C4249fk1) this.U.P;
                                long[] jArr5 = c4249fk1.a;
                                int length = jArr5.length - 2;
                                if (length >= 0) {
                                    int i7 = 0;
                                    while (true) {
                                        long j2 = jArr5[i7];
                                        char c2 = 7;
                                        long j3 = -9187201950435737472L;
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i8 = 8;
                                            int i9 = 8 - ((~(i7 - length)) >>> 31);
                                            while (i5 < i9) {
                                                if ((j2 & 255) < 128) {
                                                    int i10 = (i7 << 3) + i5;
                                                    Object obj = c4249fk1.b[i10];
                                                    Object obj2 = c4249fk1.c[i10];
                                                    if (obj2 instanceof C5319jk1) {
                                                        C5319jk1 c5319jk1 = (C5319jk1) obj2;
                                                        Object[] objArr = c5319jk1.b;
                                                        long[] jArr6 = c5319jk1.a;
                                                        int length2 = jArr6.length - 2;
                                                        c8711wQ2 = c8711wQ3;
                                                        jArr2 = jArr5;
                                                        if (length2 >= 0) {
                                                            int i11 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j4 = jArr6[i11];
                                                                    i2 = length;
                                                                    i3 = i7;
                                                                    c = 7;
                                                                    j = -9187201950435737472L;
                                                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                                                        int i13 = 0;
                                                                        while (i13 < i12) {
                                                                            if ((j4 & 255) < 128) {
                                                                                jArr4 = jArr6;
                                                                                int i14 = (i11 << 3) + i13;
                                                                                if (!((BO1) objArr[i14]).a()) {
                                                                                    c5319jk1.k(i14);
                                                                                }
                                                                            } else {
                                                                                jArr4 = jArr6;
                                                                            }
                                                                            j4 >>= 8;
                                                                            i13++;
                                                                            jArr6 = jArr4;
                                                                        }
                                                                        jArr3 = jArr6;
                                                                        z2 = true;
                                                                        if (i12 != 8) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        jArr3 = jArr6;
                                                                        z2 = true;
                                                                    }
                                                                    if (i11 == length2) {
                                                                        break;
                                                                    }
                                                                    i11++;
                                                                    length = i2;
                                                                    i7 = i3;
                                                                    jArr6 = jArr3;
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            i2 = length;
                                                            i3 = i7;
                                                            c = 7;
                                                            j = -9187201950435737472L;
                                                            z2 = true;
                                                        }
                                                        zG = c5319jk1.g();
                                                    } else {
                                                        c8711wQ2 = c8711wQ3;
                                                        jArr2 = jArr5;
                                                        i2 = length;
                                                        i3 = i7;
                                                        c = c2;
                                                        j = -9187201950435737472L;
                                                        z2 = true;
                                                        zG = !((BO1) obj2).a();
                                                    }
                                                    if (zG) {
                                                        c4249fk1.h(i10);
                                                    }
                                                    i4 = 8;
                                                } else {
                                                    z2 = z3;
                                                    c8711wQ2 = c8711wQ3;
                                                    jArr2 = jArr5;
                                                    i2 = length;
                                                    i3 = i7;
                                                    c = c2;
                                                    j = j3;
                                                    i4 = i8;
                                                }
                                                j2 >>= i4;
                                                i5++;
                                                i8 = i4;
                                                c2 = c;
                                                j3 = j;
                                                c8711wQ3 = c8711wQ2;
                                                jArr5 = jArr2;
                                                length = i2;
                                                i7 = i3;
                                                z3 = z2;
                                            }
                                            z = z3;
                                            c8711wQ = c8711wQ3;
                                            jArr = jArr5;
                                            int i15 = length;
                                            int i16 = i7;
                                            if (i9 != i8) {
                                                break;
                                            }
                                            length = i15;
                                            i = i16;
                                        } else {
                                            z = z3;
                                            c8711wQ = c8711wQ3;
                                            jArr = jArr5;
                                            i = i7;
                                        }
                                        if (i == length) {
                                            break;
                                        }
                                        i7 = i + 1;
                                        c8711wQ3 = c8711wQ;
                                        jArr5 = jArr;
                                        z3 = z;
                                        i5 = 0;
                                    }
                                } else {
                                    c8711wQ = c8711wQ3;
                                }
                                j();
                                Trace.endSection();
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            c8711wQ = c8711wQ3;
                        }
                        if (c7855tD2.a.A()) {
                            c8711wQ.d();
                            return;
                        }
                        return;
                    } catch (Throwable th4) {
                        try {
                            c2878ad2H.e(false);
                            throw th4;
                        } catch (Throwable th5) {
                            th = th5;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
        }
        if (c7855tD2.a.A()) {
            c8711wQ3.d();
        }
        throw th;
    }

    public final void h() {
        synchronized (this.R) {
            try {
                if (this.Z.a.B()) {
                    g(this.Z);
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.S.O.g()) {
                            C5052ik1 c5052ik1 = this.S;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c5052ik1.O.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c5052ik1.iterator();
                                    while (((Y42) ((C1083Kk0) it).Q).hasNext()) {
                                        InterfaceC7917tS1 interfaceC7917tS1 = (InterfaceC7917tS1) ((Y42) ((C1083Kk0) it).Q).next();
                                        ((C1083Kk0) it).remove();
                                        interfaceC7917tS1.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e) {
                        c();
                        throw e;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final void i() {
        synchronized (this.R) {
            try {
                this.g0.u = null;
                if (!this.S.O.g()) {
                    C5052ik1 c5052ik1 = this.S;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c5052ik1.O.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c5052ik1.iterator();
                            while (true) {
                                C1083Kk0 c1083Kk0 = (C1083Kk0) it;
                                if (!c1083Kk0.hasNext()) {
                                    break;
                                }
                                InterfaceC7917tS1 interfaceC7917tS1 = (InterfaceC7917tS1) c1083Kk0.next();
                                c1083Kk0.remove();
                                interfaceC7917tS1.c();
                            }
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.S.O.g()) {
                            C5052ik1 c5052ik2 = this.S;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c5052ik2.O.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it2 = c5052ik2.iterator();
                                    while (true) {
                                        C1083Kk0 c1083Kk1 = (C1083Kk0) it2;
                                        if (!c1083Kk1.hasNext()) {
                                            break;
                                        }
                                        InterfaceC7917tS1 interfaceC7917tS2 = (InterfaceC7917tS1) c1083Kk1.next();
                                        c1083Kk1.remove();
                                        interfaceC7917tS2.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            }
                        }
                        throw th2;
                    } catch (Exception e) {
                        c();
                        throw e;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public final void j() {
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        int i3;
        int i4;
        boolean zG;
        Object[] objArr;
        long[] jArr3;
        Object[] objArr2;
        long[] jArr4;
        C8979xQ c8979xQ = this;
        C4249fk1 c4249fk1 = (C4249fk1) c8979xQ.X.P;
        long[] jArr5 = c4249fk1.a;
        int length = jArr5.length - 2;
        long j = 255;
        char c = 7;
        long j2 = -9187201950435737472L;
        int i5 = 8;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j3 = jArr5[i6];
                if ((((~j3) << c) & j3 & j2) != j2) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j3 & j) < 128) {
                            int i9 = (i6 << 3) + i8;
                            Object obj = c4249fk1.b[i9];
                            Object obj2 = c4249fk1.c[i9];
                            boolean z = obj2 instanceof C5319jk1;
                            RF0 rf0 = c8979xQ.U;
                            if (z) {
                                C5319jk1 c5319jk1 = (C5319jk1) obj2;
                                Object[] objArr3 = c5319jk1.b;
                                long[] jArr6 = c5319jk1.a;
                                int length2 = jArr6.length - 2;
                                jArr2 = jArr5;
                                i = length;
                                if (length2 >= 0) {
                                    int i10 = 0;
                                    while (true) {
                                        long j4 = jArr6[i10];
                                        i2 = i7;
                                        i3 = i8;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                            int i12 = 0;
                                            while (i12 < i11) {
                                                if ((j4 & 255) < 128) {
                                                    jArr4 = jArr6;
                                                    int i13 = (i10 << 3) + i12;
                                                    objArr2 = objArr3;
                                                    if (!((C4249fk1) rf0.P).b((RY) objArr3[i13])) {
                                                        c5319jk1.k(i13);
                                                    }
                                                } else {
                                                    objArr2 = objArr3;
                                                    jArr4 = jArr6;
                                                }
                                                j4 >>= 8;
                                                i12++;
                                                jArr6 = jArr4;
                                                objArr3 = objArr2;
                                            }
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                            if (i11 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                        }
                                        if (i10 == length2) {
                                            break;
                                        }
                                        i10++;
                                        i7 = i2;
                                        i8 = i3;
                                        jArr6 = jArr3;
                                        objArr3 = objArr;
                                    }
                                } else {
                                    i2 = i7;
                                    i3 = i8;
                                }
                                zG = c5319jk1.g();
                            } else {
                                jArr2 = jArr5;
                                i = length;
                                i2 = i7;
                                i3 = i8;
                                zG = !((C4249fk1) rf0.P).b((RY) obj2);
                            }
                            if (zG) {
                                c4249fk1.h(i9);
                            }
                            i4 = 8;
                        } else {
                            jArr2 = jArr5;
                            i = length;
                            i2 = i7;
                            i3 = i8;
                            i4 = i5;
                        }
                        j3 >>= i4;
                        i8 = i3 + 1;
                        i5 = i4;
                        jArr5 = jArr2;
                        length = i;
                        i7 = i2;
                        j = 255;
                        c8979xQ = this;
                    }
                    jArr = jArr5;
                    int i14 = length;
                    if (i7 != i5) {
                        break;
                    } else {
                        length = i14;
                    }
                } else {
                    jArr = jArr5;
                }
                if (i6 == length) {
                    break;
                }
                i6++;
                c8979xQ = this;
                jArr5 = jArr;
                j = 255;
                c = 7;
                j2 = -9187201950435737472L;
                i5 = 8;
            }
        }
        C5319jk1 c5319jk2 = this.W;
        if (!c5319jk2.h()) {
            return;
        }
        Object[] objArr4 = c5319jk2.b;
        long[] jArr7 = c5319jk2.a;
        int length3 = jArr7.length - 2;
        if (length3 < 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            long j5 = jArr7[i15];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i16 = 8 - ((~(i15 - length3)) >>> 31);
                for (int i17 = 0; i17 < i16; i17++) {
                    if ((j5 & 255) < 128) {
                        int i18 = (i15 << 3) + i17;
                        if (!(((BO1) objArr4[i18]).g != null)) {
                            c5319jk2.k(i18);
                        }
                    }
                    j5 >>= 8;
                }
                if (i16 != 8) {
                    return;
                }
            }
            if (i15 == length3) {
                return;
            } else {
                i15++;
            }
        }
    }

    public final void k(JN jn) throws Exception {
        try {
            synchronized (this.R) {
                n();
                RF0 rf0 = this.b0;
                this.b0 = new RF0(10);
                try {
                    u();
                    C7639sQ c7639sQ = this.g0;
                    if (!c7639sQ.e.a.A()) {
                        AbstractC5255jW2.c("Expected applyChanges() to have been called");
                        throw null;
                    }
                    c7639sQ.p(rf0, jn);
                } catch (Exception e) {
                    this.b0 = rf0;
                    throw e;
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.S.O.g()) {
                    C5052ik1 c5052ik1 = this.S;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c5052ik1.O.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c5052ik1.iterator();
                            while (((Y42) ((C1083Kk0) it).Q).hasNext()) {
                                InterfaceC7917tS1 interfaceC7917tS1 = (InterfaceC7917tS1) ((Y42) ((C1083Kk0) it).Q).next();
                                ((C1083Kk0) it).remove();
                                interfaceC7917tS1.c();
                            }
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                }
                throw th;
            } catch (Exception e2) {
                c();
                throw e2;
            }
        }
    }

    public final void l(JN jn) {
        if (!this.h0) {
            this.O.a(this, jn);
        } else {
            Se3.e("The composition is disposed");
            throw null;
        }
    }

    public final void m() {
        synchronized (this.R) {
            try {
                boolean z = this.T.P > 0;
                if (z || (!this.S.O.g())) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        C8711wQ c8711wQ = new C8711wQ(this.S);
                        if (z) {
                            this.P.getClass();
                            C2878ad2 c2878ad2H = this.T.h();
                            try {
                                AbstractC5255jW2.e(c2878ad2H, c8711wQ);
                                c2878ad2H.e(true);
                                this.P.d();
                                c8711wQ.e();
                            } catch (Throwable th) {
                                c2878ad2H.e(false);
                                throw th;
                            }
                        }
                        c8711wQ.d();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                ((C4249fk1) this.U.P).a();
                ((C4249fk1) this.X.P).a();
                ((C4249fk1) this.b0.P).a();
                this.Y.a.y();
                this.Z.a.y();
                C7639sQ c7639sQ = this.g0;
                c7639sQ.D.a.clear();
                c7639sQ.r.clear();
                c7639sQ.e.a.y();
                c7639sQ.u = null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void n() {
        AtomicReference atomicReference = this.Q;
        Object obj = AbstractC6327nW2.a;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                AbstractC5255jW2.d("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                e((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                AbstractC5255jW2.d("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                e(set, true);
            }
        }
    }

    public final void o() {
        AtomicReference atomicReference = this.Q;
        Object andSet = atomicReference.getAndSet(null);
        if (AbstractC2894ag3.b(andSet, AbstractC6327nW2.a)) {
            return;
        }
        if (andSet instanceof Set) {
            e((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                e(set, false);
            }
            return;
        }
        if (andSet == null) {
            AbstractC5255jW2.d("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        AbstractC5255jW2.d("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    public final void p(ArrayList arrayList) throws Exception {
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            }
            ((AbstractC3442cj1) ((C5911ly1) arrayList.get(i)).O).getClass();
            if (!AbstractC2894ag3.b(null, this)) {
                break;
            } else {
                i++;
            }
        }
        AbstractC5255jW2.l(z);
        try {
            C7639sQ c7639sQ = this.g0;
            c7639sQ.getClass();
            try {
                c7639sQ.G(arrayList);
                c7639sQ.j();
            } catch (Throwable th) {
                c7639sQ.a();
                throw th;
            }
        } catch (Throwable th2) {
            C5052ik1 c5052ik1 = this.S;
            try {
                if (!c5052ik1.O.g()) {
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c5052ik1.O.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c5052ik1.iterator();
                            while (true) {
                                C1083Kk0 c1083Kk0 = (C1083Kk0) it;
                                if (!c1083Kk0.hasNext()) {
                                    break;
                                }
                                InterfaceC7917tS1 interfaceC7917tS1 = (InterfaceC7917tS1) c1083Kk0.next();
                                c1083Kk0.remove();
                                interfaceC7917tS1.c();
                            }
                            Trace.endSection();
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                }
                throw th2;
            } catch (Exception e) {
                c();
                throw e;
            }
        }
    }

    public final int q(BO1 bo1, Object obj) {
        C8979xQ c8979xQ;
        int i = bo1.a;
        if ((i & 2) != 0) {
            bo1.a = i | 4;
        }
        C5695l9 c5695l9 = bo1.c;
        if (c5695l9 != null && c5695l9.a()) {
            if (!this.T.i(c5695l9)) {
                synchronized (this.R) {
                    c8979xQ = this.d0;
                }
                if (c8979xQ != null) {
                    C7639sQ c7639sQ = c8979xQ.g0;
                    if (c7639sQ.E && c7639sQ.h0(bo1, obj)) {
                        return 4;
                    }
                }
                return 1;
            }
            if (bo1.d != null) {
                return s(bo1, c5695l9, obj);
            }
        }
        return 1;
    }

    public final void r() {
        C8979xQ c8979xQ;
        synchronized (this.R) {
            try {
                for (Object obj : this.T.Q) {
                    BO1 bo1 = obj instanceof BO1 ? (BO1) obj : null;
                    if (bo1 != null && (c8979xQ = bo1.b) != null) {
                        c8979xQ.q(bo1, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:64:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00dc A[Catch: all -> 0x0043, LOOP:0: B:50:0x009a->B:65:0x00dc, LOOP_END, TryCatch #0 {all -> 0x0043, blocks: (B:4:0x000b, B:6:0x0011, B:9:0x001c, B:11:0x0020, B:13:0x0026, B:19:0x0037, B:20:0x003c, B:21:0x003d, B:22:0x0042, B:27:0x0049, B:29:0x004f, B:37:0x005c, B:39:0x0061, B:40:0x006e, B:42:0x0072, B:43:0x007f, B:45:0x008b, B:47:0x008f, B:50:0x009a, B:52:0x00ad, B:54:0x00b9, B:56:0x00c3, B:61:0x00d2, B:65:0x00dc, B:66:0x00e0, B:69:0x00e5), top: B:81:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e5 A[Catch: all -> 0x0043, EDGE_INSN: B:69:0x00e5->B:70:0x00ea BREAK  A[LOOP:0: B:50:0x009a->B:65:0x00dc], TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:4:0x000b, B:6:0x0011, B:9:0x001c, B:11:0x0020, B:13:0x0026, B:19:0x0037, B:20:0x003c, B:21:0x003d, B:22:0x0042, B:27:0x0049, B:29:0x004f, B:37:0x005c, B:39:0x0061, B:40:0x006e, B:42:0x0072, B:43:0x007f, B:45:0x008b, B:47:0x008f, B:50:0x009a, B:52:0x00ad, B:54:0x00b9, B:56:0x00c3, B:61:0x00d2, B:65:0x00dc, B:66:0x00e0, B:69:0x00e5), top: B:81:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5 A[SYNTHETIC] */
    public final int s(BO1 bo1, C5695l9 c5695l9, Object obj) {
        int i;
        synchronized (this.R) {
            try {
                C8979xQ c8979xQ = this.d0;
                C8979xQ c8979xQ2 = null;
                if (c8979xQ != null) {
                    C2508Yc2 c2508Yc2 = this.T;
                    int i2 = this.e0;
                    if (!(!c2508Yc2.T)) {
                        AbstractC5255jW2.c("Writer is active");
                        throw null;
                    }
                    if (i2 < 0 || i2 >= c2508Yc2.P) {
                        AbstractC5255jW2.c("Invalid group index");
                        throw null;
                    }
                    if (c2508Yc2.i(c5695l9)) {
                        int iS = AbstractC9264yU0.s(i2, c2508Yc2.O) + i2;
                        int i3 = c5695l9.a;
                        if (i2 > i3 || i3 >= iS) {
                            c8979xQ = null;
                        }
                    } else {
                        c8979xQ = null;
                    }
                    c8979xQ2 = c8979xQ;
                }
                if (c8979xQ2 == null) {
                    C7639sQ c7639sQ = this.g0;
                    if (!(c7639sQ.E && c7639sQ.h0(bo1, obj))) {
                        u();
                        if (obj != null) {
                            if (obj instanceof RY) {
                                Object objE = ((C4249fk1) this.b0.P).e(bo1);
                                if (objE != null) {
                                    if (!(objE instanceof C5319jk1)) {
                                        if (objE != H53.X) {
                                            this.b0.y(bo1, obj);
                                            break;
                                        }
                                    } else {
                                        C5319jk1 c5319jk1 = (C5319jk1) objE;
                                        Object[] objArr = c5319jk1.b;
                                        long[] jArr = c5319jk1.a;
                                        int length = jArr.length - 2;
                                        if (length < 0) {
                                            this.b0.y(bo1, obj);
                                            break;
                                        }
                                        int i4 = 0;
                                        loop0: while (true) {
                                            long j = jArr[i4];
                                            if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                                if (i4 == length) {
                                                    this.b0.y(bo1, obj);
                                                    break;
                                                }
                                                i4++;
                                            } else {
                                                int i5 = 8;
                                                int i6 = 8 - ((~(i4 - length)) >>> 31);
                                                int i7 = 0;
                                                while (i7 < i6) {
                                                    if ((j & 255) >= 128) {
                                                        i = i5;
                                                    } else {
                                                        if (objArr[(i4 << 3) + i7] == H53.X) {
                                                            break loop0;
                                                        }
                                                        i = 8;
                                                    }
                                                    j >>= i;
                                                    i7++;
                                                    i5 = i;
                                                }
                                                if (i6 == i5) {
                                                    if (i4 == length) {
                                                        i4++;
                                                    }
                                                }
                                                this.b0.y(bo1, obj);
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    this.b0.y(bo1, obj);
                                    break;
                                }
                            } else {
                                ((C4249fk1) this.b0.P).i(bo1, H53.X);
                            }
                        } else {
                            ((C4249fk1) this.b0.P).i(bo1, H53.X);
                        }
                    } else {
                        return 4;
                    }
                }
                if (c8979xQ2 != null) {
                    return c8979xQ2.s(bo1, c5695l9, obj);
                }
                this.O.i(this);
                return this.g0.E ? 3 : 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t(Object obj) {
        Object objE = ((C4249fk1) this.U.P).e(obj);
        if (objE == null) {
            return;
        }
        boolean z = objE instanceof C5319jk1;
        RF0 rf0 = this.a0;
        if (!z) {
            BO1 bo1 = (BO1) objE;
            if (bo1.b(obj) == 4) {
                rf0.y(obj, bo1);
                return;
            }
            return;
        }
        C5319jk1 c5319jk1 = (C5319jk1) objE;
        Object[] objArr = c5319jk1.b;
        long[] jArr = c5319jk1.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        BO1 bo2 = (BO1) objArr[(i << 3) + i3];
                        if (bo2.b(obj) == 4) {
                            rf0.y(obj, bo2);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void u() {
        if (this.f0.a) {
            return;
        }
        this.O.getClass();
        AbstractC2894ag3.b(null, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[LOOP:0: B:7:0x001c->B:21:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008b A[SYNTHETIC] */
    public final boolean v(Set set) {
        boolean z = set instanceof FY1;
        RF0 rf0 = this.X;
        RF0 rf1 = this.U;
        if (z) {
            C5319jk1 c5319jk1 = ((FY1) set).O;
            Object[] objArr = c5319jk1.b;
            long[] jArr = c5319jk1.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                loop0: while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i << 3) + i3];
                                if (((C4249fk1) rf1.P).b(obj) || ((C4249fk1) rf0.P).b(obj)) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 == 8) {
                            if (i != length) {
                                i++;
                            }
                        }
                    } else if (i != length) {
                        i++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (((C4249fk1) rf1.P).b(obj2) || ((C4249fk1) rf0.P).b(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean w() {
        boolean zK;
        synchronized (this.R) {
            try {
                n();
                try {
                    RF0 rf0 = this.b0;
                    this.b0 = new RF0(10);
                    try {
                        u();
                        zK = this.g0.K(rf0);
                        if (!zK) {
                            o();
                        }
                    } catch (Exception e) {
                        this.b0 = rf0;
                        throw e;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.S.O.g()) {
                            C5052ik1 c5052ik1 = this.S;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c5052ik1.O.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c5052ik1.iterator();
                                    while (((Y42) ((C1083Kk0) it).Q).hasNext()) {
                                        InterfaceC7917tS1 interfaceC7917tS1 = (InterfaceC7917tS1) ((Y42) ((C1083Kk0) it).Q).next();
                                        ((C1083Kk0) it).remove();
                                        interfaceC7917tS1.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e2) {
                        c();
                        throw e2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return zK;
    }

    public final void x() {
        this.c0 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y(FY1 fy1) {
        Object obj;
        while (true) {
            Object obj2 = this.Q.get();
            if (obj2 == null ? true : obj2.equals(AbstractC6327nW2.a)) {
                obj = fy1;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, fy1};
            } else {
                if (!(obj2 instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.Q).toString());
                }
                Set[] setArr = (Set[]) obj2;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = fy1;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.Q;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.R) {
                            o();
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    public final void z(Object obj) {
        BO1 bo1C;
        boolean z;
        boolean z2;
        int i;
        int i2;
        C7639sQ c7639sQ = this.g0;
        if (c7639sQ.z <= 0 && (bo1C = c7639sQ.C()) != null) {
            boolean z3 = true;
            int i3 = bo1C.a | 1;
            bo1C.a = i3;
            if ((i3 & 32) == 0) {
                C2431Xj1 c2431Xj1 = bo1C.f;
                if (c2431Xj1 == null) {
                    c2431Xj1 = new C2431Xj1();
                    bo1C.f = c2431Xj1;
                }
                int i4 = bo1C.e;
                int iB = c2431Xj1.b(obj);
                if (iB < 0) {
                    iB = ~iB;
                    i2 = -1;
                } else {
                    i2 = c2431Xj1.c[iB];
                }
                c2431Xj1.b[iB] = obj;
                c2431Xj1.c[iB] = i4;
                if (i2 == bo1C.e) {
                    return;
                }
            }
            if (obj instanceof AbstractC4526gm2) {
                ((AbstractC4526gm2) obj).g(1);
            }
            this.U.y(obj, bo1C);
            if (obj instanceof RY) {
                RY ry = (RY) obj;
                PY pyI = ry.i();
                RF0 rf0 = this.X;
                rf0.G(obj);
                C2431Xj1 c2431Xj2 = pyI.e;
                Object[] objArr = c2431Xj2.b;
                long[] jArr = c2431Xj2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j = jArr[i5];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8;
                            int i7 = 8 - ((~(i5 - length)) >>> 31);
                            int i8 = 0;
                            while (i8 < i7) {
                                if ((j & 255) < 128) {
                                    InterfaceC4258fm2 interfaceC4258fm2 = (InterfaceC4258fm2) objArr[(i5 << 3) + i8];
                                    if (interfaceC4258fm2 instanceof AbstractC4526gm2) {
                                        z2 = true;
                                        ((AbstractC4526gm2) interfaceC4258fm2).g(1);
                                    } else {
                                        z2 = true;
                                    }
                                    rf0.y(interfaceC4258fm2, obj);
                                    i = 8;
                                } else {
                                    z2 = z3;
                                    i = i6;
                                }
                                j >>= i;
                                i8++;
                                i6 = i;
                                z3 = z2;
                            }
                            z = z3;
                            if (i7 != i6) {
                                break;
                            }
                        } else {
                            z = z3;
                        }
                        if (i5 == length) {
                            break;
                        }
                        i5++;
                        z3 = z;
                    }
                }
                Object obj2 = pyI.f;
                C4249fk1 c4249fk1 = bo1C.g;
                if (c4249fk1 == null) {
                    c4249fk1 = new C4249fk1();
                    bo1C.g = c4249fk1;
                }
                c4249fk1.i(ry, obj2);
            }
        }
    }
}
