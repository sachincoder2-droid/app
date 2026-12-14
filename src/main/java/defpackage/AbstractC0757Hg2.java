package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Hg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0757Hg2 {
    public static final C2231Vl1 a = new C2231Vl1(8);
    public static final Object b = new Object();
    public static C0549Fg2 c;
    public static int d;
    public static final C6385nj e;
    public static final C0991Jn0 f;
    public static List g;
    public static List h;
    public static final AtomicReference i;
    public static final AbstractC0133Bg2 j;
    public static final C3173bj k;

    static {
        C0549Fg2 c0549Fg2 = C0549Fg2.S;
        c = c0549Fg2;
        d = 2;
        C6385nj c6385nj = new C6385nj();
        c6385nj.Q = new int[16];
        c6385nj.R = new int[16];
        int[] iArr = new int[16];
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            iArr[i2] = i3;
            i2 = i3;
        }
        c6385nj.S = iArr;
        e = c6385nj;
        C0991Jn0 c0991Jn0 = new C0991Jn0((char) 0, 11);
        c0991Jn0.Q = new int[16];
        c0991Jn0.R = new MR2[16];
        f = c0991Jn0;
        Q50 q50 = Q50.O;
        g = q50;
        h = q50;
        int i4 = d;
        d = i4 + 1;
        C8273um0 c8273um0 = new C8273um0(i4, c0549Fg2);
        c = c.i(c8273um0.b);
        AtomicReference atomicReference = new AtomicReference(c8273um0);
        i = atomicReference;
        j = (AbstractC0133Bg2) atomicReference.get();
        k = new C3173bj(0);
    }

    public static final void a() {
        f(C0653Gg2.Q);
    }

    public static final InterfaceC0139Bi0 b(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) {
        if (interfaceC0139Bi0 == null || interfaceC0139Bi1 == null || interfaceC0139Bi0 == interfaceC0139Bi1) {
            return interfaceC0139Bi0 == null ? interfaceC0139Bi1 : interfaceC0139Bi0;
        }
        return new C8005tm0(interfaceC0139Bi0, interfaceC0139Bi1, 2);
    }

    public static final HashMap c(C5855lk1 c5855lk1, C5855lk1 c5855lk2, C0549Fg2 c0549Fg2) {
        long[] jArr;
        int i2;
        C0549Fg2 c0549Fg3;
        long[] jArr2;
        C5319jk1 c5319jk1W = c5855lk2.w();
        int iD = c5855lk1.d();
        if (c5319jk1W != null) {
            C0549Fg2 c0549Fg2H = c5855lk2.e().i(c5855lk2.d()).h(c5855lk2.j);
            Object[] objArr = c5319jk1W.b;
            long[] jArr3 = c5319jk1W.a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return null;
            }
            int i3 = 0;
            HashMap map = null;
            while (true) {
                long j2 = jArr3[i3];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8;
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j2) < 128) {
                            InterfaceC4258fm2 interfaceC4258fm2 = (InterfaceC4258fm2) objArr[(i3 << 3) + i6];
                            AbstractC5061im2 abstractC5061im2D = interfaceC4258fm2.d();
                            AbstractC5061im2 abstractC5061im2S = s(abstractC5061im2D, iD, c0549Fg2);
                            if (abstractC5061im2S == null) {
                                jArr2 = jArr3;
                            } else {
                                jArr2 = jArr3;
                                AbstractC5061im2 abstractC5061im2S2 = s(abstractC5061im2D, iD, c0549Fg2H);
                                if (abstractC5061im2S2 != null && !abstractC5061im2S.equals(abstractC5061im2S2)) {
                                    AbstractC5061im2 abstractC5061im2S3 = s(abstractC5061im2D, c5855lk2.d(), c5855lk2.e());
                                    if (abstractC5061im2S3 == null) {
                                        r();
                                        throw null;
                                    }
                                    AbstractC5061im2 abstractC5061im2E = interfaceC4258fm2.e(abstractC5061im2S2, abstractC5061im2S, abstractC5061im2S3);
                                    if (abstractC5061im2E != null) {
                                        if (map == null) {
                                            map = new HashMap();
                                        }
                                        map.put(abstractC5061im2S, abstractC5061im2E);
                                        map = map;
                                    }
                                }
                            }
                        } else {
                            jArr2 = jArr3;
                        }
                        j2 >>= 8;
                        i6++;
                        i4 = 8;
                        jArr3 = jArr2;
                        iD = iD;
                        c0549Fg2H = c0549Fg2H;
                    }
                    jArr = jArr3;
                    i2 = iD;
                    c0549Fg3 = c0549Fg2H;
                    if (i5 == i4) {
                    }
                    return map;
                }
                jArr = jArr3;
                i2 = iD;
                c0549Fg3 = c0549Fg2H;
                if (i3 == length) {
                    return map;
                }
                i3++;
                jArr3 = jArr;
                iD = i2;
                c0549Fg2H = c0549Fg3;
            }
        }
        return null;
    }

    public static final void d(AbstractC0133Bg2 abstractC0133Bg2) {
        int i2;
        if (c.f(abstractC0133Bg2.d())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: id=");
        sb.append(abstractC0133Bg2.d());
        sb.append(", disposed=");
        sb.append(abstractC0133Bg2.c);
        sb.append(", applied=");
        C5855lk1 c5855lk1 = abstractC0133Bg2 instanceof C5855lk1 ? (C5855lk1) abstractC0133Bg2 : null;
        sb.append(c5855lk1 != null ? Boolean.valueOf(c5855lk1.m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (b) {
            C6385nj c6385nj = e;
            i2 = c6385nj.O > 0 ? ((int[]) c6385nj.Q)[0] : -1;
        }
        sb.append(i2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final C0549Fg2 e(C0549Fg2 c0549Fg2, int i2, int i3) {
        while (i2 < i3) {
            c0549Fg2 = c0549Fg2.i(i2);
            i2++;
        }
        return c0549Fg2;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x009e A[LOOP:1: B:30:0x0064->B:43:0x009e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1 A[EDGE_INSN: B:58:0x00a1->B:44:0x00a1 BREAK  A[LOOP:1: B:30:0x0064->B:43:0x009e], SYNTHETIC] */
    public static final Object f(InterfaceC0139Bi0 interfaceC0139Bi0) {
        Object obj;
        C5319jk1 c5319jk1;
        Object objV;
        synchronized (b) {
            try {
                obj = i.get();
                c5319jk1 = ((C8273um0) obj).h;
                if (c5319jk1 != null) {
                    k.addAndGet(1);
                }
                objV = v((AbstractC0133Bg2) obj, interfaceC0139Bi0);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c5319jk1 != null) {
            try {
                List list = g;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((InterfaceC0555Fi0) list.get(i2)).j(new FY1(c5319jk1), obj);
                }
                k.addAndGet(-1);
            } catch (Throwable th2) {
                k.addAndGet(-1);
                throw th2;
            }
        }
        synchronized (b) {
            g();
            if (c5319jk1 != null) {
                Object[] objArr = c5319jk1.b;
                long[] jArr = c5319jk1.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j2) < 128) {
                                    q((InterfaceC4258fm2) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 != length) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        return objV;
    }

    public static final void g() {
        C0991Jn0 c0991Jn0 = f;
        int i2 = c0991Jn0.P;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            MR2 mr2 = ((MR2[]) c0991Jn0.R)[i3];
            Object obj = mr2 != null ? mr2.get() : null;
            if (obj != null && !(!p((InterfaceC4258fm2) obj))) {
                if (i4 != i3) {
                    ((MR2[]) c0991Jn0.R)[i4] = mr2;
                    int[] iArr = (int[]) c0991Jn0.Q;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((MR2[]) c0991Jn0.R)[i5] = null;
            ((int[]) c0991Jn0.Q)[i5] = 0;
        }
        if (i4 != i2) {
            c0991Jn0.P = i4;
        }
    }

    public static final AbstractC0133Bg2 h(AbstractC0133Bg2 abstractC0133Bg2, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z) {
        boolean z2 = abstractC0133Bg2 instanceof C5855lk1;
        if (z2 || abstractC0133Bg2 == null) {
            return new SE2(z2 ? (C5855lk1) abstractC0133Bg2 : null, interfaceC0139Bi0, null, false, z);
        }
        return new TE2(abstractC0133Bg2, interfaceC0139Bi0, z);
    }

    public static final AbstractC5061im2 i(AbstractC5061im2 abstractC5061im2) {
        AbstractC5061im2 abstractC5061im2S;
        AbstractC0133Bg2 abstractC0133Bg2K = k();
        AbstractC5061im2 abstractC5061im2S2 = s(abstractC5061im2, abstractC0133Bg2K.d(), abstractC0133Bg2K.e());
        if (abstractC5061im2S2 != null) {
            return abstractC5061im2S2;
        }
        synchronized (b) {
            AbstractC0133Bg2 abstractC0133Bg2K2 = k();
            abstractC5061im2S = s(abstractC5061im2, abstractC0133Bg2K2.d(), abstractC0133Bg2K2.e());
        }
        if (abstractC5061im2S != null) {
            return abstractC5061im2S;
        }
        r();
        throw null;
    }

    public static final AbstractC5061im2 j(AbstractC5061im2 abstractC5061im2, AbstractC0133Bg2 abstractC0133Bg2) {
        AbstractC5061im2 abstractC5061im2S = s(abstractC5061im2, abstractC0133Bg2.d(), abstractC0133Bg2.e());
        if (abstractC5061im2S != null) {
            return abstractC5061im2S;
        }
        r();
        throw null;
    }

    public static final AbstractC0133Bg2 k() {
        AbstractC0133Bg2 abstractC0133Bg2 = (AbstractC0133Bg2) a.i();
        return abstractC0133Bg2 == null ? (AbstractC0133Bg2) i.get() : abstractC0133Bg2;
    }

    public static final InterfaceC0139Bi0 l(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, boolean z) {
        if (!z) {
            interfaceC0139Bi1 = null;
        }
        if (interfaceC0139Bi0 == null || interfaceC0139Bi1 == null || interfaceC0139Bi0 == interfaceC0139Bi1) {
            return interfaceC0139Bi0 == null ? interfaceC0139Bi1 : interfaceC0139Bi0;
        }
        return new C8005tm0(interfaceC0139Bi0, interfaceC0139Bi1, 1);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054 A[EDGE_INSN: B:31:0x0054->B:33:0x0059 BREAK  A[LOOP:0: B:6:0x0017->B:32:0x0056]] */
    /* JADX WARN: Code duplicated, block: B:40:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        r6 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.AbstractC5061im2 m(defpackage.AbstractC5061im2 r12, defpackage.InterfaceC4258fm2 r13) {
        /*
            im2 r0 = r13.d()
            int r1 = defpackage.AbstractC0757Hg2.d
            nj r2 = defpackage.AbstractC0757Hg2.e
            int r3 = r2.O
            r4 = 0
            if (r3 <= 0) goto L13
            java.lang.Object r1 = r2.Q
            int[] r1 = (int[]) r1
            r1 = r1[r4]
        L13:
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
            r5 = r3
        L17:
            if (r0 == 0) goto L59
            int r6 = r0.a
            if (r6 != 0) goto L1f
        L1d:
            r3 = r0
            goto L59
        L1f:
            if (r6 == 0) goto L56
            if (r6 > r1) goto L56
            int r6 = r6 + 0
            r7 = 0
            r9 = 1
            r11 = 64
            if (r6 < 0) goto L37
            if (r6 >= r11) goto L37
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L46
        L35:
            r6 = r2
            goto L47
        L37:
            if (r6 < r11) goto L46
            r11 = 128(0x80, float:1.8E-43)
            if (r6 >= r11) goto L46
            int r6 = r6 + (-64)
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L46
            goto L35
        L46:
            r6 = r4
        L47:
            if (r6 != 0) goto L56
            if (r5 != 0) goto L4d
            r5 = r0
            goto L56
        L4d:
            int r1 = r0.a
            int r2 = r5.a
            if (r1 >= r2) goto L54
            goto L1d
        L54:
            r3 = r5
            goto L59
        L56:
            im2 r0 = r0.b
            goto L17
        L59:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == 0) goto L61
            r3.a = r0
            goto L70
        L61:
            im2 r3 = r12.b()
            r3.a = r0
            im2 r12 = r13.d()
            r3.b = r12
            r13.f(r3)
        L70:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC0757Hg2.m(im2, fm2):im2");
    }

    public static final void n(AbstractC0133Bg2 abstractC0133Bg2, InterfaceC4258fm2 interfaceC4258fm2) {
        abstractC0133Bg2.s(abstractC0133Bg2.h() + 1);
        InterfaceC0139Bi0 interfaceC0139Bi0I = abstractC0133Bg2.i();
        if (interfaceC0139Bi0I != null) {
            interfaceC0139Bi0I.k(interfaceC4258fm2);
        }
    }

    public static final AbstractC5061im2 o(AbstractC5061im2 abstractC5061im2, InterfaceC4258fm2 interfaceC4258fm2, AbstractC0133Bg2 abstractC0133Bg2, AbstractC5061im2 abstractC5061im3) {
        AbstractC5061im2 abstractC5061im2M;
        if (abstractC0133Bg2.g()) {
            abstractC0133Bg2.n(interfaceC4258fm2);
        }
        int iD = abstractC0133Bg2.d();
        if (abstractC5061im3.a == iD) {
            return abstractC5061im3;
        }
        synchronized (b) {
            abstractC5061im2M = m(abstractC5061im2, interfaceC4258fm2);
        }
        abstractC5061im2M.a = iD;
        if (abstractC5061im3.a != 1) {
            abstractC0133Bg2.n(interfaceC4258fm2);
        }
        return abstractC5061im2M;
    }

    public static final boolean p(InterfaceC4258fm2 interfaceC4258fm2) {
        AbstractC5061im2 abstractC5061im2;
        int i2 = d;
        C6385nj c6385nj = e;
        if (c6385nj.O > 0) {
            i2 = ((int[]) c6385nj.Q)[0];
        }
        AbstractC5061im2 abstractC5061im3 = null;
        AbstractC5061im2 abstractC5061im2D = null;
        int i3 = 0;
        for (AbstractC5061im2 abstractC5061im2D2 = interfaceC4258fm2.d(); abstractC5061im2D2 != null; abstractC5061im2D2 = abstractC5061im2D2.b) {
            int i4 = abstractC5061im2D2.a;
            if (i4 != 0) {
                if (i4 >= i2) {
                    i3++;
                } else if (abstractC5061im3 == null) {
                    i3++;
                    abstractC5061im3 = abstractC5061im2D2;
                } else {
                    if (i4 < abstractC5061im3.a) {
                        abstractC5061im2 = abstractC5061im3;
                        abstractC5061im3 = abstractC5061im2D2;
                    } else {
                        abstractC5061im2 = abstractC5061im2D2;
                    }
                    if (abstractC5061im2D == null) {
                        abstractC5061im2D = interfaceC4258fm2.d();
                        AbstractC5061im2 abstractC5061im4 = abstractC5061im2D;
                        while (true) {
                            if (abstractC5061im2D == null) {
                                abstractC5061im2D = abstractC5061im4;
                                break;
                            }
                            int i5 = abstractC5061im2D.a;
                            if (i5 >= i2) {
                                break;
                            }
                            if (abstractC5061im4.a < i5) {
                                abstractC5061im4 = abstractC5061im2D;
                            }
                            abstractC5061im2D = abstractC5061im2D.b;
                        }
                    }
                    abstractC5061im3.a = 0;
                    abstractC5061im3.a(abstractC5061im2D);
                    abstractC5061im3 = abstractC5061im2;
                }
            }
        }
        return i3 > 1;
    }

    public static final void q(InterfaceC4258fm2 interfaceC4258fm2) {
        if (p(interfaceC4258fm2)) {
            C0991Jn0 c0991Jn0 = f;
            int i2 = c0991Jn0.P;
            int iIdentityHashCode = System.identityHashCode(interfaceC4258fm2);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = c0991Jn0.P - 1;
                int i5 = 0;
                while (true) {
                    if (i5 <= i4) {
                        int i6 = (i5 + i4) >>> 1;
                        int i7 = ((int[]) c0991Jn0.Q)[i6];
                        if (i7 >= iIdentityHashCode) {
                            if (i7 <= iIdentityHashCode) {
                                MR2 mr2 = ((MR2[]) c0991Jn0.R)[i6];
                                if (interfaceC4258fm2 != (mr2 != null ? mr2.get() : null)) {
                                    int i8 = i6 - 1;
                                    while (true) {
                                        if (-1 >= i8 || ((int[]) c0991Jn0.Q)[i8] != iIdentityHashCode) {
                                            int i9 = c0991Jn0.P;
                                            i8 = i6 + 1;
                                            while (true) {
                                                if (i8 >= i9) {
                                                    i8 = -(c0991Jn0.P + 1);
                                                    break;
                                                } else {
                                                    if (((int[]) c0991Jn0.Q)[i8] != iIdentityHashCode) {
                                                        i8 = -(i8 + 1);
                                                        break;
                                                    }
                                                    MR2 mr3 = ((MR2[]) c0991Jn0.R)[i8];
                                                    if ((mr3 != null ? mr3.get() : null) == interfaceC4258fm2) {
                                                        break;
                                                    } else {
                                                        i8++;
                                                    }
                                                }
                                            }
                                        } else {
                                            MR2 mr4 = ((MR2[]) c0991Jn0.R)[i8];
                                            if ((mr4 != null ? mr4.get() : null) == interfaceC4258fm2) {
                                                break;
                                            } else {
                                                i8--;
                                            }
                                        }
                                    }
                                    i3 = i8;
                                    break;
                                }
                                i3 = i6;
                                break;
                            }
                            i4 = i6 - 1;
                        } else {
                            i5 = i6 + 1;
                        }
                    } else {
                        i3 = -(i5 + 1);
                        break;
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            MR2[] mr2Arr = (MR2[]) c0991Jn0.R;
            int length = mr2Arr.length;
            if (i2 == length) {
                int i11 = length * 2;
                MR2[] mr2Arr2 = new MR2[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                AbstractC0450Ei.n(mr2Arr, mr2Arr2, i12, i10, i2);
                AbstractC0450Ei.q((MR2[]) c0991Jn0.R, mr2Arr2, 0, i10, 6);
                AbstractC0450Ei.l(i12, i10, i2, (int[]) c0991Jn0.Q, iArr);
                AbstractC0450Ei.o(0, i10, 6, (int[]) c0991Jn0.Q, iArr);
                c0991Jn0.R = mr2Arr2;
                c0991Jn0.Q = iArr;
            } else {
                int i13 = i10 + 1;
                AbstractC0450Ei.n(mr2Arr, mr2Arr, i13, i10, i2);
                int[] iArr2 = (int[]) c0991Jn0.Q;
                AbstractC0450Ei.l(i13, i10, i2, iArr2, iArr2);
            }
            ((MR2[]) c0991Jn0.R)[i10] = new MR2(interfaceC4258fm2);
            ((int[]) c0991Jn0.Q)[i10] = iIdentityHashCode;
            c0991Jn0.P++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
    }

    public static final AbstractC5061im2 s(AbstractC5061im2 abstractC5061im2, int i2, C0549Fg2 c0549Fg2) {
        AbstractC5061im2 abstractC5061im3 = null;
        while (abstractC5061im2 != null) {
            int i3 = abstractC5061im2.a;
            if (i3 != 0 && i3 <= i2 && !c0549Fg2.f(i3) && (abstractC5061im3 == null || abstractC5061im3.a < abstractC5061im2.a)) {
                abstractC5061im3 = abstractC5061im2;
            }
            abstractC5061im2 = abstractC5061im2.b;
        }
        if (abstractC5061im3 != null) {
            return abstractC5061im3;
        }
        return null;
    }

    public static final AbstractC5061im2 t(AbstractC5061im2 abstractC5061im2, InterfaceC4258fm2 interfaceC4258fm2) {
        AbstractC5061im2 abstractC5061im2S;
        AbstractC0133Bg2 abstractC0133Bg2K = k();
        InterfaceC0139Bi0 interfaceC0139Bi0F = abstractC0133Bg2K.f();
        if (interfaceC0139Bi0F != null) {
            interfaceC0139Bi0F.k(interfaceC4258fm2);
        }
        AbstractC5061im2 abstractC5061im2S2 = s(abstractC5061im2, abstractC0133Bg2K.d(), abstractC0133Bg2K.e());
        if (abstractC5061im2S2 != null) {
            return abstractC5061im2S2;
        }
        synchronized (b) {
            AbstractC0133Bg2 abstractC0133Bg2K2 = k();
            abstractC5061im2S = s(interfaceC4258fm2.d(), abstractC0133Bg2K2.d(), abstractC0133Bg2K2.e());
            if (abstractC5061im2S == null) {
                r();
                throw null;
            }
        }
        return abstractC5061im2S;
    }

    public static final void u(int i2) {
        int i3;
        C6385nj c6385nj = e;
        int i4 = ((int[]) c6385nj.S)[i2];
        c6385nj.g(i4, c6385nj.O - 1);
        c6385nj.O--;
        int[] iArr = (int[]) c6385nj.Q;
        int i5 = iArr[i4];
        int i6 = i4;
        while (i6 > 0) {
            int i7 = ((i6 + 1) >> 1) - 1;
            if (iArr[i7] <= i5) {
                break;
            }
            c6385nj.g(i7, i6);
            i6 = i7;
        }
        int[] iArr2 = (int[]) c6385nj.Q;
        int i8 = c6385nj.O >> 1;
        while (i4 < i8) {
            int i9 = (i4 + 1) << 1;
            int i10 = i9 - 1;
            if (i9 < c6385nj.O && (i3 = iArr2[i9]) < iArr2[i10]) {
                if (i3 >= iArr2[i4]) {
                    break;
                }
                c6385nj.g(i9, i4);
                i4 = i9;
            } else {
                if (iArr2[i10] >= iArr2[i4]) {
                    break;
                }
                c6385nj.g(i10, i4);
                i4 = i10;
            }
        }
        ((int[]) c6385nj.S)[i2] = c6385nj.P;
        c6385nj.P = i2;
    }

    public static final Object v(AbstractC0133Bg2 abstractC0133Bg2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        Object objK = interfaceC0139Bi0.k(c.e(abstractC0133Bg2.d()));
        synchronized (b) {
            int i2 = d;
            d = i2 + 1;
            C0549Fg2 c0549Fg2E = c.e(abstractC0133Bg2.d());
            c = c0549Fg2E;
            i.set(new C8273um0(i2, c0549Fg2E));
            abstractC0133Bg2.c();
            c = c.i(i2);
        }
        return objK;
    }

    public static final AbstractC5061im2 w(AbstractC5061im2 abstractC5061im2, InterfaceC4258fm2 interfaceC4258fm2, AbstractC0133Bg2 abstractC0133Bg2) {
        AbstractC5061im2 abstractC5061im2S;
        if (abstractC0133Bg2.g()) {
            abstractC0133Bg2.n(interfaceC4258fm2);
        }
        int iD = abstractC0133Bg2.d();
        AbstractC5061im2 abstractC5061im2S2 = s(abstractC5061im2, iD, abstractC0133Bg2.e());
        if (abstractC5061im2S2 == null) {
            r();
            throw null;
        }
        if (abstractC5061im2S2.a == abstractC0133Bg2.d()) {
            return abstractC5061im2S2;
        }
        synchronized (b) {
            abstractC5061im2S = s(interfaceC4258fm2.d(), iD, abstractC0133Bg2.e());
            if (abstractC5061im2S == null) {
                r();
                throw null;
            }
            if (abstractC5061im2S.a != iD) {
                AbstractC5061im2 abstractC5061im2M = m(abstractC5061im2S, interfaceC4258fm2);
                abstractC5061im2M.a(abstractC5061im2S);
                abstractC5061im2M.a = abstractC0133Bg2.d();
                abstractC5061im2S = abstractC5061im2M;
            }
        }
        if (abstractC5061im2S2.a != 1) {
            abstractC0133Bg2.n(interfaceC4258fm2);
        }
        return abstractC5061im2S;
    }
}
