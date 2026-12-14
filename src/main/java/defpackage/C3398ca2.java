package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: ca2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3398ca2 extends AbstractC8865x0 implements InterfaceC5587kk1, InterfaceC9308ye0, InterfaceC1802Ri0 {
    public final int S;
    public final int T;
    public final int U;
    public Object[] V;
    public long W;
    public long X;
    public int Y;
    public int Z;

    public C3398ca2(int i, int i2, int i3) {
        this.S = i;
        this.T = i2;
        this.U = i3;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007f A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x0077, B:34:0x007f, B:38:0x0092, B:41:0x0099, B:42:0x009d, B:43:0x009e, B:22:0x004b), top: B:50:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0092 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x0077, B:34:0x007f, B:38:0x0092, B:41:0x0099, B:42:0x009d, B:43:0x009e, B:22:0x004b), top: B:50:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v4, types: [ze0] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [x0] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [ca2] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [ze0] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [y0] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [da2] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [da2] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00ac -> B:16:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:56:0x0090
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static void j(defpackage.C3398ca2 r8, defpackage.InterfaceC9576ze0 r9, defpackage.InterfaceC4174fU r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof defpackage.C3131ba2
            if (r0 == 0) goto L13
            r0 = r10
            ba2 r0 = (defpackage.C3131ba2) r0
            int r1 = r0.X
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.X = r1
            goto L18
        L13:
            ba2 r0 = new ba2
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.V
            XU r1 = defpackage.XU.O
            int r2 = r0.X
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L5e
            r8 = 1
            if (r2 == r8) goto L4f
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            SD0 r8 = r0.U
            da2 r9 = r0.T
            ze0 r2 = r0.S
            ca2 r5 = r0.R
            defpackage.Gg3.i(r10)     // Catch: java.lang.Throwable -> L38
        L34:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L74
        L38:
            r8 = move-exception
            goto Lb2
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            SD0 r8 = r0.U
            da2 r9 = r0.T
            ze0 r2 = r0.S
            ca2 r5 = r0.R
            defpackage.Gg3.i(r10)     // Catch: java.lang.Throwable -> L38
            goto L77
        L4f:
            da2 r9 = r0.T
            ze0 r8 = r0.S
            ca2 r2 = r0.R
            defpackage.Gg3.i(r10)     // Catch: java.lang.Throwable -> L5b
            r10 = r8
            r8 = r2
            goto L6a
        L5b:
            r8 = move-exception
            r5 = r2
            goto Lb2
        L5e:
            defpackage.Gg3.i(r10)
            y0 r10 = r8.c()
            da2 r10 = (defpackage.C3666da2) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L6a:
            PU r2 = r0.P     // Catch: java.lang.Throwable -> Laf
            Rg3 r5 = defpackage.Rg3.X     // Catch: java.lang.Throwable -> Laf
            NU r2 = r2.N(r5)     // Catch: java.lang.Throwable -> Laf
            SD0 r2 = (defpackage.SD0) r2     // Catch: java.lang.Throwable -> Laf
        L74:
            r5 = r8
            r8 = r2
            r2 = r10
        L77:
            java.lang.Object r10 = r5.u(r9)     // Catch: java.lang.Throwable -> L38
            Zo1 r6 = defpackage.A63.a     // Catch: java.lang.Throwable -> L38
            if (r10 != r6) goto L90
            r0.R = r5     // Catch: java.lang.Throwable -> L38
            r0.S = r2     // Catch: java.lang.Throwable -> L38
            r0.T = r9     // Catch: java.lang.Throwable -> L38
            r0.U = r8     // Catch: java.lang.Throwable -> L38
            r0.X = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r5.h(r9, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L77
            return
        L90:
            if (r8 == 0) goto L9e
            boolean r6 = r8.c()     // Catch: java.lang.Throwable -> L38
            if (r6 == 0) goto L99
            goto L9e
        L99:
            java.util.concurrent.CancellationException r8 = r8.V()     // Catch: java.lang.Throwable -> L38
            throw r8     // Catch: java.lang.Throwable -> L38
        L9e:
            r0.R = r5     // Catch: java.lang.Throwable -> L38
            r0.S = r2     // Catch: java.lang.Throwable -> L38
            r0.T = r9     // Catch: java.lang.Throwable -> L38
            r0.U = r8     // Catch: java.lang.Throwable -> L38
            r0.X = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r2.p(r10, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L34
            return
        Laf:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lb2:
            r5.f(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3398ca2.j(ca2, ze0, fU):void");
    }

    @Override // defpackage.InterfaceC1802Ri0
    public final InterfaceC9308ye0 a(PU pu, int i, int i2) {
        return A63.f(this, pu, i, i2);
    }

    @Override // defpackage.InterfaceC9308ye0
    public final Object b(InterfaceC9576ze0 interfaceC9576ze0, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        j(this, interfaceC9576ze0, interfaceC4174fU);
        return XU.O;
    }

    @Override // defpackage.AbstractC8865x0
    public final AbstractC9133y0 d() {
        C3666da2 c3666da2 = new C3666da2();
        c3666da2.a = -1L;
        return c3666da2;
    }

    @Override // defpackage.AbstractC8865x0
    public final AbstractC9133y0[] e() {
        return new C3666da2[2];
    }

    public final Object h(C3666da2 c3666da2, C3131ba2 c3131ba2) {
        C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(c3131ba2));
        c2181Uz.w();
        synchronized (this) {
            if (t(c3666da2) < 0) {
                c3666da2.b = c2181Uz;
            } else {
                c2181Uz.l(UG2.a);
            }
        }
        Object objU = c2181Uz.u();
        return objU == XU.O ? objU : UG2.a;
    }

    public final void i() {
        if (this.T != 0 || this.Z > 1) {
            Object[] objArr = this.V;
            while (this.Z > 0) {
                long jQ = q();
                int i = this.Y;
                int i2 = this.Z;
                if (objArr[((int) ((jQ + ((long) (i + i2))) - 1)) & (objArr.length - 1)] != A63.a) {
                    return;
                }
                this.Z = i2 - 1;
                A63.c(objArr, q() + ((long) (this.Y + this.Z)), null);
            }
        }
    }

    public final void k() {
        AbstractC9133y0[] abstractC9133y0Arr;
        A63.c(this.V, q(), null);
        this.Y--;
        long jQ = q() + 1;
        if (this.W < jQ) {
            this.W = jQ;
        }
        if (this.X < jQ) {
            if (this.P != 0 && (abstractC9133y0Arr = this.O) != null) {
                for (AbstractC9133y0 abstractC9133y0 : abstractC9133y0Arr) {
                    if (abstractC9133y0 != null) {
                        C3666da2 c3666da2 = (C3666da2) abstractC9133y0;
                        long j = c3666da2.a;
                        if (j >= 0 && j < jQ) {
                            c3666da2.a = jQ;
                        }
                    }
                }
            }
            this.X = jQ;
        }
    }

    public final void l(Object obj) {
        int i = this.Y + this.Z;
        Object[] objArrR = this.V;
        if (objArrR == null) {
            objArrR = r(null, 0, 2);
        } else if (i >= objArrR.length) {
            objArrR = r(objArrR, i, objArrR.length * 2);
        }
        A63.c(objArrR, q() + ((long) i), obj);
    }

    @Override // defpackage.InterfaceC5587kk1
    public final void m() {
        synchronized (this) {
            v(q() + ((long) this.Y), this.X, q() + ((long) this.Y), q() + ((long) this.Y) + ((long) this.Z));
        }
    }

    @Override // defpackage.InterfaceC5587kk1
    public final boolean n(Object obj) {
        int i;
        boolean z;
        InterfaceC4174fU[] interfaceC4174fUArrO = XV.a;
        synchronized (this) {
            if (s(obj)) {
                interfaceC4174fUArrO = o(interfaceC4174fUArrO);
                z = true;
            } else {
                z = false;
            }
        }
        for (InterfaceC4174fU interfaceC4174fU : interfaceC4174fUArrO) {
            if (interfaceC4174fU != null) {
                interfaceC4174fU.l(UG2.a);
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [fU[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final InterfaceC4174fU[] o(InterfaceC4174fU[] interfaceC4174fUArr) {
        AbstractC9133y0[] abstractC9133y0Arr;
        C3666da2 c3666da2;
        C2181Uz c2181Uz;
        int length = interfaceC4174fUArr.length;
        if (this.P != 0 && (abstractC9133y0Arr = this.O) != null) {
            int length2 = abstractC9133y0Arr.length;
            int i = 0;
            interfaceC4174fUArr = interfaceC4174fUArr;
            while (i < length2) {
                AbstractC9133y0 abstractC9133y0 = abstractC9133y0Arr[i];
                if (abstractC9133y0 != null && (c2181Uz = (c3666da2 = (C3666da2) abstractC9133y0).b) != null && t(c3666da2) >= 0) {
                    int length3 = interfaceC4174fUArr.length;
                    interfaceC4174fUArr = interfaceC4174fUArr;
                    if (length >= length3) {
                        interfaceC4174fUArr = Arrays.copyOf((Object[]) interfaceC4174fUArr, Math.max(2, interfaceC4174fUArr.length * 2));
                    }
                    ((InterfaceC4174fU[]) interfaceC4174fUArr)[length] = c2181Uz;
                    c3666da2.b = null;
                    length++;
                }
                i++;
                interfaceC4174fUArr = interfaceC4174fUArr;
            }
        }
        return (InterfaceC4174fU[]) interfaceC4174fUArr;
    }

    @Override // defpackage.InterfaceC9576ze0
    public final Object p(Object obj, InterfaceC4174fU interfaceC4174fU) {
        InterfaceC4174fU[] interfaceC4174fUArrO;
        C2863aa2 c2863aa2;
        if (n(obj)) {
            return UG2.a;
        }
        C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(interfaceC4174fU));
        c2181Uz.w();
        InterfaceC4174fU[] interfaceC4174fUArrO2 = XV.a;
        synchronized (this) {
            try {
                if (s(obj)) {
                    c2181Uz.l(UG2.a);
                    interfaceC4174fUArrO = o(interfaceC4174fUArrO2);
                    c2863aa2 = null;
                } else {
                    C2863aa2 c2863aa3 = new C2863aa2(this, ((long) (this.Y + this.Z)) + q(), obj, c2181Uz);
                    l(c2863aa3);
                    this.Z++;
                    if (this.T == 0) {
                        interfaceC4174fUArrO2 = o(interfaceC4174fUArrO2);
                    }
                    interfaceC4174fUArrO = interfaceC4174fUArrO2;
                    c2863aa2 = c2863aa3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c2863aa2 != null) {
            AbstractC3697dg3.c(c2181Uz, new C1349Mz(c2863aa2, 2));
        }
        for (InterfaceC4174fU interfaceC4174fU2 : interfaceC4174fUArrO) {
            if (interfaceC4174fU2 != null) {
                interfaceC4174fU2.l(UG2.a);
            }
        }
        Object objU = c2181Uz.u();
        XU xu = XU.O;
        if (objU != xu) {
            objU = UG2.a;
        }
        return objU == xu ? objU : UG2.a;
    }

    public final long q() {
        return Math.min(this.X, this.W);
    }

    public final Object[] r(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr2 = new Object[i2];
        this.V = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jQ = q();
        for (int i3 = 0; i3 < i; i3++) {
            long j = ((long) i3) + jQ;
            A63.c(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
        }
        return objArr2;
    }

    public final boolean s(Object obj) {
        int i = this.P;
        int i2 = this.S;
        if (i == 0) {
            if (i2 != 0) {
                l(obj);
                int i3 = this.Y + 1;
                this.Y = i3;
                if (i3 > i2) {
                    k();
                }
                this.X = q() + ((long) this.Y);
            }
            return true;
        }
        int i4 = this.Y;
        int i5 = this.T;
        if (i4 >= i5 && this.X <= this.W) {
            int iC = AbstractC0094Ax.C(this.U);
            if (iC == 0) {
                return false;
            }
            if (iC == 2) {
                return true;
            }
        }
        l(obj);
        int i6 = this.Y + 1;
        this.Y = i6;
        if (i6 > i5) {
            k();
        }
        long jQ = q() + ((long) this.Y);
        long j = this.W;
        if (((int) (jQ - j)) > i2) {
            v(j + 1, this.X, q() + ((long) this.Y), q() + ((long) this.Y) + ((long) this.Z));
        }
        return true;
    }

    public final long t(C3666da2 c3666da2) {
        long j = c3666da2.a;
        if (j < q() + ((long) this.Y)) {
            return j;
        }
        if (this.T <= 0 && j <= q() && this.Z != 0) {
            return j;
        }
        return -1L;
    }

    public final Object u(C3666da2 c3666da2) {
        Object obj;
        InterfaceC4174fU[] interfaceC4174fUArrW = XV.a;
        synchronized (this) {
            try {
                long jT = t(c3666da2);
                if (jT < 0) {
                    obj = A63.a;
                } else {
                    long j = c3666da2.a;
                    Object[] objArr = this.V;
                    Object obj2 = objArr[((int) jT) & (objArr.length - 1)];
                    if (obj2 instanceof C2863aa2) {
                        obj2 = ((C2863aa2) obj2).Q;
                    }
                    c3666da2.a = jT + 1;
                    Object obj3 = obj2;
                    interfaceC4174fUArrW = w(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC4174fU interfaceC4174fU : interfaceC4174fUArrW) {
            if (interfaceC4174fU != null) {
                interfaceC4174fU.l(UG2.a);
            }
        }
        return obj;
    }

    public final void v(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jQ = q(); jQ < jMin; jQ++) {
            A63.c(this.V, jQ, null);
        }
        this.W = j;
        this.X = j2;
        this.Y = (int) (j3 - jMin);
        this.Z = (int) (j4 - j3);
    }

    public final InterfaceC4174fU[] w(long j) {
        long j2;
        long j3;
        InterfaceC4174fU[] interfaceC4174fUArr;
        long j4;
        AbstractC9133y0[] abstractC9133y0Arr;
        long j5 = this.X;
        InterfaceC4174fU[] interfaceC4174fUArr2 = XV.a;
        if (j > j5) {
            return interfaceC4174fUArr2;
        }
        long jQ = q();
        long j6 = ((long) this.Y) + jQ;
        int i = this.T;
        if (i == 0 && this.Z > 0) {
            j6++;
        }
        if (this.P != 0 && (abstractC9133y0Arr = this.O) != null) {
            for (AbstractC9133y0 abstractC9133y0 : abstractC9133y0Arr) {
                if (abstractC9133y0 != null) {
                    long j7 = ((C3666da2) abstractC9133y0).a;
                    if (j7 >= 0 && j7 < j6) {
                        j6 = j7;
                    }
                }
            }
        }
        if (j6 <= this.X) {
            return interfaceC4174fUArr2;
        }
        long jQ2 = q() + ((long) this.Y);
        int iMin = this.P > 0 ? Math.min(this.Z, i - ((int) (jQ2 - j6))) : this.Z;
        long j8 = ((long) this.Z) + jQ2;
        C2659Zo1 c2659Zo1 = A63.a;
        if (iMin > 0) {
            InterfaceC4174fU[] interfaceC4174fUArr3 = new InterfaceC4174fU[iMin];
            Object[] objArr = this.V;
            long j9 = jQ2;
            int i2 = 0;
            while (true) {
                if (jQ2 >= j8) {
                    j2 = j6;
                    j3 = j8;
                    break;
                }
                j2 = j6;
                Object obj = objArr[((int) jQ2) & (objArr.length - 1)];
                if (obj != c2659Zo1) {
                    C2863aa2 c2863aa2 = (C2863aa2) obj;
                    int i3 = i2 + 1;
                    j3 = j8;
                    interfaceC4174fUArr3[i2] = c2863aa2.R;
                    A63.c(objArr, jQ2, c2659Zo1);
                    A63.c(objArr, j9, c2863aa2.Q);
                    j4 = 1;
                    j9++;
                    if (i3 >= iMin) {
                        break;
                    }
                    i2 = i3;
                } else {
                    j3 = j8;
                    j4 = 1;
                }
                jQ2 += j4;
                j6 = j2;
                j8 = j3;
            }
            interfaceC4174fUArr = interfaceC4174fUArr3;
            jQ2 = j9;
        } else {
            j2 = j6;
            j3 = j8;
            interfaceC4174fUArr = interfaceC4174fUArr2;
        }
        int i4 = (int) (jQ2 - jQ);
        long j10 = this.P == 0 ? jQ2 : j2;
        long jMax = Math.max(this.W, jQ2 - ((long) Math.min(this.S, i4)));
        if (i == 0 && jMax < j3) {
            Object[] objArr2 = this.V;
            if (AbstractC2894ag3.b(objArr2[((int) jMax) & (objArr2.length - 1)], c2659Zo1)) {
                jQ2++;
                jMax++;
            }
        }
        v(jMax, j10, jQ2, j3);
        i();
        return (interfaceC4174fUArr.length == 0) ^ true ? o(interfaceC4174fUArr) : interfaceC4174fUArr;
    }
}
