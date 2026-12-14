package defpackage;

/* JADX INFO: renamed from: sy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7786sy1 {
    public static final long a;
    public static final /* synthetic */ int b = 0;

    static {
        C3566dB2[] c3566dB2Arr = C3298cB2.b;
        a = C3298cB2.c;
    }

    public static final C7518ry1 a(C7518ry1 c7518ry1, int i, int i2, long j, C8114uA2 c8114uA2, C5454kF1 c5454kF1, BN0 bn0, int i3, int i4, OA2 oa2) {
        long j2;
        int i5 = i;
        int i6 = i2;
        C8114uA2 c8114uA3 = c8114uA2;
        C5454kF1 c5454kF2 = c5454kF1;
        BN0 bn1 = bn0;
        int i7 = i3;
        int i8 = i4;
        OA2 oa3 = oa2;
        if (C9131xz2.b(i, Integer.MIN_VALUE) || C9131xz2.b(i, c7518ry1.a)) {
            if (!Xa3.n(j)) {
                j2 = j;
                if (C3298cB2.a(j2, c7518ry1.c)) {
                }
            } else {
                j2 = j;
            }
            if ((c8114uA3 == null || c8114uA3.equals(c7518ry1.d)) && ((C0833Hz2.a(i6, Integer.MIN_VALUE) || C0833Hz2.a(i6, c7518ry1.b)) && ((c5454kF2 == null || c5454kF2.equals(c7518ry1.e)) && ((bn1 == null || bn1.equals(c7518ry1.f)) && ((i7 == 0 || i7 == c7518ry1.g) && ((C1958Sv0.a(i8, Integer.MIN_VALUE) || C1958Sv0.a(i8, c7518ry1.h)) && (oa3 == null || oa3.equals(c7518ry1.i)))))))) {
                return c7518ry1;
            }
        } else {
            j2 = j;
        }
        long j3 = Xa3.n(j) ? c7518ry1.c : j2;
        if (c8114uA3 == null) {
            c8114uA3 = c7518ry1.d;
        }
        if (C9131xz2.b(i, Integer.MIN_VALUE)) {
            i5 = c7518ry1.a;
        }
        if (C0833Hz2.a(i6, Integer.MIN_VALUE)) {
            i6 = c7518ry1.b;
        }
        C5454kF1 c5454kF3 = c7518ry1.e;
        if (c5454kF3 != null && c5454kF2 == null) {
            c5454kF2 = c5454kF3;
        }
        if (bn1 == null) {
            bn1 = c7518ry1.f;
        }
        if (i7 == 0) {
            i7 = c7518ry1.g;
        }
        if (C1958Sv0.a(i8, Integer.MIN_VALUE)) {
            i8 = c7518ry1.h;
        }
        if (oa3 == null) {
            oa3 = c7518ry1.i;
        }
        return new C7518ry1(i5, i6, j3, c8114uA3, c5454kF2, bn1, i7, i8, oa3);
    }
}
