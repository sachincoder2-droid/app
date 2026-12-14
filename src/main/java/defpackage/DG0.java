package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class DG0 implements T30 {
    public final C5062in a;

    public DG0(C5062in c5062in) {
        this.a = c5062in;
    }

    @Override // defpackage.T30, defpackage.InterfaceC9302yd
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final C5207jK2 a(UF2 uf2) {
        int[] iArr;
        Object[] objArr;
        int i;
        C5062in c5062in = this.a;
        C1391Nj1 c1391Nj1 = new C1391Nj1(((C1495Oj1) c5062in.b).e + 2);
        C1495Oj1 c1495Oj1 = (C1495Oj1) c5062in.b;
        C1495Oj1 c1495Oj2 = new C1495Oj1(c1495Oj1.e);
        int[] iArr2 = c1495Oj1.b;
        Object[] objArr2 = c1495Oj1.c;
        long[] jArr = c1495Oj1.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j & 255) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr2[i6];
                            CG0 cg0 = (CG0) objArr2[i6];
                            c1391Nj1.a(i7);
                            c1495Oj2.i(i7, new C4941iK2((AbstractC0430Ed) uf2.a.k(cg0.a), cg0.b, cg0.c));
                            i = 8;
                        } else {
                            i = i3;
                        }
                        j >>= i;
                        i5++;
                        i3 = i;
                        iArr2 = iArr2;
                        objArr2 = objArr2;
                    }
                    iArr = iArr2;
                    objArr = objArr2;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    iArr = iArr2;
                    objArr = objArr2;
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                iArr2 = iArr;
                objArr2 = objArr;
            }
        }
        if (!c1495Oj1.b(0)) {
            int i8 = c1391Nj1.b;
            if (i8 < 0) {
                throw new IndexOutOfBoundsException("Index 0 must be in 0.." + c1391Nj1.b);
            }
            c1391Nj1.b(i8 + 1);
            int[] iArr3 = c1391Nj1.a;
            int i9 = c1391Nj1.b;
            if (i9 != 0) {
                AbstractC0450Ei.l(1, 0, i9, iArr3, iArr3);
            }
            iArr3[0] = 0;
            c1391Nj1.b++;
        }
        if (!c1495Oj1.b(c5062in.a)) {
            c1391Nj1.a(c5062in.a);
        }
        int i10 = c1391Nj1.b;
        if (i10 != 0) {
            Arrays.sort(c1391Nj1.a, 0, i10);
        }
        return new C5207jK2(c1391Nj1, c1495Oj2, c5062in.a, AbstractC6207n40.d);
    }
}
