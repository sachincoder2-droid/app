package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: os1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6691os1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C7762ss1 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ C5498kQ1 R;
    public final /* synthetic */ C5498kQ1 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C4696hQ1 U;
    public final /* synthetic */ C5498kQ1 V;
    public final /* synthetic */ C5498kQ1 W;
    public final /* synthetic */ ArrayList X;
    public final /* synthetic */ C5498kQ1 Y;
    public final /* synthetic */ C5498kQ1 Z;
    public final /* synthetic */ double a0;
    public final /* synthetic */ C4696hQ1 b0;
    public final /* synthetic */ long c0;
    public final /* synthetic */ long d0;
    public final /* synthetic */ String e0;
    public final /* synthetic */ C5498kQ1 f0;
    public final /* synthetic */ boolean g0;
    public final /* synthetic */ long h0;
    public final /* synthetic */ C5498kQ1 i0;
    public final /* synthetic */ C5498kQ1 j0;
    public final /* synthetic */ C5498kQ1 k0;
    public final /* synthetic */ C5498kQ1 l0;
    public final /* synthetic */ C5230jQ1 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6691os1(C7762ss1 c7762ss1, int i, C5498kQ1 c5498kQ1, C5498kQ1 c5498kQ2, boolean z, C4696hQ1 c4696hQ1, C5498kQ1 c5498kQ3, C5498kQ1 c5498kQ4, ArrayList arrayList, C5498kQ1 c5498kQ5, C5498kQ1 c5498kQ6, double d, C4696hQ1 c4696hQ2, long j, long j2, String str, C5498kQ1 c5498kQ7, boolean z2, long j3, C5498kQ1 c5498kQ8, C5498kQ1 c5498kQ9, C5498kQ1 c5498kQ10, C5498kQ1 c5498kQ11, C5230jQ1 c5230jQ1) {
        super(2);
        this.P = c7762ss1;
        this.Q = i;
        this.R = c5498kQ1;
        this.S = c5498kQ2;
        this.T = z;
        this.U = c4696hQ1;
        this.V = c5498kQ3;
        this.W = c5498kQ4;
        this.X = arrayList;
        this.Y = c5498kQ5;
        this.Z = c5498kQ6;
        this.a0 = d;
        this.b0 = c4696hQ2;
        this.c0 = j;
        this.d0 = j2;
        this.e0 = str;
        this.f0 = c5498kQ7;
        this.g0 = z2;
        this.h0 = j3;
        this.i0 = c5498kQ8;
        this.j0 = c5498kQ9;
        this.k0 = c5498kQ10;
        this.l0 = c5498kQ11;
        this.m0 = c5230jQ1;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0109  */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        boolean z;
        ArrayList arrayList;
        C5498kQ1 c5498kQ1;
        int i;
        int iMin;
        int i2;
        C5498kQ1 c5498kQ2;
        C5498kQ1 c5498kQ3;
        boolean z2;
        boolean z3;
        boolean z4;
        byte[] bArr = (byte[]) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (this.P.f0.get() != this.Q || this.P.g0) {
            z = false;
        } else {
            this.R.O += (long) iIntValue;
            C7762ss1 c7762ss1 = this.P;
            C5498kQ1 c5498kQ4 = this.S;
            boolean z5 = this.T;
            C4696hQ1 c4696hQ1 = this.U;
            C5498kQ1 c5498kQ5 = this.V;
            C5498kQ1 c5498kQ6 = this.W;
            ArrayList arrayList2 = this.X;
            C5498kQ1 c5498kQ7 = this.Y;
            C5498kQ1 c5498kQ8 = this.Z;
            double d = this.a0;
            C4696hQ1 c4696hQ2 = this.b0;
            long j = this.c0;
            long j2 = this.d0;
            String str = this.e0;
            C5498kQ1 c5498kQ9 = this.f0;
            boolean z6 = this.g0;
            long j3 = this.h0;
            C5498kQ1 c5498kQ10 = this.i0;
            C5498kQ1 c5498kQ11 = this.j0;
            C5498kQ1 c5498kQ12 = this.k0;
            C5498kQ1 c5498kQ13 = this.l0;
            C5230jQ1 c5230jQ1 = this.m0;
            V42 v42 = c7762ss1.m0;
            long jLongValue = ((Number) c7762ss1.U.a()).longValue();
            if (v42.v == 1) {
                v42.a(jLongValue);
            }
            int i3 = v42.l;
            byte[] bArr2 = v42.k;
            int i4 = v42.b;
            if (i3 > 0) {
                iMin = Math.min(i4 - i3, iIntValue);
                c5498kQ1 = c5498kQ7;
                arrayList = arrayList2;
                i = 0;
                System.arraycopy(bArr, 0, bArr2, v42.l, iMin);
                int i5 = v42.l + iMin;
                v42.l = i5;
                if (i5 == i4) {
                    v42.l = 0;
                    v42.e(bArr2, 0, i4);
                }
            } else {
                arrayList = arrayList2;
                c5498kQ1 = c5498kQ7;
                i = 0;
                iMin = 0;
            }
            while (true) {
                i2 = iIntValue - iMin;
                if (i2 < i4) {
                    break;
                }
                v42.e(bArr, iMin, i4);
                iMin += i4;
            }
            if (iMin < iIntValue) {
                System.arraycopy(bArr, iMin, bArr2, i, i2);
                v42.l = i2;
            }
            if (v42.v == 4) {
                C5347jr1 c5347jr1 = v42.h;
                if (c5347jr1.b > 0) {
                    long jMax = Math.max((v42.r / 1000) - jLongValue, 0L);
                    C5347jr1 c5347jr2 = v42.m;
                    c5498kQ2 = c5498kQ5;
                    c5498kQ3 = c5498kQ6;
                    if (((((long) c5347jr2.b) * 1000) / (((long) v42.a) * 2)) + jMax <= 80) {
                        int i6 = v42.o;
                        int i7 = c5347jr1.b;
                        v42.o = i6 + i7;
                        z2 = false;
                        c5347jr2.a(c5347jr1.a, 0, i7);
                        c5347jr1.b = 0;
                    }
                } else {
                    c5498kQ2 = c5498kQ5;
                    c5498kQ3 = c5498kQ6;
                }
                z2 = false;
            } else {
                c5498kQ2 = c5498kQ5;
                c5498kQ3 = c5498kQ6;
                z2 = false;
            }
            byte[] bArrB = v42.b(jLongValue);
            if (c7762ss1.r0) {
                if (bArrB.length == 0) {
                    z3 = true;
                    z4 = true;
                } else {
                    z4 = z2;
                    z3 = true;
                }
                if (!z4) {
                    bArrB = c7762ss1.o0.b(bArrB.length, bArrB);
                }
            } else {
                z3 = true;
            }
            C6959ps1.c(c5498kQ4, c7762ss1, z5, c4696hQ1, c5498kQ2, c5498kQ3, arrayList, c5498kQ1, c5498kQ8, d, c4696hQ2, j, j2, str, c5498kQ9, z6, j3, c5498kQ10, c5498kQ11, c5498kQ12, c5498kQ13, c5230jQ1, bArrB);
            z = z3;
        }
        return Boolean.valueOf(z);
    }
}
