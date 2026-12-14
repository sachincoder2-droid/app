package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: rw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7511rw2 {
    public static final C7244qw2 t = new C7244qw2(0, 0, false, false, false, false, false);
    public int g;
    public int h;
    public int j;
    public int k;
    public int l;
    public int m;
    public long p;
    public long q;
    public final int a = 5000;
    public final int b = 2000;
    public final int c = 32;
    public final long d = 300;
    public final ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
    public final ArrayList i = new ArrayList();
    public C7244qw2 n = t;
    public final C5597kn o = new C5597kn();
    public int r = 1;
    public final StringBuilder s = new StringBuilder();

    public static final int a(ArrayList arrayList) {
        Integer num = (Integer) AbstractC6552oM.L(0, arrayList);
        int iIntValue = num != null ? num.intValue() : 1;
        if (iIntValue <= 0) {
            return 1;
        }
        return iIntValue;
    }

    public static C6172mw2 h(C6440nw2 c6440nw2, C5597kn c5597kn, int i) {
        Object obj;
        ArrayList arrayList;
        int i2;
        String string = c6440nw2.b.toString();
        if (i > 0) {
            string = AbstractC5868ln2.B(i, string);
        }
        List listA = Eh3.a(string, c5597kn);
        ArrayList arrayList2 = new ArrayList(string.length() + 8);
        StringBuilder sb = new StringBuilder(string.length() + 8);
        Iterator it = listA.iterator();
        int i3 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            obj = t;
            arrayList = c6440nw2.c;
            if (!zHasNext) {
                break;
            }
            C4593h22 c4593h22 = (C4593h22) it.next();
            int i4 = c4593h22.a;
            while (i3 < i4) {
                sb.append(string.charAt(i3));
                arrayList2.add(arrayList.get(i3));
                i3++;
            }
            int i5 = c4593h22.a;
            if (i5 >= 0 && i5 <= AbstractC6820pM.f(arrayList)) {
                obj = arrayList.get(i5);
            }
            C7244qw2 c7244qw2 = (C7244qw2) obj;
            String str = c4593h22.c;
            int length = str.length();
            for (int i6 = 0; i6 < length; i6++) {
                sb.append(str.charAt(i6));
                arrayList2.add(c7244qw2);
            }
            i3 = c4593h22.b;
        }
        int length2 = string.length();
        while (i3 < length2) {
            sb.append(string.charAt(i3));
            arrayList2.add(arrayList.get(i3));
            i3++;
        }
        if (c6440nw2.d && i == 0) {
            sb.append((char) 8230);
            arrayList2.add(obj);
        }
        String string2 = sb.toString();
        ArrayList arrayList3 = new ArrayList();
        for (int i7 = 0; i7 < arrayList2.size(); i7 = i2) {
            C7244qw2 c7244qw3 = (C7244qw2) arrayList2.get(i7);
            i2 = i7 + 1;
            while (i2 < arrayList2.size() && AbstractC2894ag3.b(arrayList2.get(i2), c7244qw3)) {
                i2++;
            }
            if (!c7244qw3.equals(obj)) {
                arrayList3.add(new C6976pw2(i7, i2, c7244qw3));
            }
        }
        return new C6172mw2(c6440nw2.a, string2, arrayList3);
    }

    public final C6440nw2 b() {
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            arrayList.add(new C6440nw2(this.q));
        }
        int i = AbstractC9316yf3.i(this.j, 0, arrayList.size() - 1);
        this.j = i;
        return (C6440nw2) arrayList.get(i);
    }

    public final void c(int i) {
        C6440nw2 c6440nw2B = b();
        ArrayList arrayList = c6440nw2B.c;
        StringBuilder sb = c6440nw2B.b;
        if (i == 0) {
            if (this.k < sb.length()) {
                sb.setLength(this.k);
                while (arrayList.size() > this.k) {
                    NK.k(arrayList, 1);
                }
                c6440nw2B.d = false;
                return;
            }
            return;
        }
        if (i != 1) {
            if (i != 2) {
                return;
            }
            sb.setLength(0);
            arrayList.clear();
            c6440nw2B.d = false;
            return;
        }
        int iMin = Math.min(this.k + 1, sb.length());
        for (int i2 = 0; i2 < iMin; i2++) {
            sb.setCharAt(i2, ' ');
            arrayList.set(i2, t);
        }
    }

    /* JADX WARN: Code duplicated, block: B:150:0x03ad A[PHI: r4
  0x03ad: PHI (r4v75 int) = (r4v71 int), (r4v71 int), (r4v74 int), (r4v74 int), (r4v74 int) binds: [B:149:0x03ab, B:152:0x03b6, B:154:0x03d1, B:155:0x03d3, B:156:0x03d5] A[DONT_GENERATE, DONT_INLINE]] */
    public final void d(long j, String str) {
        char c;
        int i;
        int i2;
        int i3;
        int i4;
        Integer numValueOf;
        Integer numValueOf2;
        int iE;
        C7244qw2 c7244qw2;
        int iIntValue;
        boolean z;
        int i5;
        int iIntValue2;
        char c2 = '\\';
        int i6 = 4;
        int i7 = 3;
        int i8 = 1;
        this.q = j;
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            arrayList.add(new C6440nw2(j));
        }
        int length = str.length();
        int i9 = 0;
        while (i9 < length) {
            char cCharAt = str.charAt(i9);
            int iC = AbstractC0094Ax.C(this.r);
            StringBuilder sb = this.s;
            if (iC != 0) {
                C7244qw2 c7244qw3 = t;
                if (iC == i8) {
                    c = c2;
                    this.r = i8;
                    if (cCharAt == '[') {
                        i2 = 3;
                        this.r = 3;
                        sb.setLength(0);
                        i = 4;
                    } else {
                        i2 = 3;
                        if (cCharAt == ']') {
                            i = 4;
                            this.r = 4;
                        } else {
                            i = 4;
                            if (cCharAt == '(' || cCharAt == ')' || cCharAt == '*' || cCharAt == '+') {
                                this.r = 6;
                            } else if (cCharAt == '7') {
                                this.l = this.j;
                                this.m = this.k;
                            } else if (cCharAt == '8') {
                                this.j = AbstractC9316yf3.i(this.l, 0, arrayList.size() - 1);
                                this.k = this.m;
                            } else if (cCharAt == 'E') {
                                f();
                            } else if (cCharAt == 'c') {
                                this.n = c7244qw3;
                            }
                        }
                    }
                } else if (iC != 2) {
                    if (iC != i7) {
                        if (iC == i6) {
                            this.r = cCharAt == c2 ? i8 : i6;
                        } else if (iC == 5) {
                            this.r = i8;
                        }
                    } else if (cCharAt == 7) {
                        this.r = i8;
                    } else if (cCharAt == 27) {
                        this.r = 5;
                    }
                    c = c2;
                    i = i6;
                    i2 = i7;
                    i3 = i8;
                } else {
                    int i10 = 48;
                    if (('0' > cCharAt || cCharAt >= '@') && (' ' > cCharAt || cCharAt >= '0')) {
                        String string = sb.toString();
                        if (AbstractC8011tn2.u(string, "?", false) || AbstractC8011tn2.u(string, ">", false)) {
                            i4 = i8;
                            c = '\\';
                        } else {
                            int i11 = 0;
                            while (true) {
                                if (i11 < string.length()) {
                                    char cCharAt2 = string.charAt(i11);
                                    if (' ' > cCharAt2 || cCharAt2 >= '0') {
                                        i11 += i8;
                                    } else {
                                        i4 = i8;
                                        c = '\\';
                                    }
                                } else {
                                    char[] cArr = new char[i8];
                                    cArr[0] = ';';
                                    List listD0 = AbstractC5868ln2.d0(string, cArr, 0, 6);
                                    ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listD0, 10));
                                    Iterator it = listD0.iterator();
                                    while (it.hasNext()) {
                                        arrayList2.add(AbstractC7743sn2.j(10, (String) it.next()));
                                    }
                                    if (cCharAt == 'm') {
                                        if (arrayList2.isEmpty()) {
                                            this.n = c7244qw3;
                                        } else {
                                            int i12 = 0;
                                            while (i12 < arrayList2.size()) {
                                                Integer num = (Integer) arrayList2.get(i12);
                                                int iIntValue3 = num != null ? num.intValue() : 0;
                                                if (iIntValue3 == 0) {
                                                    this.n = c7244qw3;
                                                } else if (iIntValue3 == i8) {
                                                    this.n = C7244qw2.a(this.n, 0, 0, true, false, false, false, false, 123);
                                                } else if (iIntValue3 == 2) {
                                                    this.n = C7244qw2.a(this.n, 0, 0, false, true, false, false, false, 119);
                                                } else if (iIntValue3 == i7) {
                                                    this.n = C7244qw2.a(this.n, 0, 0, false, false, true, false, false, 111);
                                                } else if (iIntValue3 == i6) {
                                                    this.n = C7244qw2.a(this.n, 0, 0, false, false, false, true, false, 95);
                                                } else if (iIntValue3 == 7) {
                                                    this.n = C7244qw2.a(this.n, 0, 0, false, false, false, false, true, 63);
                                                } else if (iIntValue3 == 21 || iIntValue3 == 22) {
                                                    this.n = C7244qw2.a(this.n, 0, 0, false, false, false, false, false, 115);
                                                } else if (iIntValue3 == 23) {
                                                    this.n = C7244qw2.a(this.n, 0, 0, false, false, false, false, false, 111);
                                                } else if (iIntValue3 == 24) {
                                                    this.n = C7244qw2.a(this.n, 0, 0, false, false, false, false, false, 95);
                                                } else if (iIntValue3 == 27) {
                                                    this.n = C7244qw2.a(this.n, 0, 0, false, false, false, false, false, 63);
                                                } else {
                                                    int[] iArr = AbstractC4887i73.a;
                                                    if (30 <= iIntValue3 && iIntValue3 < 38) {
                                                        this.n = C7244qw2.a(this.n, iArr[AbstractC9316yf3.i(iIntValue3 - 30, 0, 15)], 0, false, false, false, false, false, 126);
                                                    } else if (90 > iIntValue3 || iIntValue3 >= 98) {
                                                        if (40 <= iIntValue3 && iIntValue3 < i10) {
                                                            this.n = C7244qw2.a(this.n, 0, iArr[AbstractC9316yf3.i(iIntValue3 - 40, 0, 15)], false, false, false, false, false, 125);
                                                        } else if (100 <= iIntValue3 && iIntValue3 < 108) {
                                                            this.n = C7244qw2.a(this.n, 0, iArr[AbstractC9316yf3.i(iIntValue3 - 92, 0, 15)], false, false, false, false, false, 125);
                                                        } else if (iIntValue3 == 39) {
                                                            this.n = C7244qw2.a(this.n, 0, 0, false, false, false, false, false, 126);
                                                        } else if (iIntValue3 == 49) {
                                                            this.n = C7244qw2.a(this.n, 0, 0, false, false, false, false, false, 125);
                                                        } else if (iIntValue3 == 38 || iIntValue3 == i10) {
                                                            Integer num2 = (Integer) AbstractC6552oM.L(i12 + 1, arrayList2);
                                                            if (num2 != null && num2.intValue() == 5) {
                                                                i12 += 2;
                                                                Integer num3 = (Integer) AbstractC6552oM.L(i12, arrayList2);
                                                                if (num3 != null) {
                                                                    int iIntValue4 = num3.intValue();
                                                                    if (iIntValue4 < 0) {
                                                                        iE = 0;
                                                                    } else if (iIntValue4 < 16) {
                                                                        iE = AbstractC4887i73.b(iIntValue4);
                                                                    } else {
                                                                        if (iIntValue4 < 232) {
                                                                            int i13 = iIntValue4 - 16;
                                                                            int[] iArr2 = {0, 95, 135, 175, 215, 255};
                                                                            iE = AbstractC4887i73.e(iArr2[i13 / 36], iArr2[(i13 / 6) % 6], iArr2[i13 % 6]);
                                                                        } else if (iIntValue4 < 256) {
                                                                            int i14 = ((iIntValue4 - 232) * 10) + 8;
                                                                            iE = AbstractC4887i73.e(i14, i14, i14);
                                                                        } else {
                                                                            iE = 0;
                                                                        }
                                                                        numValueOf = Integer.valueOf(iE);
                                                                    }
                                                                    numValueOf = Integer.valueOf(iE);
                                                                } else {
                                                                    numValueOf = null;
                                                                }
                                                                numValueOf2 = numValueOf;
                                                            } else if (num2 != null && num2.intValue() == 2) {
                                                                Integer num4 = (Integer) AbstractC6552oM.L(i12 + 2, arrayList2);
                                                                Integer num5 = (Integer) AbstractC6552oM.L(i12 + 3, arrayList2);
                                                                i12 += 4;
                                                                Integer num6 = (Integer) AbstractC6552oM.L(i12, arrayList2);
                                                                numValueOf2 = (num4 == null || num5 == null || num6 == null) ? null : Integer.valueOf((AbstractC9316yf3.i(num4.intValue(), 0, 255) << 16) | (-16777216) | (AbstractC9316yf3.i(num5.intValue(), 0, 255) << 8) | AbstractC9316yf3.i(num6.intValue(), 0, 255));
                                                            }
                                                            if (numValueOf2 != null) {
                                                                if (iIntValue3 == 38) {
                                                                    c7244qw2 = this.n;
                                                                    iIntValue2 = numValueOf2.intValue();
                                                                    z = false;
                                                                    i5 = 126;
                                                                    iIntValue = 0;
                                                                } else {
                                                                    c7244qw2 = this.n;
                                                                    iIntValue = numValueOf2.intValue();
                                                                    z = false;
                                                                    i5 = 125;
                                                                    iIntValue2 = 0;
                                                                }
                                                                this.n = C7244qw2.a(c7244qw2, iIntValue2, iIntValue, false, false, z, false, false, i5);
                                                            }
                                                        }
                                                        i12++;
                                                        i8 = 1;
                                                        i6 = 4;
                                                        i7 = 3;
                                                        i10 = 48;
                                                    } else {
                                                        this.n = C7244qw2.a(this.n, iArr[AbstractC9316yf3.i(iIntValue3 - 82, 0, 15)], 0, false, false, false, false, false, 126);
                                                    }
                                                }
                                                i12++;
                                                i8 = 1;
                                                i6 = 4;
                                                i7 = 3;
                                                i10 = 48;
                                            }
                                        }
                                        c = '\\';
                                    } else {
                                        c = '\\';
                                        if (cCharAt == 'K') {
                                            Integer num7 = (Integer) AbstractC6552oM.L(0, arrayList2);
                                            c(num7 != null ? num7.intValue() : 0);
                                        } else {
                                            int i15 = this.b;
                                            if (cCharAt == 'G') {
                                                this.k = AbstractC9316yf3.i(a(arrayList2) - 1, 0, i15);
                                            } else if (cCharAt == 'C') {
                                                int iA = a(arrayList2) + this.k;
                                                if (iA <= i15) {
                                                    i15 = iA;
                                                }
                                                this.k = i15;
                                            } else if (cCharAt == 'D') {
                                                int iA2 = this.k - a(arrayList2);
                                                if (iA2 < 0) {
                                                    iA2 = 0;
                                                }
                                                this.k = iA2;
                                            } else if (cCharAt == 'A') {
                                                int iA3 = this.j - a(arrayList2);
                                                if (iA3 < 0) {
                                                    iA3 = 0;
                                                }
                                                this.j = iA3;
                                            } else if (cCharAt == 'B') {
                                                int iA4 = a(arrayList2) + this.j;
                                                int size = arrayList.size() - 1;
                                                if (iA4 > size) {
                                                    iA4 = size;
                                                }
                                                this.j = iA4;
                                            } else if (cCharAt == 'E') {
                                                int iA5 = a(arrayList2) + this.j;
                                                int size2 = arrayList.size() - 1;
                                                if (iA5 > size2) {
                                                    iA5 = size2;
                                                }
                                                this.j = iA5;
                                                this.k = 0;
                                            } else if (cCharAt == 'F') {
                                                int iA6 = this.j - a(arrayList2);
                                                if (iA6 < 0) {
                                                    iA6 = 0;
                                                }
                                                this.j = iA6;
                                                this.k = 0;
                                            } else if (cCharAt == 's') {
                                                this.l = this.j;
                                                this.m = this.k;
                                            } else if (cCharAt == 'u') {
                                                this.j = AbstractC9316yf3.i(this.l, 0, arrayList.size() - 1);
                                                this.k = this.m;
                                            } else if (cCharAt == 'J') {
                                                Integer num8 = (Integer) AbstractC6552oM.L(0, arrayList2);
                                                int iIntValue5 = num8 != null ? num8.intValue() : 0;
                                                if (iIntValue5 == 0) {
                                                    c(0);
                                                    while (true) {
                                                        i4 = 1;
                                                        if (arrayList.size() - 1 > this.j) {
                                                            NK.k(arrayList, 1);
                                                        }
                                                    }
                                                } else if (iIntValue5 == 2 || iIntValue5 == 3) {
                                                    if ((!arrayList.isEmpty()) && ((C6440nw2) AbstractC6552oM.R(arrayList)).b.length() == 0) {
                                                        NK.k(arrayList, 1);
                                                    }
                                                    for (boolean z2 = true; arrayList.isEmpty() ^ z2; z2 = true) {
                                                        e((C6440nw2) arrayList.remove(0));
                                                    }
                                                    arrayList.add(new C6440nw2(this.q));
                                                    this.j = 0;
                                                    this.k = 0;
                                                }
                                            }
                                        }
                                    }
                                    i4 = 1;
                                }
                            }
                        }
                        this.r = i4;
                        i3 = i4;
                        i2 = 3;
                        i = 4;
                    } else {
                        if (sb.length() < 64) {
                            sb.append(cCharAt);
                        }
                        i = i6;
                        i2 = i7;
                        i3 = i8;
                        c = '\\';
                    }
                }
                i9 += i3;
                i6 = i;
                i8 = i3;
                c2 = c;
                i7 = i2;
            } else {
                c = c2;
                i = i6;
                i2 = i7;
                if (cCharAt == '\r') {
                    this.k = 0;
                } else if (cCharAt != 27) {
                    switch (cCharAt) {
                        case '\b':
                            int i16 = this.k;
                            if (i16 > 0) {
                                this.k = i16 - 1;
                            }
                            break;
                        case '\t':
                            int i17 = ((this.k / 8) + 1) * 8;
                            while (this.k < i17) {
                                g(' ');
                            }
                            break;
                        case '\n':
                            f();
                            break;
                        default:
                            if (cCharAt >= ' ' && cCharAt != 127) {
                                g(cCharAt);
                            }
                            break;
                    }
                } else {
                    this.r = 2;
                    sb.setLength(0);
                }
                i3 = 1;
                i9 += i3;
                i6 = i;
                i8 = i3;
                c2 = c;
                i7 = i2;
            }
            i3 = 1;
            i9 += i3;
            i6 = i;
            i8 = i3;
            c2 = c;
            i7 = i2;
        }
    }

    public final void e(C6440nw2 c6440nw2) {
        this.f.add(h(c6440nw2, this.o, 0));
        this.g++;
        int size = this.f.size();
        ArrayList arrayList = this.e;
        if (size >= 256) {
            arrayList.add(this.f);
            this.f = new ArrayList(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
        }
        while (this.i.size() + this.g > this.a && (!arrayList.isEmpty())) {
            List list = (List) arrayList.remove(0);
            this.g -= list.size();
            this.h = list.size() + this.h;
        }
    }

    public final void f() {
        this.p = this.q;
        this.k = 0;
        int i = this.j;
        ArrayList arrayList = this.i;
        if (i < arrayList.size() - 1) {
            this.j++;
            return;
        }
        arrayList.add(new C6440nw2(this.q));
        this.j = arrayList.size() - 1;
        while (arrayList.size() > this.c) {
            e((C6440nw2) arrayList.remove(0));
            this.j--;
            int i2 = this.l - 1;
            if (i2 < 0) {
                i2 = 0;
            }
            this.l = i2;
        }
    }

    public final void g(char c) {
        StringBuilder sb;
        int i;
        ArrayList arrayList;
        C6440nw2 c6440nw2B = b();
        this.p = this.q;
        if (this.k >= this.b) {
            c6440nw2B.d = true;
            return;
        }
        while (true) {
            sb = c6440nw2B.b;
            int length = sb.length();
            i = this.k;
            arrayList = c6440nw2B.c;
            if (length >= i) {
                break;
            }
            sb.append(' ');
            arrayList.add(t);
        }
        if (i < sb.length()) {
            sb.setCharAt(this.k, c);
            arrayList.set(this.k, this.n);
        } else {
            sb.append(c);
            arrayList.add(this.n);
        }
        this.k++;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:? A[LOOP:5: B:78:0x0169->B:130:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x013b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0151  */
    /* JADX WARN: Code duplicated, block: B:77:0x0165  */
    /* JADX WARN: Code duplicated, block: B:80:0x016f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0188  */
    /* JADX WARN: Code duplicated, block: B:86:0x0191  */
    /* JADX WARN: Code duplicated, block: B:88:0x0199  */
    /* JADX WARN: Code duplicated, block: B:91:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c3  */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x016f, please report this as an issue */
    public final C6708ow2 i(long j) {
        int length;
        int iK;
        String string;
        String strJ0;
        String strB;
        List listD0;
        Iterator it;
        int i = -1;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
        arrayList2.addAll(arrayList);
        if (!this.f.isEmpty()) {
            arrayList2.add(new ArrayList(this.f));
        }
        C5597kn c5597kn = new C5597kn();
        c5597kn.a = this.o.a;
        ArrayList arrayList3 = this.i;
        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
        int i2 = 0;
        for (Object obj : arrayList3) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            C6440nw2 c6440nw2 = (C6440nw2) obj;
            if (i2 != this.j || j - this.p >= this.d) {
                length = 0;
            } else {
                String string2 = c6440nw2.b.toString();
                if (string2.length() == 0) {
                    length = 0;
                } else {
                    int length2 = string2.length();
                    while (length2 > 0) {
                        List list = C5663l22.a;
                        char cCharAt = string2.charAt(length2 - 1);
                        if (!Character.isLetterOrDigit(cCharAt) && !AbstractC5868ln2.y("_-./+=~:@", cCharAt)) {
                            break;
                        }
                        length2 += i;
                    }
                    String strSubstring = string2.substring(length2);
                    if (strSubstring.length() == 0) {
                        length = 0;
                    } else {
                        String strSubstring2 = string2.substring(0, length2);
                        List list2 = C5663l22.a;
                        int i4 = 2;
                        if (strSubstring.length() < 2) {
                            length = 0;
                        } else {
                            int length3 = strSubstring.length() + i;
                            char c = ':';
                            if (length3 < 0) {
                                length3 = -1;
                                break;
                            }
                            while (true) {
                                int i5 = length3 - 1;
                                char cCharAt2 = strSubstring.charAt(length3);
                                if (cCharAt2 == '=' || cCharAt2 == c || cCharAt2 == '@') {
                                    break;
                                }
                                if (i5 < 0) {
                                    length3 = -1;
                                    break;
                                }
                                length3 = i5;
                                c = ':';
                            }
                            ArrayList arrayListA = AbstractC0450Ei.A(new String[]{strSubstring, length3 >= 0 ? strSubstring.substring(length3 + 1) : null});
                            if (arrayListA.isEmpty()) {
                                iK = AbstractC5868ln2.K(strSubstring, '=', 0, false, 6);
                                if (iK > 0 || !C5663l22.c(strSubstring.substring(0, iK))) {
                                    string = AbstractC5868ln2.u0(strSubstring2).toString();
                                    strJ0 = AbstractC5868ln2.j0(string, ' ', string);
                                    if (AbstractC8011tn2.u(strJ0, "--", false)) {
                                        listD0 = AbstractC5868ln2.d0("token|password|passwd|pass|api-key|apikey|api_key|secret|auth-token|access-token|key", new char[]{'|'}, 0, 6);
                                        if (!listD0.isEmpty()) {
                                            it = listD0.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    if (strJ0.equalsIgnoreCase("--" + ((String) it.next()))) {
                                                    }
                                                } else if (!strJ0.equalsIgnoreCase("bearer")) {
                                                    if (AbstractC8011tn2.l(string, "=", false)) {
                                                        strB = AbstractC5868ln2.B(1, string);
                                                        if (!C5663l22.c(AbstractC5868ln2.j0(strB, ' ', strB))) {
                                                            if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                                            }
                                                            length = 0;
                                                        }
                                                    } else {
                                                        if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                                        }
                                                        length = 0;
                                                    }
                                                }
                                            }
                                        } else if (!strJ0.equalsIgnoreCase("bearer")) {
                                            if (AbstractC8011tn2.l(string, "=", false)) {
                                                strB = AbstractC5868ln2.B(1, string);
                                                if (!C5663l22.c(AbstractC5868ln2.j0(strB, ' ', strB))) {
                                                    if (AbstractC5868ln2.x(strSubstring, "://", false) || !AbstractC5868ln2.y(AbstractC5868ln2.i0(strSubstring, "://", strSubstring), ':')) {
                                                        length = 0;
                                                    }
                                                }
                                            } else {
                                                if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                                }
                                                length = 0;
                                            }
                                        }
                                    } else if (!strJ0.equalsIgnoreCase("bearer")) {
                                        if (AbstractC8011tn2.l(string, "=", false)) {
                                            strB = AbstractC5868ln2.B(1, string);
                                            if (!C5663l22.c(AbstractC5868ln2.j0(strB, ' ', strB))) {
                                                if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                                }
                                                length = 0;
                                            }
                                        } else {
                                            if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                            }
                                            length = 0;
                                        }
                                    }
                                }
                                length = strSubstring.length();
                            } else {
                                Iterator it2 = arrayListA.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        String str = (String) it2.next();
                                        if (str.length() >= i4) {
                                            ArrayList arrayList5 = C5663l22.o;
                                            if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
                                                Iterator it3 = arrayList5.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        String str2 = (String) it3.next();
                                                        if (AbstractC8011tn2.u(str, str2, false) || AbstractC8011tn2.u(str2, str, false)) {
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                        }
                                        i4 = 2;
                                    } else {
                                        iK = AbstractC5868ln2.K(strSubstring, '=', 0, false, 6);
                                        if (iK > 0) {
                                            string = AbstractC5868ln2.u0(strSubstring2).toString();
                                            strJ0 = AbstractC5868ln2.j0(string, ' ', string);
                                            if (AbstractC8011tn2.u(strJ0, "--", false)) {
                                                listD0 = AbstractC5868ln2.d0("token|password|passwd|pass|api-key|apikey|api_key|secret|auth-token|access-token|key", new char[]{'|'}, 0, 6);
                                                if (!listD0.isEmpty()) {
                                                    it = listD0.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            if (strJ0.equalsIgnoreCase("--" + ((String) it.next()))) {
                                                            }
                                                        } else if (!strJ0.equalsIgnoreCase("bearer")) {
                                                            if (AbstractC8011tn2.l(string, "=", false)) {
                                                                strB = AbstractC5868ln2.B(1, string);
                                                                if (!C5663l22.c(AbstractC5868ln2.j0(strB, ' ', strB))) {
                                                                    if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                                                    }
                                                                    length = 0;
                                                                }
                                                            } else {
                                                                if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                                                }
                                                                length = 0;
                                                            }
                                                        }
                                                    }
                                                } else if (!strJ0.equalsIgnoreCase("bearer")) {
                                                    if (AbstractC8011tn2.l(string, "=", false)) {
                                                        strB = AbstractC5868ln2.B(1, string);
                                                        if (!C5663l22.c(AbstractC5868ln2.j0(strB, ' ', strB))) {
                                                            if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                                            }
                                                            length = 0;
                                                        }
                                                    } else {
                                                        if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                                        }
                                                        length = 0;
                                                    }
                                                }
                                            } else if (!strJ0.equalsIgnoreCase("bearer")) {
                                                if (AbstractC8011tn2.l(string, "=", false)) {
                                                    strB = AbstractC5868ln2.B(1, string);
                                                    if (!C5663l22.c(AbstractC5868ln2.j0(strB, ' ', strB))) {
                                                        if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                                        }
                                                        length = 0;
                                                    }
                                                } else {
                                                    if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                                    }
                                                    length = 0;
                                                }
                                            }
                                        } else {
                                            string = AbstractC5868ln2.u0(strSubstring2).toString();
                                            strJ0 = AbstractC5868ln2.j0(string, ' ', string);
                                            if (AbstractC8011tn2.u(strJ0, "--", false)) {
                                                listD0 = AbstractC5868ln2.d0("token|password|passwd|pass|api-key|apikey|api_key|secret|auth-token|access-token|key", new char[]{'|'}, 0, 6);
                                                if (!listD0.isEmpty()) {
                                                    it = listD0.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            if (strJ0.equalsIgnoreCase("--" + ((String) it.next()))) {
                                                            }
                                                        } else if (!strJ0.equalsIgnoreCase("bearer")) {
                                                            if (AbstractC8011tn2.l(string, "=", false)) {
                                                                strB = AbstractC5868ln2.B(1, string);
                                                                if (!C5663l22.c(AbstractC5868ln2.j0(strB, ' ', strB))) {
                                                                    if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                                                    }
                                                                    length = 0;
                                                                }
                                                            } else {
                                                                if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                                                }
                                                                length = 0;
                                                            }
                                                        }
                                                    }
                                                } else if (!strJ0.equalsIgnoreCase("bearer")) {
                                                    if (AbstractC8011tn2.l(string, "=", false)) {
                                                        strB = AbstractC5868ln2.B(1, string);
                                                        if (!C5663l22.c(AbstractC5868ln2.j0(strB, ' ', strB))) {
                                                            if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                                            }
                                                            length = 0;
                                                        }
                                                    } else {
                                                        if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                                        }
                                                        length = 0;
                                                    }
                                                }
                                            } else if (!strJ0.equalsIgnoreCase("bearer")) {
                                                if (AbstractC8011tn2.l(string, "=", false)) {
                                                    strB = AbstractC5868ln2.B(1, string);
                                                    if (!C5663l22.c(AbstractC5868ln2.j0(strB, ' ', strB))) {
                                                        if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                                        }
                                                        length = 0;
                                                    }
                                                } else {
                                                    if (AbstractC5868ln2.x(strSubstring, "://", false)) {
                                                    }
                                                    length = 0;
                                                }
                                            }
                                        }
                                    }
                                    length = strSubstring.length();
                                }
                            }
                        }
                    }
                }
            }
            arrayList4.add(h(c6440nw2, c5597kn, length));
            i2 = i3;
            i = -1;
        }
        int i6 = this.g;
        int i7 = this.j;
        int size = arrayList4.size() - 1;
        int i8 = size >= 0 ? size : 0;
        if (i7 <= i8) {
            i8 = i7;
        }
        return new C6708ow2(arrayList2, i6, arrayList4, i8, this.h);
    }
}
