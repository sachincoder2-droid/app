package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: iB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4904iB1 {
    public final List a;
    public final int b;
    public int c;
    public final ArrayList d;
    public final C1495Oj1 e;
    public final C3208br2 f;

    public C4904iB1(ArrayList arrayList, int i) {
        this.a = arrayList;
        this.b = i;
        if (!(i >= 0)) {
            Se3.d("Invalid start index");
            throw null;
        }
        this.d = new ArrayList();
        C1495Oj1 c1495Oj1 = new C1495Oj1();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            NF0 nf0 = (NF0) this.a.get(i3);
            int i4 = nf0.c;
            int i5 = nf0.d;
            c1495Oj1.i(i4, new C3190bn0(i3, i2, i5));
            i2 += i5;
        }
        this.e = c1495Oj1;
        this.f = new C3208br2(new QA0(this, 24));
    }

    public final boolean a(int i, int i2) {
        int i3;
        C1495Oj1 c1495Oj1 = this.e;
        C3190bn0 c3190bn0 = (C3190bn0) c1495Oj1.f(i);
        if (c3190bn0 == null) {
            return false;
        }
        int i4 = c3190bn0.b;
        int i5 = i2 - c3190bn0.c;
        c3190bn0.c = i2;
        if (i5 == 0) {
            return true;
        }
        Object[] objArr = c1495Oj1.c;
        long[] jArr = c1495Oj1.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i6 = 0;
        while (true) {
            long j = jArr[i6];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((255 & j) < 128) {
                        C3190bn0 c3190bn1 = (C3190bn0) objArr[(i6 << 3) + i8];
                        if (c3190bn1.b >= i4 && !c3190bn1.equals(c3190bn0) && (i3 = c3190bn1.b + i5) >= 0) {
                            c3190bn1.b = i3;
                        }
                    }
                    j >>= 8;
                }
                if (i7 != 8) {
                    return true;
                }
            }
            if (i6 == length) {
                return true;
            }
            i6++;
        }
    }
}
