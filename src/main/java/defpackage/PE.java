package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PE {
    public final boolean a;
    public final boolean b;
    public final int[] c;
    public final int d;
    public final int e;
    public final int f;
    public final List g;
    public final int h;
    public final int i;
    public final boolean j;
    public final List k;
    public final boolean l;
    public final int m;
    public final LE n;
    public final ME o;
    public final C9471zF p;
    public final List q;
    public final AbstractC3702dh3 r;
    public final NE s;
    public final long t;
    public final long u;

    public PE(boolean z, boolean z2, int[] iArr, int i, int i2, int i3, List list, int i4, int i5, boolean z3, List list2, boolean z4, int i6, LE le, ME me, C9471zF c9471zF, List list3, AbstractC3702dh3 abstractC3702dh3, NE ne, long j, long j2) {
        this.a = z;
        this.b = z2;
        this.c = iArr;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = list;
        this.h = i4;
        this.i = i5;
        this.j = z3;
        this.k = list2;
        this.l = z4;
        this.m = i6;
        this.n = le;
        this.o = me;
        this.p = c9471zF;
        this.q = list3;
        this.r = abstractC3702dh3;
        this.s = ne;
        this.t = j;
        this.u = j2;
    }

    public static PE a(PE pe, AbstractC3702dh3 abstractC3702dh3, long j) {
        boolean z = pe.a;
        boolean z2 = pe.b;
        int[] iArr = pe.c;
        int i = pe.d;
        int i2 = pe.e;
        int i3 = pe.f;
        List list = pe.g;
        int i4 = pe.h;
        int i5 = pe.i;
        boolean z3 = pe.j;
        List list2 = pe.k;
        boolean z4 = pe.l;
        int i6 = pe.m;
        LE le = pe.n;
        ME me = pe.o;
        C9471zF c9471zF = pe.p;
        List list3 = pe.q;
        NE ne = pe.s;
        long j2 = pe.t;
        pe.getClass();
        return new PE(z, z2, iArr, i, i2, i3, list, i4, i5, z3, list2, z4, i6, le, me, c9471zF, list3, abstractC3702dh3, ne, j2, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PE)) {
            return false;
        }
        PE pe = (PE) obj;
        return this.a == pe.a && this.b == pe.b && AbstractC2894ag3.b(this.c, pe.c) && this.d == pe.d && this.e == pe.e && this.f == pe.f && AbstractC2894ag3.b(this.g, pe.g) && this.h == pe.h && this.i == pe.i && this.j == pe.j && AbstractC2894ag3.b(this.k, pe.k) && this.l == pe.l && this.m == pe.m && AbstractC2894ag3.b(this.n, pe.n) && AbstractC2894ag3.b(this.o, pe.o) && AbstractC2894ag3.b(this.p, pe.p) && AbstractC2894ag3.b(this.q, pe.q) && AbstractC2894ag3.b(this.r, pe.r) && AbstractC2894ag3.b(this.s, pe.s) && this.t == pe.t && this.u == pe.u;
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.m, AbstractC7055qD2.i(AbstractC9355yo2.e(this.k, AbstractC7055qD2.i(AbstractC0707Gu0.q(this.i, AbstractC0707Gu0.j(this.h, AbstractC9355yo2.e(this.g, AbstractC0707Gu0.q(this.f, AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, (Arrays.hashCode(this.c) + AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31, 31), 31), 31), 31), 31), 31), 31, this.j), 31), 31, this.l), 31);
        LE le = this.n;
        int iHashCode = (iQ + (le == null ? 0 : le.hashCode())) * 31;
        ME me = this.o;
        int iHashCode2 = (this.r.hashCode() + AbstractC9355yo2.e(this.q, (this.p.hashCode() + ((iHashCode + (me == null ? 0 : me.hashCode())) * 31)) * 31, 31)) * 31;
        NE ne = this.s;
        return Long.hashCode(this.u) + PU1.b(this.t, (iHashCode2 + (ne != null ? ne.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.c);
        StringBuilder sb = new StringBuilder("Snapshot(loaded=");
        sb.append(this.a);
        sb.append(", hasGame=");
        sb.append(this.b);
        sb.append(", board=");
        sb.append(string);
        sb.append(", sideToMove=");
        sb.append(this.d);
        sb.append(", userColour=");
        sb.append(this.e);
        sb.append(", herElo=");
        sb.append(this.f);
        sb.append(", moves=");
        sb.append(this.g);
        sb.append(", status=");
        sb.append(AbstractC1258Mc0.q(this.h));
        sb.append(", winner=");
        sb.append(this.i);
        sb.append(", inCheck=");
        sb.append(this.j);
        sb.append(", legal=");
        sb.append(this.k);
        sb.append(", thinking=");
        sb.append(this.l);
        sb.append(", hint=");
        sb.append(this.m);
        sb.append(", coachNote=");
        sb.append(this.n);
        sb.append(", ended=");
        sb.append(this.o);
        sb.append(", profile=");
        sb.append(this.p);
        sb.append(", history=");
        sb.append(this.q);
        sb.append(", analysis=");
        sb.append(this.r);
        sb.append(", lesson=");
        sb.append(this.s);
        sb.append(", lessonOpenedAt=");
        sb.append(this.t);
        sb.append(", version=");
        return AbstractC3708dj.i(this.u, ")", sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PE(boolean z, ME me, C9471zF c9471zF, List list, AbstractC3702dh3 abstractC3702dh3, NE ne, long j, long j2, int i) {
        boolean z2 = (i & 1) != 0 ? false : z;
        int[] iArr = new int[64];
        Q50 q50 = Q50.O;
        this(z2, false, iArr, 0, 0, 200, q50, 1, -1, false, q50, false, 0, null, (i & 16384) != 0 ? null : me, (32768 & i) != 0 ? new C9471zF() : c9471zF, (65536 & i) != 0 ? q50 : list, (131072 & i) != 0 ? JE.a : abstractC3702dh3, (262144 & i) != 0 ? null : ne, (524288 & i) != 0 ? 0L : j, (i & 1048576) != 0 ? 0L : j2);
    }
}
