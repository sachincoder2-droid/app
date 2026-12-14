package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: oQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6568oQ {
    public final C7639sQ a;
    public C7855tD b;
    public boolean c;
    public int f;
    public int g;
    public int l;
    public final C0251Ck0 d = new C0251Ck0(2, false);
    public boolean e = true;
    public final C3571dD h = new C3571dD(1);
    public int i = -1;
    public int j = -1;
    public int k = -1;

    public C6568oQ(C7639sQ c7639sQ, C7855tD c7855tD) {
        this.a = c7639sQ;
        this.b = c7855tD;
    }

    public final void a(ArrayList arrayList, C3033bC0 c3033bC0) {
        C7855tD c7855tD = this.b;
        c7855tD.getClass();
        if (!arrayList.isEmpty()) {
            C8038tu1 c8038tu1 = C8038tu1.c;
            C2475Xu1 c2475Xu1 = c7855tD.a;
            c2475Xu1.D(c8038tu1);
            I83.g(c2475Xu1, 1, arrayList);
            I83.g(c2475Xu1, 0, c3033bC0);
            int i = c2475Xu1.g;
            int i2 = c8038tu1.a;
            int iX = C2475Xu1.x(c2475Xu1, i2);
            int i3 = c8038tu1.b;
            if (i == iX && c2475Xu1.h == C2475Xu1.x(c2475Xu1, i3)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i4 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                if (((1 << i5) & c2475Xu1.g) != 0) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c8038tu1.b(i5));
                    i4++;
                }
            }
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                if (((1 << i7) & c2475Xu1.h) != 0) {
                    if (i4 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(c8038tu1.c(i7));
                    i6++;
                }
            }
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(c8038tu1);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i4);
            sb3.append(" int arguments (");
            NK.i(i6, string, ") and ", " object arguments (", sb3);
            NK.j(sb3, string2, ").");
            throw null;
        }
    }

    public final void b(AbstractC3175bj1 abstractC3175bj1, AbstractC8175uQ abstractC8175uQ, AbstractC3442cj1 abstractC3442cj1, AbstractC3442cj1 abstractC3442cj2) {
        C7855tD c7855tD = this.b;
        c7855tD.getClass();
        C8306uu1 c8306uu1 = C8306uu1.c;
        C2475Xu1 c2475Xu1 = c7855tD.a;
        c2475Xu1.D(c8306uu1);
        I83.g(c2475Xu1, 0, abstractC3175bj1);
        I83.g(c2475Xu1, 1, abstractC8175uQ);
        I83.g(c2475Xu1, 3, abstractC3442cj2);
        I83.g(c2475Xu1, 2, abstractC3442cj1);
        int i = c2475Xu1.g;
        int i2 = c8306uu1.a;
        int iX = C2475Xu1.x(c2475Xu1, i2);
        int i3 = c8306uu1.b;
        if (i == iX && c2475Xu1.h == C2475Xu1.x(c2475Xu1, i3)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            if (((1 << i5) & c2475Xu1.g) != 0) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(c8306uu1.b(i5));
                i4++;
            }
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            if (((1 << i7) & c2475Xu1.h) != 0) {
                if (i4 > 0) {
                    sb2.append(", ");
                }
                sb2.append(c8306uu1.c(i7));
                i6++;
            }
        }
        String string2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(c8306uu1);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i4);
        sb3.append(" int arguments (");
        NK.i(i6, string, ") and ", " object arguments (", sb3);
        NK.j(sb3, string2, ").");
        throw null;
    }

    public final void c(C3033bC0 c3033bC0, C5695l9 c5695l9) {
        f();
        C7855tD c7855tD = this.b;
        c7855tD.getClass();
        C8842wu1 c8842wu1 = C8842wu1.c;
        C2475Xu1 c2475Xu1 = c7855tD.a;
        c2475Xu1.D(c8842wu1);
        I83.g(c2475Xu1, 0, c3033bC0);
        I83.g(c2475Xu1, 1, c5695l9);
        int i = c2475Xu1.g;
        int i2 = c8842wu1.a;
        int iX = C2475Xu1.x(c2475Xu1, i2);
        int i3 = c8842wu1.b;
        if (i == iX && c2475Xu1.h == C2475Xu1.x(c2475Xu1, i3)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            if (((1 << i5) & c2475Xu1.g) != 0) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(c8842wu1.b(i5));
                i4++;
            }
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            if (((1 << i7) & c2475Xu1.h) != 0) {
                if (i4 > 0) {
                    sb2.append(", ");
                }
                sb2.append(c8842wu1.c(i7));
                i6++;
            }
        }
        String string2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(c8842wu1);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i4);
        sb3.append(" int arguments (");
        NK.i(i6, string, ") and ", " object arguments (", sb3);
        NK.j(sb3, string2, ").");
        throw null;
    }

    public final void d(C7855tD c7855tD, C3033bC0 c3033bC0) {
        C7855tD c7855tD2 = this.b;
        c7855tD2.getClass();
        if (c7855tD.a.B()) {
            C7770su1 c7770su1 = C7770su1.c;
            C2475Xu1 c2475Xu1 = c7855tD2.a;
            c2475Xu1.D(c7770su1);
            I83.g(c2475Xu1, 0, c7855tD);
            I83.g(c2475Xu1, 1, c3033bC0);
            int i = c2475Xu1.g;
            int i2 = c7770su1.a;
            int iX = C2475Xu1.x(c2475Xu1, i2);
            int i3 = c7770su1.b;
            if (i == iX && c2475Xu1.h == C2475Xu1.x(c2475Xu1, i3)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i4 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                if (((1 << i5) & c2475Xu1.g) != 0) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c7770su1.b(i5));
                    i4++;
                }
            }
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                if (((1 << i7) & c2475Xu1.h) != 0) {
                    if (i4 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(c7770su1.c(i7));
                    i6++;
                }
            }
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(c7770su1);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i4);
            sb3.append(" int arguments (");
            NK.i(i6, string, ") and ", " object arguments (", sb3);
            NK.j(sb3, string2, ").");
            throw null;
        }
    }

    public final void e() {
        g();
        C3571dD c3571dD = this.h;
        if (!c3571dD.a.isEmpty()) {
            NK.k(c3571dD.a, 1);
        } else {
            this.g++;
        }
    }

    public final void f() {
        int i = this.g;
        int i2 = 0;
        int i3 = 1;
        if (i > 0) {
            C7855tD c7855tD = this.b;
            c7855tD.getClass();
            C2163Uu1 c2163Uu1 = C2163Uu1.c;
            C2475Xu1 c2475Xu1 = c7855tD.a;
            c2475Xu1.D(c2163Uu1);
            I83.f(c2475Xu1, 0, i);
            int i4 = c2475Xu1.g;
            int i5 = c2163Uu1.a;
            int iX = C2475Xu1.x(c2475Xu1, i5);
            int i6 = c2163Uu1.b;
            if (i4 != iX || c2475Xu1.h != C2475Xu1.x(c2475Xu1, i6)) {
                StringBuilder sb = new StringBuilder();
                int i7 = 0;
                while (i7 < i5) {
                    if (((i3 << i7) & c2475Xu1.g) != 0) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(c2163Uu1.b(i7));
                        i2++;
                    }
                    i7++;
                    i3 = 1;
                }
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                int i8 = 0;
                int i9 = 0;
                while (i8 < i6) {
                    int i10 = i6;
                    if (((1 << i8) & c2475Xu1.h) != 0) {
                        if (i2 > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(c2163Uu1.c(i8));
                        i9++;
                    }
                    i8++;
                    i6 = i10;
                }
                String string2 = sb2.toString();
                StringBuilder sb3 = new StringBuilder("Error while pushing ");
                sb3.append(c2163Uu1);
                sb3.append(". Not all arguments were provided. Missing ");
                sb3.append(i2);
                sb3.append(" int arguments (");
                NK.i(i9, string, ") and ", " object arguments (", sb3);
                NK.j(sb3, string2, ").");
                throw null;
            }
            this.g = 0;
        }
        C3571dD c3571dD = this.h;
        if (!c3571dD.a.isEmpty()) {
            C7855tD c7855tD2 = this.b;
            ArrayList arrayList = c3571dD.a;
            int size = arrayList.size();
            Object[] objArr = new Object[size];
            for (int i11 = 0; i11 < size; i11++) {
                objArr[i11] = arrayList.get(i11);
            }
            c7855tD2.getClass();
            if (!(size == 0)) {
                C9110xu1 c9110xu1 = C9110xu1.c;
                C2475Xu1 c2475Xu2 = c7855tD2.a;
                c2475Xu2.D(c9110xu1);
                I83.g(c2475Xu2, 0, objArr);
                int i12 = c2475Xu2.g;
                int i13 = c9110xu1.a;
                int iX2 = C2475Xu1.x(c2475Xu2, i13);
                int i14 = c9110xu1.b;
                if (i12 != iX2 || c2475Xu2.h != C2475Xu1.x(c2475Xu2, i14)) {
                    StringBuilder sb4 = new StringBuilder();
                    int i15 = 0;
                    for (int i16 = 0; i16 < i13; i16++) {
                        if (((1 << i16) & c2475Xu2.g) != 0) {
                            if (i15 > 0) {
                                sb4.append(", ");
                            }
                            sb4.append(c9110xu1.b(i16));
                            i15++;
                        }
                    }
                    String string3 = sb4.toString();
                    StringBuilder sb5 = new StringBuilder();
                    int i17 = 0;
                    for (int i18 = 0; i18 < i14; i18++) {
                        if (((1 << i18) & c2475Xu2.h) != 0) {
                            if (i15 > 0) {
                                sb5.append(", ");
                            }
                            sb5.append(c9110xu1.c(i18));
                            i17++;
                        }
                    }
                    String string4 = sb5.toString();
                    StringBuilder sb6 = new StringBuilder("Error while pushing ");
                    sb6.append(c9110xu1);
                    sb6.append(". Not all arguments were provided. Missing ");
                    sb6.append(i15);
                    sb6.append(" int arguments (");
                    NK.i(i17, string3, ") and ", " object arguments (", sb6);
                    NK.j(sb6, string4, ").");
                    throw null;
                }
            }
            arrayList.clear();
        }
    }

    public final void g() {
        int i = this.l;
        if (i > 0) {
            int i2 = this.i;
            int i3 = 1;
            if (i2 >= 0) {
                f();
                C7855tD c7855tD = this.b;
                c7855tD.getClass();
                C1124Ku1 c1124Ku1 = C1124Ku1.c;
                C2475Xu1 c2475Xu1 = c7855tD.a;
                c2475Xu1.D(c1124Ku1);
                I83.f(c2475Xu1, 0, i2);
                I83.f(c2475Xu1, 1, i);
                int i4 = c2475Xu1.g;
                int i5 = c1124Ku1.a;
                int iX = C2475Xu1.x(c2475Xu1, i5);
                int i6 = c1124Ku1.b;
                if (i4 != iX || c2475Xu1.h != C2475Xu1.x(c2475Xu1, i6)) {
                    StringBuilder sb = new StringBuilder();
                    int i7 = 0;
                    int i8 = 0;
                    while (i7 < i5) {
                        if (((i3 << i7) & c2475Xu1.g) != 0) {
                            if (i8 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c1124Ku1.b(i7));
                            i8++;
                        }
                        i7++;
                        i3 = 1;
                    }
                    String string = sb.toString();
                    StringBuilder sb2 = new StringBuilder();
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < i6) {
                        int i11 = i6;
                        if (((1 << i9) & c2475Xu1.h) != 0) {
                            if (i8 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(c1124Ku1.c(i9));
                            i10++;
                        }
                        i9++;
                        i6 = i11;
                    }
                    String string2 = sb2.toString();
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(c1124Ku1);
                    sb3.append(". Not all arguments were provided. Missing ");
                    sb3.append(i8);
                    sb3.append(" int arguments (");
                    NK.i(i10, string, ") and ", " object arguments (", sb3);
                    NK.j(sb3, string2, ").");
                    throw null;
                }
                this.i = -1;
            } else {
                int i12 = this.k;
                int i13 = this.j;
                f();
                C7855tD c7855tD2 = this.b;
                c7855tD2.getClass();
                C0812Hu1 c0812Hu1 = C0812Hu1.c;
                C2475Xu1 c2475Xu2 = c7855tD2.a;
                c2475Xu2.D(c0812Hu1);
                I83.f(c2475Xu2, 1, i12);
                I83.f(c2475Xu2, 0, i13);
                I83.f(c2475Xu2, 2, i);
                int i14 = c2475Xu2.g;
                int i15 = c0812Hu1.a;
                int iX2 = C2475Xu1.x(c2475Xu2, i15);
                int i16 = c0812Hu1.b;
                if (i14 != iX2 || c2475Xu2.h != C2475Xu1.x(c2475Xu2, i16)) {
                    StringBuilder sb4 = new StringBuilder();
                    int i17 = 0;
                    for (int i18 = 0; i18 < i15; i18++) {
                        if (((1 << i18) & c2475Xu2.g) != 0) {
                            if (i17 > 0) {
                                sb4.append(", ");
                            }
                            sb4.append(c0812Hu1.b(i18));
                            i17++;
                        }
                    }
                    String string3 = sb4.toString();
                    StringBuilder sb5 = new StringBuilder();
                    int i19 = 0;
                    for (int i20 = 0; i20 < i16; i20++) {
                        if (((1 << i20) & c2475Xu2.h) != 0) {
                            if (i17 > 0) {
                                sb5.append(", ");
                            }
                            sb5.append(c0812Hu1.c(i20));
                            i19++;
                        }
                    }
                    String string4 = sb5.toString();
                    StringBuilder sb6 = new StringBuilder("Error while pushing ");
                    sb6.append(c0812Hu1);
                    sb6.append(". Not all arguments were provided. Missing ");
                    sb6.append(i17);
                    sb6.append(" int arguments (");
                    NK.i(i19, string3, ") and ", " object arguments (", sb6);
                    NK.j(sb6, string4, ").");
                    throw null;
                }
                this.j = -1;
                this.k = -1;
            }
            this.l = 0;
        }
    }

    public final void h(boolean z) {
        C7639sQ c7639sQ = this.a;
        int i = z ? c7639sQ.F.i : c7639sQ.F.g;
        int i2 = i - this.f;
        if (!(i2 >= 0)) {
            AbstractC5255jW2.c("Tried to seek backward");
            throw null;
        }
        if (i2 > 0) {
            C7855tD c7855tD = this.b;
            c7855tD.getClass();
            C7235qu1 c7235qu1 = C7235qu1.c;
            C2475Xu1 c2475Xu1 = c7855tD.a;
            c2475Xu1.D(c7235qu1);
            I83.f(c2475Xu1, 0, i2);
            int i3 = c2475Xu1.g;
            int i4 = c7235qu1.a;
            int iX = C2475Xu1.x(c2475Xu1, i4);
            int i5 = c7235qu1.b;
            if (i3 == iX && c2475Xu1.h == C2475Xu1.x(c2475Xu1, i5)) {
                this.f = i;
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                if (((1 << i7) & c2475Xu1.g) != 0) {
                    if (i6 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c7235qu1.b(i7));
                    i6++;
                }
            }
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                if (((1 << i9) & c2475Xu1.h) != 0) {
                    if (i6 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(c7235qu1.c(i9));
                    i8++;
                }
            }
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(c7235qu1);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i6);
            sb3.append(" int arguments (");
            NK.i(i8, string, ") and ", " object arguments (", sb3);
            NK.j(sb3, string2, ").");
            throw null;
        }
    }

    public final void i(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                AbstractC5255jW2.c("Invalid remove index " + i);
                throw null;
            }
            if (this.i == i) {
                this.l += i2;
                return;
            }
            g();
            this.i = i;
            this.l = i2;
        }
    }
}
