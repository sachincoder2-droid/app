package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: zJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9488zJ0 {
    public List a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final Object g;
    public final Object h;
    public final Object i;

    public C9488zJ0(C5201jJ0 c5201jJ0) {
        this.g = c5201jJ0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C8684wJ0(0, 0));
        this.h = arrayList;
        this.e = -1;
        this.i = new ArrayList();
        this.a = Q50.O;
    }

    public static C9488zJ0 a(C9488zJ0 c9488zJ0, int i, Z70 z70, LT1 lt1, int i2) {
        if ((i2 & 1) != 0) {
            i = c9488zJ0.b;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            z70 = (Z70) c9488zJ0.h;
        }
        Z70 z71 = z70;
        if ((i2 & 4) != 0) {
            lt1 = (LT1) c9488zJ0.i;
        }
        int i4 = c9488zJ0.c;
        int i5 = c9488zJ0.d;
        int i6 = c9488zJ0.e;
        return new C9488zJ0((C4420gO1) c9488zJ0.g, c9488zJ0.a, i3, z71, lt1, i4, i5, i6);
    }

    public int b() {
        return ((int) Math.sqrt((((double) e()) * 1.0d) / ((double) this.f))) + 1;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    public C9220yJ0 c(int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        List list;
        if (!((C5201jJ0) this.g).c) {
            int i5 = this.f;
            int i6 = i * i5;
            int iE = e() - i6;
            if (i5 > iE) {
                i5 = iE;
            }
            if (i5 < 0) {
                i5 = 0;
            }
            if (i5 == this.a.size()) {
                list = this.a;
            } else {
                ArrayList arrayList = new ArrayList(i5);
                for (int i7 = 0; i7 < i5; i7++) {
                    arrayList.add(new C2338Wm0(AbstractC3702dh3.a(1)));
                }
                this.a = arrayList;
                list = arrayList;
            }
            return new C9220yJ0(i6, list);
        }
        int iB = i / b();
        ArrayList arrayList2 = (ArrayList) this.h;
        int iMin = Math.min(iB, arrayList2.size() - 1);
        int iB2 = b() * iMin;
        int iIntValue = ((C8684wJ0) arrayList2.get(iMin)).a;
        int iG = ((C8684wJ0) arrayList2.get(iMin)).b;
        int i8 = this.b;
        ArrayList arrayList3 = (ArrayList) this.i;
        if (iB2 <= i8 && i8 <= i) {
            iIntValue = this.c;
            iG = this.d;
            iB2 = i8;
        } else if (iMin == this.e && (i2 = i - iB2) < arrayList3.size()) {
            iIntValue = ((Number) arrayList3.get(i2)).intValue();
            iB2 = i;
            iG = 0;
        }
        if (iB2 % b() == 0) {
            int i9 = i - iB2;
            z = 2 <= i9 && i9 < b();
        }
        if (z) {
            this.e = iMin;
            arrayList3.clear();
        }
        if (iB2 > i) {
            throw new IllegalStateException("currentLine > lineIndex".toString());
        }
        while (iB2 < i && iIntValue < e()) {
            if (z) {
                arrayList3.add(Integer.valueOf(iIntValue));
            }
            int i10 = 0;
            while (i10 < this.f && iIntValue < e()) {
                if (iG == 0) {
                    i4 = iG;
                    iG = g(iIntValue);
                } else {
                    i4 = 0;
                }
                i10 += iG;
                if (i10 > this.f) {
                    break;
                }
                iIntValue++;
                iG = i4;
            }
            iB2++;
            if (iB2 % b() == 0 && iIntValue < e()) {
                if (arrayList2.size() != iB2 / b()) {
                    throw new IllegalStateException("invalid starting point".toString());
                }
                arrayList2.add(new C8684wJ0(iIntValue, iG));
            }
        }
        this.b = i;
        this.c = iIntValue;
        this.d = iG;
        ArrayList arrayList4 = new ArrayList();
        int i11 = 0;
        int i12 = iIntValue;
        while (i11 < this.f && i12 < e()) {
            if (iG == 0) {
                int i13 = iG;
                iG = g(i12);
                i3 = i13;
            } else {
                i3 = 0;
            }
            i11 += iG;
            if (i11 > this.f) {
                break;
            }
            i12++;
            arrayList4.add(new C2338Wm0(AbstractC3702dh3.a(iG)));
            iG = i3;
        }
        return new C9220yJ0(iIntValue, arrayList4);
    }

    public int d(int i) {
        int i2;
        if (e() <= 0) {
            return 0;
        }
        if (i >= e()) {
            throw new IllegalArgumentException("ItemIndex > total count".toString());
        }
        if (!((C5201jJ0) this.g).c) {
            return i / this.f;
        }
        ArrayList arrayList = (ArrayList) this.h;
        int size = arrayList.size();
        AbstractC6820pM.n(arrayList.size(), 0, size);
        int i3 = size - 1;
        int i4 = 0;
        while (true) {
            if (i4 > i3) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + i3) >>> 1;
            int i5 = ((C8684wJ0) arrayList.get(i2)).a - i;
            if (i5 >= 0) {
                if (i5 <= 0) {
                    break;
                }
                i3 = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 < 0) {
            i2 = (-i2) - 2;
        }
        int iB = b() * i2;
        int i6 = ((C8684wJ0) arrayList.get(i2)).a;
        if (i6 > i) {
            throw new IllegalArgumentException("currentItemIndex > itemIndex".toString());
        }
        int i7 = 0;
        while (i6 < i) {
            int i8 = i6 + 1;
            int iG = g(i6);
            i7 += iG;
            int i9 = this.f;
            if (i7 >= i9) {
                if (i7 == i9) {
                    iB++;
                    i7 = 0;
                } else {
                    iB++;
                    i7 = iG;
                }
            }
            if (iB % b() == 0 && iB / b() >= arrayList.size()) {
                arrayList.add(new C8684wJ0(i8 - (i7 > 0 ? 1 : 0), 0));
            }
            i6 = i8;
        }
        return g(i) + i7 > this.f ? iB + 1 : iB;
    }

    public int e() {
        return ((C5201jJ0) this.g).b.P;
    }

    public GU1 f(LT1 lt1) {
        List list = this.a;
        int size = list.size();
        int i = this.b;
        if (i >= size) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f++;
        Z70 z70 = (Z70) this.h;
        if (z70 != null) {
            C5354jt0 c5354jt0 = lt1.a;
            C5354jt0 c5354jt1 = ((C3015b80) z70.f).b.i;
            if (c5354jt0.e != c5354jt1.e || !AbstractC2894ag3.b(c5354jt0.d, c5354jt1.d)) {
                throw new IllegalStateException(("network interceptor " + list.get(i - 1) + " must retain the same host and port").toString());
            }
            if (this.f != 1) {
                throw new IllegalStateException(("network interceptor " + list.get(i - 1) + " must call proceed() exactly once").toString());
            }
        }
        int i2 = i + 1;
        C9488zJ0 c9488zJ0A = a(this, i2, null, lt1, 58);
        InterfaceC5977mC0 interfaceC5977mC0 = (InterfaceC5977mC0) list.get(i);
        GU1 gu1A = interfaceC5977mC0.a(c9488zJ0A);
        if (gu1A == null) {
            throw new NullPointerException("interceptor " + interfaceC5977mC0 + " returned null");
        }
        if (z70 != null && i2 < list.size() && c9488zJ0A.f != 1) {
            throw new IllegalStateException(("network interceptor " + interfaceC5977mC0 + " must call proceed() exactly once").toString());
        }
        if (gu1A.U != null) {
            return gu1A;
        }
        throw new IllegalStateException(("interceptor " + interfaceC5977mC0 + " returned a response with no body").toString());
    }

    public int g(int i) {
        C8952xJ0 c8952xJ0 = C8952xJ0.a;
        C9192yC0 c9192yC0I = ((C5201jJ0) this.g).b.i(i);
        return (int) ((C2338Wm0) ((C4667hJ0) c9192yC0I.c).b.j(c8952xJ0, Integer.valueOf(i - c9192yC0I.a))).a;
    }

    public C9488zJ0(C4420gO1 c4420gO1, List list, int i, Z70 z70, LT1 lt1, int i2, int i3, int i4) {
        this.g = c4420gO1;
        this.a = list;
        this.b = i;
        this.h = z70;
        this.i = lt1;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }
}
