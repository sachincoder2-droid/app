package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZA2 {
    public static final ZA2 d = new ZA2(0, 0, null, null, 0, null, 0, 0, null, 16777215);
    public final C7192qj2 a;
    public final C7518ry1 b;
    public final C8669wF1 c;

    public ZA2(C7192qj2 c7192qj2, C7518ry1 c7518ry1, C8669wF1 c8669wF1) {
        this.a = c7192qj2;
        this.b = c7518ry1;
        this.c = c8669wF1;
    }

    public static ZA2 a(ZA2 za2, EN0 en0, B92 b92) {
        float fC = za2.a.a.c();
        C7192qj2 c7192qj2 = za2.a;
        long j = c7192qj2.b;
        C1794Rg0 c1794Rg0 = c7192qj2.c;
        C1378Ng0 c1378Ng0 = c7192qj2.d;
        C1482Og0 c1482Og0 = c7192qj2.e;
        AbstractC7442rg0 abstractC7442rg0 = c7192qj2.f;
        String str = c7192qj2.g;
        long j2 = c7192qj2.h;
        C5873lp c5873lp = c7192qj2.i;
        C7846tA2 c7846tA2 = c7192qj2.j;
        C9516zQ0 c9516zQ0 = c7192qj2.k;
        long j3 = c7192qj2.l;
        C0521Ez2 c0521Ez2 = c7192qj2.m;
        AbstractC3525d30 abstractC3525d30 = c7192qj2.p;
        C7518ry1 c7518ry1 = za2.b;
        int i = c7518ry1.a;
        int i2 = c7518ry1.b;
        long j4 = c7518ry1.c;
        C8114uA2 c8114uA2 = c7518ry1.d;
        C8669wF1 c8669wF1 = za2.c;
        BN0 bn0 = c7518ry1.f;
        int i3 = c7518ry1.g;
        int i4 = c7518ry1.h;
        OA2 oa2 = c7518ry1.i;
        za2.getClass();
        return new ZA2(new C7192qj2(new C8568vt(en0, fC), j, c1794Rg0, c1378Ng0, c1482Og0, abstractC7442rg0, str, j2, c5873lp, c7846tA2, c9516zQ0, j3, c0521Ez2, b92, c8669wF1 != null ? c8669wF1.a : null, abstractC3525d30), new C7518ry1(i, i2, j4, c8114uA2, c8669wF1 != null ? c8669wF1.b : null, bn0, i3, i4, oa2), c8669wF1);
    }

    public static ZA2 b(ZA2 za2, long j, long j2, C1794Rg0 c1794Rg0, C1378Ng0 c1378Ng0, AbstractC7442rg0 abstractC7442rg0, String str, long j3, C8279un2 c8279un2, int i, long j4, C8669wF1 c8669wF1, BN0 bn0, int i2) {
        InterfaceC7578sA2 im;
        long jA = (i2 & 1) != 0 ? za2.a.a.a() : j;
        long j5 = (i2 & 2) != 0 ? za2.a.b : j2;
        C1794Rg0 c1794Rg1 = (i2 & 4) != 0 ? za2.a.c : c1794Rg0;
        C1378Ng0 c1378Ng1 = (i2 & 8) != 0 ? za2.a.d : c1378Ng0;
        C7192qj2 c7192qj2 = za2.a;
        C1482Og0 c1482Og0 = c7192qj2.e;
        AbstractC7442rg0 abstractC7442rg1 = (i2 & 32) != 0 ? c7192qj2.f : abstractC7442rg0;
        String str2 = (i2 & 64) != 0 ? c7192qj2.g : str;
        long j6 = (i2 & 128) != 0 ? c7192qj2.h : j3;
        C5873lp c5873lp = c7192qj2.i;
        C7846tA2 c7846tA2 = c7192qj2.j;
        C9516zQ0 c9516zQ0 = c7192qj2.k;
        String str3 = str2;
        long j7 = j6;
        long j8 = c7192qj2.l;
        C0521Ez2 c0521Ez2 = c7192qj2.m;
        B92 b92 = c7192qj2.n;
        AbstractC3525d30 abstractC3525d30 = (i2 & 16384) != 0 ? c7192qj2.p : c8279un2;
        int i3 = (32768 & i2) != 0 ? za2.b.a : i;
        C7518ry1 c7518ry1 = za2.b;
        int i4 = c7518ry1.b;
        long j9 = (i2 & 131072) != 0 ? c7518ry1.c : j4;
        C8114uA2 c8114uA2 = c7518ry1.d;
        C8669wF1 c8669wF2 = (524288 & i2) != 0 ? za2.c : c8669wF1;
        BN0 bn1 = (i2 & 1048576) != 0 ? c7518ry1.f : bn0;
        int i5 = c7518ry1.g;
        BN0 bn2 = bn1;
        int i6 = c7518ry1.h;
        OA2 oa2 = c7518ry1.i;
        if (C8427vM.c(jA, c7192qj2.a.a())) {
            im = c7192qj2.a;
        } else {
            im = jA != 16 ? new IM(jA) : C7310rA2.a;
        }
        return new ZA2(new C7192qj2(im, j5, c1794Rg1, c1378Ng1, c1482Og0, abstractC7442rg1, str3, j7, c5873lp, c7846tA2, c9516zQ0, j8, c0521Ez2, b92, c8669wF2 != null ? c8669wF2.a : null, abstractC3525d30), new C7518ry1(i3, i4, j9, c8114uA2, c8669wF2 != null ? c8669wF2.b : null, bn2, i5, i6, oa2), c8669wF2);
    }

    public static ZA2 f(ZA2 za2, long j, long j2, C1794Rg0 c1794Rg0, C1378Ng0 c1378Ng0, AbstractC7442rg0 abstractC7442rg0, long j3, C0521Ez2 c0521Ez2, int i, long j4, int i2) {
        long j5 = (i2 & 2) != 0 ? C3298cB2.c : j2;
        C1794Rg0 c1794Rg1 = (i2 & 4) != 0 ? null : c1794Rg0;
        C1378Ng0 c1378Ng1 = (i2 & 8) != 0 ? null : c1378Ng0;
        AbstractC7442rg0 abstractC7442rg1 = (i2 & 32) != 0 ? null : abstractC7442rg0;
        long j6 = (i2 & 128) != 0 ? C3298cB2.c : j3;
        long j7 = C8427vM.h;
        C0521Ez2 c0521Ez3 = (i2 & 4096) != 0 ? null : c0521Ez2;
        int i3 = (32768 & i2) != 0 ? Integer.MIN_VALUE : i;
        long j8 = (i2 & 131072) != 0 ? C3298cB2.c : j4;
        C7192qj2 c7192qj2A = AbstractC7459rj2.a(za2.a, j, null, Float.NaN, j5, c1794Rg1, c1378Ng1, null, abstractC7442rg1, null, j6, null, null, null, j7, c0521Ez3, null, null, null);
        C7518ry1 c7518ry1A = AbstractC7786sy1.a(za2.b, i3, Integer.MIN_VALUE, j8, null, null, null, 0, Integer.MIN_VALUE, null);
        return (za2.a == c7192qj2A && za2.b == c7518ry1A) ? za2 : new ZA2(c7192qj2A, c7518ry1A);
    }

    public final long c() {
        return this.a.a.a();
    }

    public final boolean d(ZA2 za2) {
        if (this != za2) {
            if (!AbstractC2894ag3.b(this.b, za2.b) || !this.a.a(za2.a)) {
                return false;
            }
        }
        return true;
    }

    public final ZA2 e(ZA2 za2) {
        return (za2 == null || za2.equals(d)) ? this : new ZA2(this.a.c(za2.a), this.b.a(za2.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZA2)) {
            return false;
        }
        ZA2 za2 = (ZA2) obj;
        return AbstractC2894ag3.b(this.a, za2.a) && AbstractC2894ag3.b(this.b, za2.b) && AbstractC2894ag3.b(this.c, za2.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        C8669wF1 c8669wF1 = this.c;
        return iHashCode + (c8669wF1 != null ? c8669wF1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) C8427vM.i(c()));
        sb.append(", brush=");
        C7192qj2 c7192qj2 = this.a;
        sb.append(c7192qj2.a.b());
        sb.append(", alpha=");
        sb.append(c7192qj2.a.c());
        sb.append(", fontSize=");
        sb.append((Object) C3298cB2.d(c7192qj2.b));
        sb.append(", fontWeight=");
        sb.append(c7192qj2.c);
        sb.append(", fontStyle=");
        sb.append(c7192qj2.d);
        sb.append(", fontSynthesis=");
        sb.append(c7192qj2.e);
        sb.append(", fontFamily=");
        sb.append(c7192qj2.f);
        sb.append(", fontFeatureSettings=");
        sb.append(c7192qj2.g);
        sb.append(", letterSpacing=");
        sb.append((Object) C3298cB2.d(c7192qj2.h));
        sb.append(", baselineShift=");
        sb.append(c7192qj2.i);
        sb.append(", textGeometricTransform=");
        sb.append(c7192qj2.j);
        sb.append(", localeList=");
        sb.append(c7192qj2.k);
        sb.append(", background=");
        AbstractC2951au1.h(c7192qj2.l, ", textDecoration=", sb);
        sb.append(c7192qj2.m);
        sb.append(", shadow=");
        sb.append(c7192qj2.n);
        sb.append(", drawStyle=");
        sb.append(c7192qj2.p);
        sb.append(", textAlign=");
        C7518ry1 c7518ry1 = this.b;
        sb.append((Object) C9131xz2.c(c7518ry1.a));
        sb.append(", textDirection=");
        sb.append((Object) C0833Hz2.b(c7518ry1.b));
        sb.append(", lineHeight=");
        sb.append((Object) C3298cB2.d(c7518ry1.c));
        sb.append(", textIndent=");
        sb.append(c7518ry1.d);
        sb.append(", platformStyle=");
        sb.append(this.c);
        sb.append(", lineHeightStyle=");
        sb.append(c7518ry1.f);
        sb.append(", lineBreak=");
        sb.append((Object) C9236yN0.a(c7518ry1.g));
        sb.append(", hyphens=");
        sb.append((Object) C1958Sv0.b(c7518ry1.h));
        sb.append(", textMotion=");
        sb.append(c7518ry1.i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ZA2(C7192qj2 c7192qj2, C7518ry1 c7518ry1) {
        C6794pF1 c6794pF1 = c7192qj2.o;
        C5454kF1 c5454kF1 = c7518ry1.e;
        this(c7192qj2, c7518ry1, (c6794pF1 == null && c5454kF1 == null) ? null : new C8669wF1(c6794pF1, c5454kF1));
    }

    public ZA2(long j, long j2, C1794Rg0 c1794Rg0, AbstractC7442rg0 abstractC7442rg0, long j3, B92 b92, int i, long j4, BN0 bn0, int i2) {
        this(new C7192qj2((i2 & 1) != 0 ? C8427vM.h : j, (i2 & 2) != 0 ? C3298cB2.c : j2, (i2 & 4) != 0 ? null : c1794Rg0, (C1378Ng0) null, (C1482Og0) null, (i2 & 32) != 0 ? null : abstractC7442rg0, (String) null, (i2 & 128) != 0 ? C3298cB2.c : j3, (C5873lp) null, (C7846tA2) null, (C9516zQ0) null, C8427vM.h, (C0521Ez2) null, (i2 & 8192) != 0 ? null : b92, (C6794pF1) null, (AbstractC3525d30) null), new C7518ry1((32768 & i2) != 0 ? Integer.MIN_VALUE : i, Integer.MIN_VALUE, (131072 & i2) != 0 ? C3298cB2.c : j4, null, null, (i2 & 1048576) != 0 ? null : bn0, 0, Integer.MIN_VALUE, null), null);
    }
}
