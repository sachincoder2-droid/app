package defpackage;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class FT0 {
    public static final Set g;
    public static final LinkedHashSet h;
    public final int a;
    public final int[][] b;
    public final int c;
    public final int d;
    public final int e;
    public final Set f;

    static {
        Set setI = B52.i(8, 21, 34, 47);
        g = setI;
        h = B52.g(setI, B52.i(0, 13, 26, 39));
    }

    public FT0(int i, int[][] iArr, int i2, int i3, int i4, Set set) {
        this.a = i;
        this.b = iArr;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = set;
    }

    public final C5911ly1 a(C8184uS0 c8184uS0) {
        boolean zIsEmpty;
        boolean z;
        boolean zE = e();
        boolean z2 = c8184uS0.c;
        int i = c8184uS0.a;
        int i2 = c8184uS0.b;
        if (zE || 1 > i || i >= 7) {
            zIsEmpty = false;
        } else {
            List listH = h(i);
            zIsEmpty = z2 ? listH.isEmpty() : listH.contains(Integer.valueOf(i2));
        }
        if (!zIsEmpty) {
            return null;
        }
        int i3 = this.d;
        int i4 = this.c;
        if (z2) {
            boolean z3 = i == 6 && i3 >= 2;
            int i5 = i(i4);
            return new C5911ly1(new FT0(this.a, d(), i5, 0, -1, this.f), new C8720wS0(i4, c8184uS0, -2, -2, Q50.O, i5, false, z3, false));
        }
        int[][] iArrD = d();
        int i6 = iArrD[i4][i2];
        int iIntValue = C6718oz0.q(i6, i).intValue();
        iArrD[i4][i2] = iIntValue;
        ArrayList arrayList = new ArrayList();
        int i7 = 51;
        int i8 = -1;
        if (iIntValue >= 0 && iIntValue < 51) {
            int iB = C6718oz0.b(c(i4), iIntValue);
            if (!h.contains(Integer.valueOf(iB))) {
                int i9 = 0;
                while (i9 < this.a) {
                    if (i9 != i4) {
                        int i10 = 0;
                        while (i10 < 4) {
                            int i11 = iArrD[i9][i10];
                            if ((i11 >= 0 && i11 < i7) && C6718oz0.b(c(i9), i11) == iB) {
                                iArrD[i9][i10] = i8;
                                arrayList.add(new C5911ly1(Integer.valueOf(i9), Integer.valueOf(i10)));
                            }
                            i10++;
                            i7 = 51;
                            i8 = -1;
                        }
                    }
                    i9++;
                    i7 = 51;
                    i8 = -1;
                }
            }
        }
        int[] iArr = iArrD[i4];
        int length = iArr.length;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                z = true;
                break;
            }
            if (!(iArr[i12] == 56)) {
                z = false;
                break;
            }
            i12++;
        }
        boolean z4 = !z && (i == 6 || (arrayList.isEmpty() ^ true) || iIntValue == 56);
        int i13 = (z || z4) ? i4 : i(i4);
        return new C5911ly1(new FT0(this.a, iArrD, i13, (z4 && i == 6) ? i3 + 1 : 0, z ? i4 : -1, this.f), new C8720wS0(i4, c8184uS0, i6, iIntValue, arrayList, i13, z4, false, z));
    }

    public final String b() {
        StringBuilder sb = new StringBuilder("ludo|");
        int i = this.a;
        sb.append(i);
        sb.append("|t");
        sb.append(this.c);
        sb.append("|s");
        sb.append(this.d);
        sb.append("|w");
        int i2 = this.e;
        sb.append(i2 >= 0 ? String.valueOf(i2) : "-");
        for (int i3 = 0; i3 < i; i3++) {
            sb.append('|');
            sb.append(c(i3).O);
            sb.append(':');
            int[] iArr = this.b[i3];
            StringBuilder sb2 = new StringBuilder();
            sb2.append((CharSequence) "");
            int i4 = 0;
            for (int i5 : iArr) {
                i4++;
                if (i4 > 1) {
                    sb2.append((CharSequence) ",");
                }
                sb2.append((CharSequence) String.valueOf(i5));
            }
            sb2.append((CharSequence) "");
            sb.append(sb2.toString());
        }
        return sb.toString();
    }

    public final ZR0 c(int i) {
        return (ZR0) C6718oz0.f(this.a).get(i);
    }

    public final int[][] d() {
        int i = this.a;
        int[][] iArr = new int[i][];
        for (int i2 = 0; i2 < i; i2++) {
            int[] iArr2 = this.b[i2];
            iArr[i2] = Arrays.copyOf(iArr2, iArr2.length);
        }
        return iArr;
    }

    public final boolean e() {
        return this.e >= 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof FT0) {
            FT0 ft0 = (FT0) obj;
            if (ft0.b().equals(b()) && AbstractC2894ag3.b(ft0.f, this.f)) {
                return true;
            }
        }
        return false;
    }

    public final String f() {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(b().getBytes(SD.a));
        StringBuilder sb = new StringBuilder(16);
        int iE = 0;
        while (iE < 8) {
            byte b = bArrDigest[iE];
            sb.append("0123456789abcdef".charAt((b & 255) >> 4));
            iE = AbstractC3708dj.e("0123456789abcdef", b & 15, sb, iE, 1);
        }
        return sb.toString();
    }

    public final int g(int i) {
        int i2 = 0;
        for (int i3 : this.b[i]) {
            if (i3 == 56) {
                i2++;
            }
        }
        return i2;
    }

    public final List h(int i) {
        if (1 > i || i >= 7) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        boolean zE = e();
        Q50 q50 = Q50.O;
        if (zE) {
            return q50;
        }
        if (i == 6 && this.d >= 2) {
            return q50;
        }
        ArrayList arrayList = new ArrayList(4);
        for (int i2 = 0; i2 < 4; i2++) {
            if (C6718oz0.q(this.b[this.c][i2], i) != null) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        return arrayList;
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final int i(int i) {
        int i2;
        int i3 = 1;
        int i4 = this.a;
        if (1 <= i4) {
            while (true) {
                i2 = (i + i3) % i4;
                if (!this.f.contains(Integer.valueOf(i2)) || i2 == i) {
                    break;
                }
                if (i3 != i4) {
                    i3++;
                }
            }
            return i2;
        }
        return i;
    }

    public final int j(int i, int i2) {
        return this.b[i][i2];
    }

    public final FT0 k(int i) {
        if (i >= 0 && i < this.a) {
            Integer numValueOf = Integer.valueOf(i);
            Set set = this.f;
            if (!set.contains(numValueOf)) {
                LinkedHashSet linkedHashSetH = B52.h(set, Integer.valueOf(i));
                int i2 = this.c;
                if (i2 != i) {
                    return new FT0(this.a, d(), this.c, this.d, this.e, linkedHashSetH);
                }
                int[][] iArr = this.b;
                int i3 = this.a;
                return new FT0(i3, d(), new FT0(i3, iArr, i2, 0, this.e, linkedHashSetH).i(i), 0, this.e, linkedHashSetH);
            }
        }
        return this;
    }

    public final String toString() {
        Set set = this.f;
        if (set.isEmpty()) {
            return b();
        }
        return b() + " left=" + AbstractC6552oM.j0(set);
    }
}
