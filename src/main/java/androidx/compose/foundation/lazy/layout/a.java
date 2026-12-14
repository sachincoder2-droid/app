package androidx.compose.foundation.lazy.layout;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC6552oM;
import defpackage.AbstractC7891tM;
import defpackage.AbstractC9355yo2;
import defpackage.BY1;
import defpackage.C0991Jn0;
import defpackage.C4249fk1;
import defpackage.C5319jk1;
import defpackage.C8289uq0;
import defpackage.DY1;
import defpackage.InterfaceC3170bi1;
import defpackage.NJ0;
import defpackage.PJ0;
import defpackage.TJ0;
import defpackage.VJ0;
import defpackage.WJ0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final C4249fk1 a;
    public TJ0 b;
    public final C5319jk1 c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public final InterfaceC3170bi1 i;

    public a() {
        long[] jArr = BY1.a;
        this.a = new C4249fk1();
        int i = DY1.a;
        this.c = new C5319jk1();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new AbstractC4776hi1(this) { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement
            public final a b;

            {
                this.b = this;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) && AbstractC2894ag3.b(this.b, ((LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) obj).b);
            }

            public final int hashCode() {
                return this.b.hashCode();
            }

            @Override // defpackage.AbstractC4776hi1
            public final AbstractC2902ai1 m() {
                NJ0 nj0 = new NJ0();
                nj0.b0 = this.b;
                return nj0;
            }

            @Override // defpackage.AbstractC4776hi1
            public final void n(AbstractC2902ai1 abstractC2902ai1) {
                NJ0 nj0 = (NJ0) abstractC2902ai1;
                a aVar = nj0.b0;
                a aVar2 = this.b;
                if (AbstractC2894ag3.b(aVar, aVar2) || !nj0.O.a0) {
                    return;
                }
                nj0.b0.e();
                aVar2.getClass();
                nj0.b0 = aVar2;
            }

            public final String toString() {
                return "DisplayingDisappearingItemsElement(animator=" + this.b + ')';
            }
        };
    }

    public static int f(int[] iArr, VJ0 vj0) {
        int iG = vj0.g();
        int iE = vj0.e() + iG;
        int iMax = 0;
        while (iG < iE) {
            int iC = vj0.c() + iArr[iG];
            iArr[iG] = iC;
            iMax = Math.max(iMax, iC);
            iG++;
        }
        return iMax;
    }

    public final void a(int i, Object obj) {
        AbstractC9355yo2.m(this.a.e(obj));
    }

    public final long b() {
        ArrayList arrayList = this.h;
        if (arrayList.size() <= 0) {
            return 0L;
        }
        AbstractC9355yo2.m(arrayList.get(0));
        throw null;
    }

    public final void c(int i, int i2, ArrayList arrayList, C0991Jn0 c0991Jn0, WJ0 wj0, boolean z, int i3, boolean z2, int i4, int i5) {
        C5319jk1 c5319jk1;
        ArrayList arrayList2;
        long[] jArr;
        TJ0 tj0 = this.b;
        this.b = c0991Jn0;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            VJ0 vj0 = (VJ0) arrayList.get(i6);
            int iB = vj0.b();
            for (int i7 = 0; i7 < iB; i7++) {
                vj0.f(i7);
            }
        }
        C4249fk1 c4249fk1 = this.a;
        if (c4249fk1.e == 0) {
            e();
            return;
        }
        VJ0 vj1 = (VJ0) AbstractC6552oM.K(arrayList);
        if (vj1 != null) {
            vj1.getIndex();
        }
        boolean z3 = z || !z2;
        Object[] objArr = c4249fk1.b;
        long[] jArr2 = c4249fk1.a;
        int length = jArr2.length - 2;
        C5319jk1 c5319jk2 = this.c;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j = jArr2[i8];
                c5319jk1 = c5319jk2;
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j & 255) < 128) {
                            c5319jk1.a(objArr[(i8 << 3) + i10]);
                        }
                        j >>= 8;
                        i10++;
                        jArr2 = jArr2;
                    }
                    jArr = jArr2;
                    if (i9 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                }
                if (i8 == length) {
                    break;
                }
                i8++;
                c5319jk2 = c5319jk1;
                jArr2 = jArr;
            }
        } else {
            c5319jk1 = c5319jk2;
        }
        int size2 = arrayList.size();
        for (int i11 = 0; i11 < size2; i11++) {
            VJ0 vj2 = (VJ0) arrayList.get(i11);
            c5319jk1.j(vj2.getKey());
            int iB2 = vj2.b();
            for (int i12 = 0; i12 < iB2; i12++) {
                vj2.f(i12);
            }
            d(vj2.getKey());
        }
        int[] iArr = new int[i3];
        for (int i13 = 0; i13 < i3; i13++) {
            iArr[i13] = 0;
        }
        ArrayList arrayList3 = this.e;
        ArrayList arrayList4 = this.d;
        if (z3 && tj0 != null) {
            if (!arrayList4.isEmpty()) {
                if (arrayList4.size() > 1) {
                    AbstractC7891tM.t(arrayList4, new PJ0(tj0, 2));
                }
                if (arrayList4.size() > 0) {
                    VJ0 vj3 = (VJ0) arrayList4.get(0);
                    f(iArr, vj3);
                    AbstractC9355yo2.m(c4249fk1.e(vj3.getKey()));
                    vj3.d(0);
                    throw null;
                }
                Arrays.fill(iArr, 0, i3, 0);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > 1) {
                    AbstractC7891tM.t(arrayList3, new PJ0(tj0, 0));
                }
                if (arrayList3.size() > 0) {
                    VJ0 vj4 = (VJ0) arrayList3.get(0);
                    f(iArr, vj4);
                    AbstractC9355yo2.m(c4249fk1.e(vj4.getKey()));
                    vj4.d(0);
                    throw null;
                }
                Arrays.fill(iArr, 0, i3, 0);
            }
        }
        Object[] objArr2 = c5319jk1.b;
        long[] jArr3 = c5319jk1.a;
        int length2 = jArr3.length - 2;
        ArrayList arrayList5 = this.g;
        ArrayList arrayList6 = this.f;
        if (length2 >= 0) {
            int i14 = length2;
            int i15 = 0;
            while (true) {
                long j2 = jArr3[i15];
                arrayList2 = arrayList3;
                long[] jArr4 = jArr3;
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i16 = 8;
                    int i17 = 8 - ((~(i15 - i14)) >>> 31);
                    long j3 = j2;
                    int i18 = 0;
                    while (i18 < i17) {
                        if ((j3 & 255) < 128) {
                            Object obj = objArr2[(i15 << 3) + i18];
                            AbstractC9355yo2.m(c4249fk1.e(obj));
                            c0991Jn0.b(obj);
                            throw null;
                        }
                        j3 >>= i16;
                        i18++;
                        i16 = 8;
                    }
                    if (i17 != i16) {
                        break;
                    }
                }
                int i19 = i14;
                if (i15 == i19) {
                    break;
                }
                i15++;
                i14 = i19;
                arrayList3 = arrayList2;
                jArr3 = jArr4;
            }
        } else {
            arrayList2 = arrayList3;
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 1) {
                AbstractC7891tM.t(arrayList6, new PJ0(c0991Jn0, 3));
            }
            if (arrayList6.size() > 0) {
                VJ0 vj5 = (VJ0) arrayList6.get(0);
                AbstractC9355yo2.m(c4249fk1.e(vj5.getKey()));
                f(iArr, vj5);
                if (!z) {
                    throw null;
                }
                ((VJ0) AbstractC6552oM.I(arrayList)).d(0);
                throw null;
            }
            Arrays.fill(iArr, 0, i3, 0);
        }
        if (!arrayList5.isEmpty()) {
            if (arrayList5.size() > 1) {
                AbstractC7891tM.t(arrayList5, new PJ0(c0991Jn0, 1));
            }
            if (arrayList5.size() > 0) {
                VJ0 vj6 = (VJ0) arrayList5.get(0);
                AbstractC9355yo2.m(c4249fk1.e(vj6.getKey()));
                f(iArr, vj6);
                if (!z) {
                    throw null;
                }
                ((VJ0) AbstractC6552oM.R(arrayList)).d(0);
                throw null;
            }
        }
        Collections.reverse(arrayList6);
        arrayList.addAll(0, arrayList6);
        arrayList.addAll(arrayList5);
        arrayList4.clear();
        arrayList2.clear();
        arrayList6.clear();
        arrayList5.clear();
        c5319jk1.b();
    }

    public final void d(Object obj) {
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0048 A[LOOP:0: B:7:0x0011->B:18:0x0048, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x004b A[EDGE_INSN: B:23:0x004b->B:19:0x004b BREAK  A[LOOP:0: B:7:0x0011->B:18:0x0048], SYNTHETIC] */
    public final void e() {
        C4249fk1 c4249fk1 = this.a;
        if (c4249fk1.e != 0) {
            Object[] objArr = c4249fk1.c;
            long[] jArr = c4249fk1.a;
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
                                AbstractC9355yo2.m(objArr[(i << 3) + i3]);
                                throw null;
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
            c4249fk1.a();
        }
        this.b = C8289uq0.h0;
    }
}
