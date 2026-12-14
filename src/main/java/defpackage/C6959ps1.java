package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ps1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6959ps1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ C7762ss1 P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ long T;
    public final /* synthetic */ int U;
    public final /* synthetic */ C5498kQ1 V;
    public final /* synthetic */ C5498kQ1 W;
    public final /* synthetic */ C5498kQ1 X;
    public final /* synthetic */ double Y;
    public final /* synthetic */ C4696hQ1 Z;
    public final /* synthetic */ long a0;
    public final /* synthetic */ long b0;
    public final /* synthetic */ String c0;
    public final /* synthetic */ C5498kQ1 d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ long f0;
    public final /* synthetic */ C5498kQ1 g0;
    public final /* synthetic */ C5498kQ1 h0;
    public final /* synthetic */ C5498kQ1 i0;
    public final /* synthetic */ C5230jQ1 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6959ps1(C7762ss1 c7762ss1, ArrayList arrayList, int i, boolean z, long j, int i2, C5498kQ1 c5498kQ1, C5498kQ1 c5498kQ2, C5498kQ1 c5498kQ3, double d, C4696hQ1 c4696hQ1, long j2, long j3, String str, C5498kQ1 c5498kQ4, boolean z2, long j4, C5498kQ1 c5498kQ5, C5498kQ1 c5498kQ6, C5498kQ1 c5498kQ7, C5230jQ1 c5230jQ1) {
        super(1);
        this.P = c7762ss1;
        this.Q = arrayList;
        this.R = i;
        this.S = z;
        this.T = j;
        this.U = i2;
        this.V = c5498kQ1;
        this.W = c5498kQ2;
        this.X = c5498kQ3;
        this.Y = d;
        this.Z = c4696hQ1;
        this.a0 = j2;
        this.b0 = j3;
        this.c0 = str;
        this.d0 = c5498kQ4;
        this.e0 = z2;
        this.f0 = j4;
        this.g0 = c5498kQ5;
        this.h0 = c5498kQ6;
        this.i0 = c5498kQ7;
        this.j0 = c5230jQ1;
    }

    public static final void c(C5498kQ1 c5498kQ1, C7762ss1 c7762ss1, boolean z, C4696hQ1 c4696hQ1, C5498kQ1 c5498kQ2, C5498kQ1 c5498kQ3, ArrayList arrayList, C5498kQ1 c5498kQ4, C5498kQ1 c5498kQ5, double d, C4696hQ1 c4696hQ2, long j, long j2, String str, C5498kQ1 c5498kQ6, boolean z2, long j3, C5498kQ1 c5498kQ7, C5498kQ1 c5498kQ8, C5498kQ1 c5498kQ9, C5498kQ1 c5498kQ10, C5230jQ1 c5230jQ1, byte[] bArr) {
        long j4;
        long jMax;
        if (bArr.length == 0) {
            return;
        }
        if (c5498kQ1.O < 0) {
            c5498kQ1.O = ((Number) c7762ss1.U.a()).longValue();
        }
        if (!z) {
            if (!c4696hQ2.O && j > 0 && ((Number) c7762ss1.U.a()).longValue() - c5498kQ1.O < j) {
                arrayList.add(bArr);
                return;
            } else {
                e(arrayList, c4696hQ2, c7762ss1, j2, str, c5498kQ1, z, c5498kQ6, j, z2, j3, c5498kQ7, c5498kQ8);
                h(c4696hQ2, c7762ss1, j2, str, c5498kQ1, z, c5498kQ6, j, z2, j3, c5498kQ7, c5498kQ8, bArr);
                return;
            }
        }
        if (!c4696hQ1.O) {
            h(c4696hQ2, c7762ss1, j2, str, c5498kQ1, z, c5498kQ6, j, z2, j3, c5498kQ7, c5498kQ8, bArr);
            return;
        }
        long jLongValue = ((Number) c7762ss1.U.a()).longValue();
        if (c5498kQ2.O < 0) {
            c5498kQ2.O = jLongValue;
            c5498kQ3.O = bArr.length;
        }
        arrayList.add(bArr);
        long length = c5498kQ4.O + ((long) bArr.length);
        c5498kQ4.O = length;
        long j5 = (length * 1000) / 48000;
        long j6 = jLongValue - c5498kQ2.O;
        long j7 = ((length - c5498kQ3.O) * 1000) / 48000;
        double d2 = (j7 < 400 || j6 <= 0) ? 0.0d : j6 / j7;
        YI1 yi1 = c7762ss1.l0;
        yi1.a(jLongValue);
        if (yi1.b) {
            jMax = yi1.d / 1000;
            j4 = 0;
        } else {
            j4 = 0;
            jMax = Math.max(0L, (yi1.e / 1000) - jLongValue);
        }
        if (Math.max(j4, jMax) + j5 >= ((Math.max(d, d2) * 1.2d) - 1.0d) * Math.max(j4, c5498kQ5.O - j5)) {
            f(c4696hQ1, arrayList, c7762ss1, c5498kQ2, c5498kQ9, c5498kQ10, c5230jQ1, c5498kQ6, c4696hQ2, j2, str, c5498kQ1, z, j, z2, j3, c5498kQ7, c5498kQ8);
        }
    }

    public static final void e(ArrayList arrayList, C4696hQ1 c4696hQ1, C7762ss1 c7762ss1, long j, String str, C5498kQ1 c5498kQ1, boolean z, C5498kQ1 c5498kQ2, long j2, boolean z2, long j3, C5498kQ1 c5498kQ3, C5498kQ1 c5498kQ4) {
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((byte[]) it.next()).length;
        }
        byte[] bArr = new byte[length];
        Iterator it2 = arrayList.iterator();
        int length2 = 0;
        while (it2.hasNext()) {
            byte[] bArr2 = (byte[]) it2.next();
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        arrayList.clear();
        h(c4696hQ1, c7762ss1, j, str, c5498kQ1, z, c5498kQ2, j2, z2, j3, c5498kQ3, c5498kQ4, bArr);
    }

    public static final void f(C4696hQ1 c4696hQ1, ArrayList arrayList, C7762ss1 c7762ss1, C5498kQ1 c5498kQ1, C5498kQ1 c5498kQ2, C5498kQ1 c5498kQ3, C5230jQ1 c5230jQ1, C5498kQ1 c5498kQ4, C4696hQ1 c4696hQ2, long j, String str, C5498kQ1 c5498kQ5, boolean z, long j2, boolean z2, long j3, C5498kQ1 c5498kQ6, C5498kQ1 c5498kQ7) {
        long jMax;
        if (c4696hQ1.O) {
            c4696hQ1.O = false;
            if (arrayList.isEmpty()) {
                return;
            }
            long jLongValue = ((Number) c7762ss1.U.a()).longValue();
            long j4 = c5498kQ1.O;
            long jMax2 = j4 >= 0 ? Math.max(0L, jLongValue - j4) : 0L;
            c5498kQ2.O += jMax2;
            long j5 = c5498kQ3.O;
            YI1 yi1 = c7762ss1.l0;
            yi1.a(jLongValue);
            if (!yi1.b) {
                jMax = Math.max(0L, jLongValue - (yi1.e / 1000));
            } else if (yi1.d > 0) {
                jMax = 0;
            } else {
                long j6 = yi1.g;
                jMax = j6 < 0 ? Long.MAX_VALUE : Math.max(0L, jLongValue - j6);
            }
            c5498kQ3.O = Math.min(jMax2, jMax) + j5;
            if (jMax2 > 0) {
                c5230jQ1.O++;
            }
            if (c5498kQ4.O < 0) {
                c5498kQ4.O = jMax2;
            }
            e(arrayList, c4696hQ2, c7762ss1, j, str, c5498kQ5, z, c5498kQ4, j2, z2, j3, c5498kQ6, c5498kQ7);
        }
    }

    public static final void h(C4696hQ1 c4696hQ1, C7762ss1 c7762ss1, long j, String str, C5498kQ1 c5498kQ1, boolean z, C5498kQ1 c5498kQ2, long j2, boolean z2, long j3, C5498kQ1 c5498kQ3, C5498kQ1 c5498kQ4, byte[] bArr) {
        if (!c4696hQ1.O) {
            c4696hQ1.O = true;
            InterfaceC0139Bi0 interfaceC0139Bi0 = c7762ss1.S;
            InterfaceC0035Ai0 interfaceC0035Ai0 = c7762ss1.U;
            long jLongValue = ((Number) interfaceC0035Ai0.a()).longValue() - j;
            int length = str.length();
            long jLongValue2 = c5498kQ1.O;
            if (jLongValue2 < 0) {
                jLongValue2 = ((Number) interfaceC0035Ai0.a()).longValue();
            }
            long j4 = jLongValue2 - j;
            long jMax = z ? Math.max(0L, c5498kQ2.O) : j2;
            String str2 = z ? " late=1" : "";
            StringBuilder sb = new StringBuilder("VOICE hunter_local first-audio ms=");
            sb.append(jLongValue);
            sb.append(" chars=");
            sb.append(length);
            PU1.h(sb, " made_ms=", j4, " hold_ms=");
            sb.append(jMax);
            sb.append(" first=");
            sb.append(z2);
            sb.append(" ahead_ms=");
            sb.append(j3);
            sb.append(str2);
            interfaceC0139Bi0.k(sb.toString());
        }
        long jLongValue3 = ((Number) c7762ss1.U.a()).longValue();
        c7762ss1.R.k(bArr);
        long j5 = c5498kQ3.O;
        InterfaceC0035Ai0 interfaceC0035Ai1 = c7762ss1.U;
        c5498kQ3.O = (((Number) interfaceC0035Ai1.a()).longValue() - jLongValue3) + j5;
        c5498kQ4.O += (long) bArr.length;
        int length2 = bArr.length;
        long jLongValue4 = ((Number) interfaceC0035Ai1.a()).longValue() - c5498kQ3.O;
        YI1 yi1 = c7762ss1.l0;
        if (length2 <= 0) {
            yi1.getClass();
            return;
        }
        long j6 = (((long) length2) * 1000000) / yi1.a;
        long j7 = jLongValue4 * 1000;
        yi1.a(jLongValue4);
        if (yi1.b) {
            if (yi1.c < 0) {
                yi1.c = jLongValue4;
            }
            long j8 = yi1.d + j6;
            yi1.d = j8;
            if (j8 >= 200000) {
                yi1.b = false;
                yi1.e = j7 + j8;
                yi1.d = 0L;
                yi1.c = -1L;
            }
        } else {
            long j9 = yi1.e;
            if (j9 < j7) {
                long j10 = (j7 - j9) / 1000;
                if (yi1.f && j10 >= 5) {
                    yi1.h++;
                    yi1.i += j10;
                    yi1.j = Math.max(yi1.j, j10);
                }
                yi1.e = j7;
            }
            yi1.e += j6;
        }
        yi1.f = true;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0289  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        long j;
        C5498kQ1 c5498kQ1;
        C5498kQ1 c5498kQ2;
        C5498kQ1 c5498kQ3;
        C5498kQ1 c5498kQ4;
        C4696hQ1 c4696hQ1;
        C5498kQ1 c5498kQ5;
        C5498kQ1 c5498kQ6;
        C5498kQ1 c5498kQ7;
        boolean z;
        C5230jQ1 c5230jQ1;
        int i;
        int i2;
        byte[] bArrB;
        byte[] bArrB2;
        C6959ps1 c6959ps1 = this;
        C0464El1 c0464El1 = (C0464El1) obj;
        long jLongValue = ((Number) c6959ps1.P.U.a()).longValue();
        InterfaceC0041Aj2 interfaceC0041Aj2 = C9335yj2.a;
        ArrayList arrayList = new ArrayList();
        C5498kQ1 c5498kQ8 = new C5498kQ1();
        c5498kQ8.O = -1L;
        C4696hQ1 c4696hQ2 = new C4696hQ1();
        C5498kQ1 c5498kQ9 = new C5498kQ1();
        C5498kQ1 c5498kQ10 = new C5498kQ1();
        C5498kQ1 c5498kQ11 = new C5498kQ1();
        c5498kQ11.O = -1L;
        C5498kQ1 c5498kQ12 = new C5498kQ1();
        Iterator it = c6959ps1.Q.iterator();
        while (true) {
            if (!it.hasNext()) {
                j = jLongValue;
                c5498kQ1 = c5498kQ12;
                c5498kQ2 = c5498kQ10;
                c5498kQ3 = c5498kQ11;
                c5498kQ4 = c5498kQ9;
                c4696hQ1 = c4696hQ2;
                c5498kQ5 = c5498kQ8;
                break;
            }
            C5351js1 c5351js1 = (C5351js1) it.next();
            if (c6959ps1.P.f0.get() != c6959ps1.R || c6959ps1.P.g0) {
                j = jLongValue;
                c5498kQ1 = c5498kQ12;
                c5498kQ2 = c5498kQ10;
                c5498kQ3 = c5498kQ11;
                c5498kQ4 = c5498kQ9;
                c4696hQ1 = c4696hQ2;
                c5498kQ5 = c5498kQ8;
                interfaceC0041Aj2 = C8799wj2.a;
                break;
            }
            if (c6959ps1.S) {
                c4696hQ2.O = true;
                c5498kQ9.O = (c6959ps1.T * ((long) c5351js1.b.length())) / ((long) c6959ps1.U);
                c5498kQ10.O = 0L;
                c5498kQ11.O = -1L;
                c5498kQ12.O = 0L;
                C7762ss1 c7762ss1 = c6959ps1.P;
                YI1 yi1 = c7762ss1.l0;
                long jLongValue2 = ((Number) c7762ss1.U.a()).longValue();
                yi1.f = false;
                yi1.a(jLongValue2);
            }
            C7762ss1 c7762ss2 = c6959ps1.P;
            c7762ss2.m0.a(((Number) c7762ss2.U.a()).longValue());
            j = jLongValue;
            c5498kQ1 = c5498kQ12;
            c5498kQ3 = c5498kQ11;
            C5498kQ1 c5498kQ13 = c5498kQ10;
            C5498kQ1 c5498kQ14 = c5498kQ9;
            c4696hQ1 = c4696hQ2;
            c5498kQ5 = c5498kQ8;
            InterfaceC0041Aj2 interfaceC0041Aj2B = c0464El1.b(c5351js1.a, c5351js1.b, new C6691os1(c6959ps1.P, c6959ps1.R, c6959ps1.X, c5498kQ8, c6959ps1.S, c4696hQ2, c5498kQ3, c5498kQ1, arrayList, c5498kQ13, c5498kQ14, c6959ps1.Y, c6959ps1.Z, c6959ps1.a0, c6959ps1.b0, c6959ps1.c0, c6959ps1.d0, c6959ps1.e0, c6959ps1.f0, c6959ps1.W, c6959ps1.g0, c6959ps1.h0, c6959ps1.i0, c6959ps1.j0));
            if ((interfaceC0041Aj2B instanceof C8799wj2) || (interfaceC0041Aj2B instanceof C9067xj2)) {
                c6959ps1 = this;
                c5498kQ2 = c5498kQ13;
                c5498kQ4 = c5498kQ14;
                interfaceC0041Aj2 = interfaceC0041Aj2B;
                break;
            }
            if (this.P.f0.get() != this.R || this.P.g0) {
                c5498kQ6 = c5498kQ13;
                c5498kQ7 = c5498kQ14;
            } else {
                C7762ss1 c7762ss3 = this.P;
                boolean z2 = this.S;
                double d = this.Y;
                C4696hQ1 c4696hQ3 = this.Z;
                long j2 = this.a0;
                long j3 = this.b0;
                String str = this.c0;
                C5498kQ1 c5498kQ15 = this.d0;
                boolean z3 = this.e0;
                long j4 = this.f0;
                C5498kQ1 c5498kQ16 = this.W;
                C5498kQ1 c5498kQ17 = this.g0;
                C5498kQ1 c5498kQ18 = this.h0;
                C5498kQ1 c5498kQ19 = this.i0;
                C5230jQ1 c5230jQ2 = this.j0;
                V42 v42 = c7762ss3.m0;
                long jLongValue3 = ((Number) c7762ss3.U.a()).longValue();
                if (v42.v == 1) {
                    bArrB = V42.w;
                    z = z3;
                    c5498kQ6 = c5498kQ13;
                    c5498kQ7 = c5498kQ14;
                    c5230jQ1 = c5230jQ2;
                    j4 = j4;
                    i2 = 1;
                    i = 0;
                } else {
                    int i3 = v42.l;
                    if (i3 > 0) {
                        v42.l = 0;
                        v42.e(v42.k, 0, i3);
                    }
                    int iC = AbstractC0094Ax.C(v42.v);
                    C5347jr1 c5347jr1 = v42.m;
                    C5347jr1 c5347jr2 = v42.h;
                    if (iC != 2) {
                        if (iC != 3) {
                            z = z3;
                            c5498kQ6 = c5498kQ13;
                            c5498kQ7 = c5498kQ14;
                            c5230jQ1 = c5230jQ2;
                        } else {
                            int iMin = Math.min(c5347jr2.b, Math.max(0, v42.c - v42.o)) & (-2);
                            if (iMin > 0) {
                                int iMin2 = Math.min(v42.e, iMin);
                                byte[] bArr = c5347jr2.a;
                                int i4 = iMin - iMin2;
                                int i5 = iMin2 / 2;
                                int i6 = 0;
                                while (i6 < i5) {
                                    int i7 = (i6 * 2) + i4;
                                    int i8 = i6 + 1;
                                    C5230jQ1 c5230jQ3 = c5230jQ2;
                                    int i9 = i7 + 1;
                                    int i10 = (int) (((double) ((bArr[i7] & 255) | (bArr[i9] << 8))) * (1.0d - (((double) i8) / ((double) i5))));
                                    bArr[i7] = (byte) i10;
                                    bArr[i9] = (byte) (i10 >> 8);
                                    c5498kQ14 = c5498kQ14;
                                    c5230jQ2 = c5230jQ3;
                                    z3 = z3;
                                    i6 = i8;
                                    c5498kQ13 = c5498kQ13;
                                }
                                z = z3;
                                c5498kQ6 = c5498kQ13;
                                c5498kQ7 = c5498kQ14;
                                c5230jQ1 = c5230jQ2;
                                c5347jr1.a(c5347jr2.a, 0, iMin);
                            } else {
                                z = z3;
                                c5498kQ6 = c5498kQ13;
                                c5498kQ7 = c5498kQ14;
                                c5230jQ1 = c5230jQ2;
                            }
                            v42.s += (long) (c5347jr2.b - iMin);
                        }
                        i = 0;
                    } else {
                        z = z3;
                        c5498kQ6 = c5498kQ13;
                        c5498kQ7 = c5498kQ14;
                        c5230jQ1 = c5230jQ2;
                        j4 = j4;
                        c5347jr1.getClass();
                        i = 0;
                        c5347jr1.a(c5347jr2.a, 0, c5347jr2.b);
                    }
                    c5347jr2.b = i;
                    v42.j = i;
                    i2 = 1;
                    v42.v = 1;
                    bArrB = v42.b(jLongValue3);
                }
                if (c7762ss3.r0) {
                    if (bArrB.length == 0) {
                        i = i2;
                    }
                    if ((i2 ^ i) != 0) {
                        bArrB2 = c7762ss3.o0.b(bArrB.length, bArrB);
                    } else {
                        bArrB2 = bArrB;
                    }
                } else {
                    bArrB2 = bArrB;
                }
                c(c5498kQ5, c7762ss3, z2, c4696hQ1, c5498kQ3, c5498kQ1, arrayList, c5498kQ6, c5498kQ7, d, c4696hQ3, j2, j3, str, c5498kQ15, z, j4, c5498kQ16, c5498kQ17, c5498kQ18, c5498kQ19, c5230jQ1, bArrB2);
            }
            c6959ps1 = this;
            if (c6959ps1.S && c6959ps1.P.f0.get() == c6959ps1.R && !c6959ps1.P.g0) {
                f(c4696hQ1, arrayList, c6959ps1.P, c5498kQ3, c6959ps1.h0, c6959ps1.i0, c6959ps1.j0, c6959ps1.d0, c6959ps1.Z, c6959ps1.b0, c6959ps1.c0, c5498kQ5, c6959ps1.S, c6959ps1.a0, c6959ps1.e0, c6959ps1.f0, c6959ps1.W, c6959ps1.g0);
            }
            c0464El1 = c0464El1;
            interfaceC0041Aj2 = interfaceC0041Aj2B;
            jLongValue = j;
            c5498kQ12 = c5498kQ1;
            c5498kQ11 = c5498kQ3;
            c4696hQ2 = c4696hQ1;
            c5498kQ9 = c5498kQ7;
            c5498kQ8 = c5498kQ5;
            c5498kQ10 = c5498kQ6;
        }
        C7762ss1 c7762ss4 = c6959ps1.P;
        if (c7762ss4.r0 && !(interfaceC0041Aj2 instanceof C8799wj2) && !(interfaceC0041Aj2 instanceof C9067xj2) && c7762ss4.f0.get() == c6959ps1.R && !c6959ps1.P.g0) {
            C7762ss1 c7762ss5 = c6959ps1.P;
            c(c5498kQ5, c7762ss5, c6959ps1.S, c4696hQ1, c5498kQ3, c5498kQ1, arrayList, c5498kQ2, c5498kQ4, c6959ps1.Y, c6959ps1.Z, c6959ps1.a0, c6959ps1.b0, c6959ps1.c0, c6959ps1.d0, c6959ps1.e0, c6959ps1.f0, c6959ps1.W, c6959ps1.g0, c6959ps1.h0, c6959ps1.i0, c6959ps1.j0, c7762ss5.o0.a());
            interfaceC0041Aj2 = interfaceC0041Aj2;
        }
        if (!(interfaceC0041Aj2 instanceof C8799wj2) && !(interfaceC0041Aj2 instanceof C9067xj2) && c6959ps1.P.f0.get() == c6959ps1.R && !c6959ps1.P.g0) {
            e(arrayList, c6959ps1.Z, c6959ps1.P, c6959ps1.b0, c6959ps1.c0, c5498kQ5, c6959ps1.S, c6959ps1.d0, c6959ps1.a0, c6959ps1.e0, c6959ps1.f0, c6959ps1.W, c6959ps1.g0);
        }
        c6959ps1.V.O = (((Number) c6959ps1.P.U.a()).longValue() - j) - c6959ps1.W.O;
        return interfaceC0041Aj2;
    }
}
