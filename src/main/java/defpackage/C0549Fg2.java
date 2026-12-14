package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Fg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0549Fg2 implements Iterable, TE0 {
    public static final C0549Fg2 S = new C0549Fg2(0, 0, 0, null);
    public final long O;
    public final long P;
    public final int Q;
    public final int[] R;

    public C0549Fg2(long j, long j2, int i, int[] iArr) {
        this.O = j;
        this.P = j2;
        this.Q = i;
        this.R = iArr;
    }

    public final C0549Fg2 d(C0549Fg2 c0549Fg2) {
        C0549Fg2 c0549Fg2E;
        int[] iArr;
        C0549Fg2 c0549Fg3 = S;
        if (c0549Fg2 == c0549Fg3) {
            return this;
        }
        if (this == c0549Fg3) {
            return c0549Fg3;
        }
        int i = c0549Fg2.Q;
        int[] iArr2 = c0549Fg2.R;
        long j = c0549Fg2.P;
        long j2 = c0549Fg2.O;
        int i2 = this.Q;
        if (i == i2 && iArr2 == (iArr = this.R)) {
            return new C0549Fg2(this.O & (~j2), this.P & (~j), i2, iArr);
        }
        if (iArr2 != null) {
            c0549Fg2E = this;
            for (int i3 : iArr2) {
                c0549Fg2E = c0549Fg2E.e(i3);
            }
        } else {
            c0549Fg2E = this;
        }
        int i4 = c0549Fg2.Q;
        if (j != 0) {
            for (int i5 = 0; i5 < 64; i5++) {
                if (((1 << i5) & j) != 0) {
                    c0549Fg2E = c0549Fg2E.e(i5 + i4);
                }
            }
        }
        if (j2 != 0) {
            for (int i6 = 0; i6 < 64; i6++) {
                if (((1 << i6) & j2) != 0) {
                    c0549Fg2E = c0549Fg2E.e(i6 + 64 + i4);
                }
            }
        }
        return c0549Fg2E;
    }

    public final C0549Fg2 e(int i) {
        int[] iArr;
        int iA;
        int i2 = this.Q;
        int i3 = i - i2;
        if (i3 >= 0 && i3 < 64) {
            long j = 1 << i3;
            long j2 = this.P;
            if ((j2 & j) != 0) {
                return new C0549Fg2(this.O, j2 & (~j), i2, this.R);
            }
        } else if (i3 >= 64 && i3 < 128) {
            long j3 = 1 << (i3 - 64);
            long j4 = this.O;
            if ((j4 & j3) != 0) {
                return new C0549Fg2(j4 & (~j3), this.P, i2, this.R);
            }
        } else if (i3 < 0 && (iArr = this.R) != null && (iA = N03.a(i, iArr)) >= 0) {
            int length = iArr.length;
            int i4 = length - 1;
            if (i4 == 0) {
                return new C0549Fg2(this.O, this.P, this.Q, null);
            }
            int[] iArr2 = new int[i4];
            if (iA > 0) {
                AbstractC0450Ei.l(0, 0, iA, iArr, iArr2);
            }
            if (iA < i4) {
                AbstractC0450Ei.l(iA, iA + 1, length, iArr, iArr2);
            }
            return new C0549Fg2(this.O, this.P, this.Q, iArr2);
        }
        return this;
    }

    public final boolean f(int i) {
        int[] iArr;
        int i2 = i - this.Q;
        if (i2 >= 0 && i2 < 64) {
            return ((1 << i2) & this.P) != 0;
        }
        if (i2 >= 64 && i2 < 128) {
            return ((1 << (i2 - 64)) & this.O) != 0;
        }
        if (i2 <= 0 && (iArr = this.R) != null) {
            return N03.a(i, iArr) >= 0;
        }
        return false;
    }

    public final C0549Fg2 h(C0549Fg2 c0549Fg2) {
        C0549Fg2 c0549Fg2I;
        int[] iArr;
        C0549Fg2 c0549Fg2I2 = c0549Fg2;
        C0549Fg2 c0549Fg3 = S;
        if (c0549Fg2I2 == c0549Fg3) {
            return this;
        }
        if (this == c0549Fg3) {
            return c0549Fg2I2;
        }
        int i = c0549Fg2I2.Q;
        long j = this.P;
        long j2 = this.O;
        int[] iArr2 = c0549Fg2I2.R;
        long j3 = c0549Fg2I2.P;
        long j4 = c0549Fg2I2.O;
        int i2 = this.Q;
        if (i == i2 && iArr2 == (iArr = this.R)) {
            return new C0549Fg2(j2 | j4, j | j3, i2, iArr);
        }
        int[] iArr3 = this.R;
        if (iArr3 == null) {
            if (iArr3 != null) {
                for (int i3 : iArr3) {
                    c0549Fg2I2 = c0549Fg2I2.i(i3);
                }
            }
            int i4 = this.Q;
            if (j != 0) {
                for (int i5 = 0; i5 < 64; i5++) {
                    if (((1 << i5) & j) != 0) {
                        c0549Fg2I2 = c0549Fg2I2.i(i5 + i4);
                    }
                }
            }
            if (j2 == 0) {
                return c0549Fg2I2;
            }
            for (int i6 = 0; i6 < 64; i6++) {
                if (((1 << i6) & j2) != 0) {
                    c0549Fg2I2 = c0549Fg2I2.i(i6 + 64 + i4);
                }
            }
            return c0549Fg2I2;
        }
        if (iArr2 != null) {
            c0549Fg2I = this;
            for (int i7 : iArr2) {
                c0549Fg2I = c0549Fg2I.i(i7);
            }
        } else {
            c0549Fg2I = this;
        }
        int i8 = c0549Fg2I2.Q;
        if (j3 != 0) {
            for (int i9 = 0; i9 < 64; i9++) {
                if (((1 << i9) & j3) != 0) {
                    c0549Fg2I = c0549Fg2I.i(i9 + i8);
                }
            }
        }
        if (j4 != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if (((1 << i10) & j4) != 0) {
                    c0549Fg2I = c0549Fg2I.i(i10 + 64 + i8);
                }
            }
        }
        return c0549Fg2I;
    }

    public final C0549Fg2 i(int i) {
        long j;
        int i2;
        int i3 = this.Q;
        int i4 = i - i3;
        long j2 = this.P;
        if (i4 < 0 || i4 >= 64) {
            long j3 = this.O;
            if (i4 < 64 || i4 >= 128) {
                int[] iArrP0 = this.R;
                if (i4 < 128) {
                    if (iArrP0 == null) {
                        return new C0549Fg2(j3, j2, i3, new int[]{i});
                    }
                    int iA = N03.a(i, iArrP0);
                    if (iA < 0) {
                        int i5 = -(iA + 1);
                        int length = iArrP0.length;
                        int[] iArr = new int[length + 1];
                        AbstractC0450Ei.l(0, 0, i5, iArrP0, iArr);
                        AbstractC0450Ei.l(i5 + 1, i5, length, iArrP0, iArr);
                        iArr[i5] = i;
                        return new C0549Fg2(this.O, this.P, this.Q, iArr);
                    }
                } else if (!f(i)) {
                    int i6 = ((i + 1) / 64) * 64;
                    int i7 = this.Q;
                    ArrayList arrayList = null;
                    long j4 = j3;
                    while (true) {
                        if (i7 >= i6) {
                            j = j2;
                            i2 = i7;
                            break;
                        }
                        if (j2 != 0) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                if (iArrP0 != null) {
                                    for (int i8 : iArrP0) {
                                        arrayList.add(Integer.valueOf(i8));
                                    }
                                }
                            }
                            for (int i9 = 0; i9 < 64; i9++) {
                                if (((1 << i9) & j2) != 0) {
                                    arrayList.add(Integer.valueOf(i9 + i7));
                                }
                            }
                        }
                        if (j4 == 0) {
                            i2 = i6;
                            j = 0;
                            break;
                        }
                        i7 += 64;
                        j2 = j4;
                        j4 = 0;
                    }
                    if (arrayList != null) {
                        iArrP0 = AbstractC6552oM.p0(arrayList);
                    }
                    return new C0549Fg2(j4, j, i2, iArrP0).i(i);
                }
            } else {
                long j5 = 1 << (i4 - 64);
                if ((j3 & j5) == 0) {
                    return new C0549Fg2(j3 | j5, j2, i3, this.R);
                }
            }
        } else {
            long j6 = 1 << i4;
            if ((j2 & j6) == 0) {
                return new C0549Fg2(this.O, j2 | j6, i3, this.R);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return AbstractC2734a52.c(new C0445Eg2(this, null));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) String.valueOf(obj));
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
