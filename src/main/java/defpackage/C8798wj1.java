package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: wj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8798wj1 implements InterfaceC5400k32 {
    public final C1911Sj1 a;
    public final List b;
    public final int c;
    public final int d;
    public final boolean e;
    public final R22 f;

    public C8798wj1(C1911Sj1 c1911Sj1, ArrayList arrayList, int i, int i2, boolean z, R22 r22) {
        this.a = c1911Sj1;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = r22;
        if (arrayList.size() > 1) {
            return;
        }
        throw new IllegalStateException(("MultiSelectionLayout requires an infoList size greater than 1, was " + arrayList.size() + '.').toString());
    }

    public static void n(C2015Tj1 c2015Tj1, R22 r22, N22 n22, int i, int i2) {
        R22 r23;
        if (r22.c) {
            r23 = new R22(n22.a(i2), n22.a(i), i2 > i);
        } else {
            r23 = new R22(n22.a(i), n22.a(i2), i > i2);
        }
        if (i > i2) {
            throw new IllegalStateException(("minOffset should be less than or equal to maxOffset: " + r23).toString());
        }
        long j = n22.a;
        int iC = c2015Tj1.c(j);
        Object[] objArr = c2015Tj1.c;
        Object obj = objArr[iC];
        c2015Tj1.b[iC] = j;
        objArr[iC] = r23;
    }

    @Override // defpackage.InterfaceC5400k32
    public final boolean a() {
        return this.e;
    }

    @Override // defpackage.InterfaceC5400k32
    public final N22 b() {
        return this.e ? e() : j();
    }

    @Override // defpackage.InterfaceC5400k32
    public final R22 c() {
        return this.f;
    }

    @Override // defpackage.InterfaceC5400k32
    public final N22 d() {
        return k() == 1 ? j() : e();
    }

    @Override // defpackage.InterfaceC5400k32
    public final N22 e() {
        return (N22) this.b.get(p(this.c, true));
    }

    @Override // defpackage.InterfaceC5400k32
    public final int f() {
        return this.c;
    }

    @Override // defpackage.InterfaceC5400k32
    public final boolean g(InterfaceC5400k32 interfaceC5400k32) {
        if (this.f != null && interfaceC5400k32 != null && (interfaceC5400k32 instanceof C8798wj1)) {
            C8798wj1 c8798wj1 = (C8798wj1) interfaceC5400k32;
            if (this.e == c8798wj1.e && this.c == c8798wj1.c && this.d == c8798wj1.d) {
                List list = this.b;
                int size = list.size();
                List list2 = c8798wj1.b;
                if (size == list2.size()) {
                    int size2 = list.size();
                    for (int i = 0; i < size2; i++) {
                        N22 n22 = (N22) list.get(i);
                        N22 n23 = (N22) list2.get(i);
                        n22.getClass();
                        if (n22.a == n23.a && n22.c == n23.c && n22.d == n23.d) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // defpackage.InterfaceC5400k32
    public final C2015Tj1 h(R22 r22) {
        Q22 q22 = r22.a;
        long j = q22.c;
        Q22 q23 = r22.b;
        long j2 = q23.c;
        boolean z = r22.c;
        if (j != j2) {
            C2015Tj1 c2015Tj1 = AbstractC6305nR0.a;
            C2015Tj1 c2015Tj2 = new C2015Tj1();
            Q22 q24 = r22.a;
            n(c2015Tj2, r22, d(), (z ? q23 : q24).b, d().f.a.a.O.length());
            l(new C7081qK0(this, c2015Tj2, r22, 11));
            if (z) {
                q23 = q24;
            }
            n(c2015Tj2, r22, k() == 1 ? e() : j(), 0, q23.b);
            return c2015Tj2;
        }
        int i = q22.b;
        int i2 = q23.b;
        if ((!z || i < i2) && (z || i > i2)) {
            throw new IllegalStateException(("unexpectedly miss-crossed selection: " + r22).toString());
        }
        C2015Tj1 c2015Tj3 = AbstractC6305nR0.a;
        C2015Tj1 c2015Tj4 = new C2015Tj1();
        int iC = c2015Tj4.c(j);
        c2015Tj4.b[iC] = j;
        c2015Tj4.c[iC] = r22;
        return c2015Tj4;
    }

    @Override // defpackage.InterfaceC5400k32
    public final int i() {
        return this.d;
    }

    @Override // defpackage.InterfaceC5400k32
    public final N22 j() {
        return (N22) this.b.get(p(this.d, false));
    }

    @Override // defpackage.InterfaceC5400k32
    public final int k() {
        int i = this.c;
        int i2 = this.d;
        if (i < i2) {
            return 2;
        }
        if (i > i2) {
            return 1;
        }
        return ((N22) this.b.get(i / 2)).b();
    }

    @Override // defpackage.InterfaceC5400k32
    public final void l(InterfaceC0139Bi0 interfaceC0139Bi0) {
        int iO = o(d().a);
        int iO2 = o((k() == 1 ? e() : j()).a);
        int i = iO + 1;
        if (i >= iO2) {
            return;
        }
        while (i < iO2) {
            interfaceC0139Bi0.k(this.b.get(i));
            i++;
        }
    }

    @Override // defpackage.InterfaceC5400k32
    public final int m() {
        return this.b.size();
    }

    public final int o(long j) {
        try {
            return this.a.b(j);
        } catch (NoSuchElementException e) {
            throw new IllegalStateException(AbstractC6079mb1.d(j, "Invalid selectableId: "), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int p(int i, boolean z) {
        int iC = AbstractC0094Ax.C(k());
        boolean z2 = z;
        if (iC == 0) {
            z2 = !z ? 1 : 0;
        } else if (iC != 1) {
            if (iC != 2) {
                throw new C6288nN();
            }
        }
        return (i - (!z2)) / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MultiSelectionLayout(isStartHandle=");
        sb.append(this.e);
        sb.append(", startPosition=");
        boolean z = true;
        float f = 2;
        sb.append((this.c + 1) / f);
        sb.append(", endPosition=");
        sb.append((this.d + 1) / f);
        sb.append(", crossed=");
        sb.append(NK.p(k()));
        sb.append(", infos=");
        StringBuilder sb2 = new StringBuilder("[\n\t");
        List list = this.b;
        int size = list.size();
        int i = 0;
        while (i < size) {
            N22 n22 = (N22) list.get(i);
            if (z) {
                z = false;
            } else {
                sb2.append(",\n\t");
            }
            StringBuilder sb3 = new StringBuilder();
            i++;
            sb3.append(i);
            sb3.append(" -> ");
            sb3.append(n22);
            sb2.append(sb3.toString());
        }
        sb2.append("\n]");
        sb.append(sb2.toString());
        sb.append(')');
        return sb.toString();
    }
}
