package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: qj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7192qj2 {
    public final InterfaceC7578sA2 a;
    public final long b;
    public final C1794Rg0 c;
    public final C1378Ng0 d;
    public final C1482Og0 e;
    public final AbstractC7442rg0 f;
    public final String g;
    public final long h;
    public final C5873lp i;
    public final C7846tA2 j;
    public final C9516zQ0 k;
    public final long l;
    public final C0521Ez2 m;
    public final B92 n;
    public final C6794pF1 o;
    public final AbstractC3525d30 p;

    public C7192qj2(long j, long j2, C1794Rg0 c1794Rg0, C1378Ng0 c1378Ng0, C1482Og0 c1482Og0, AbstractC7442rg0 abstractC7442rg0, String str, long j3, C5873lp c5873lp, C7846tA2 c7846tA2, C9516zQ0 c9516zQ0, long j4, C0521Ez2 c0521Ez2, B92 b92, C6794pF1 c6794pF1, AbstractC3525d30 abstractC3525d30) {
        this(j != 16 ? new IM(j) : C7310rA2.a, j2, c1794Rg0, c1378Ng0, c1482Og0, abstractC7442rg0, str, j3, c5873lp, c7846tA2, c9516zQ0, j4, c0521Ez2, b92, c6794pF1, abstractC3525d30);
    }

    public final boolean a(C7192qj2 c7192qj2) {
        if (this == c7192qj2) {
            return true;
        }
        return C3298cB2.a(this.b, c7192qj2.b) && AbstractC2894ag3.b(this.c, c7192qj2.c) && AbstractC2894ag3.b(this.d, c7192qj2.d) && AbstractC2894ag3.b(this.e, c7192qj2.e) && AbstractC2894ag3.b(this.f, c7192qj2.f) && AbstractC2894ag3.b(this.g, c7192qj2.g) && C3298cB2.a(this.h, c7192qj2.h) && AbstractC2894ag3.b(this.i, c7192qj2.i) && AbstractC2894ag3.b(this.j, c7192qj2.j) && AbstractC2894ag3.b(this.k, c7192qj2.k) && C8427vM.c(this.l, c7192qj2.l) && AbstractC2894ag3.b(this.o, c7192qj2.o);
    }

    public final boolean b(C7192qj2 c7192qj2) {
        return AbstractC2894ag3.b(this.a, c7192qj2.a) && AbstractC2894ag3.b(this.m, c7192qj2.m) && AbstractC2894ag3.b(this.n, c7192qj2.n) && AbstractC2894ag3.b(this.p, c7192qj2.p);
    }

    public final C7192qj2 c(C7192qj2 c7192qj2) {
        if (c7192qj2 == null) {
            return this;
        }
        InterfaceC7578sA2 interfaceC7578sA2 = c7192qj2.a;
        return AbstractC7459rj2.a(this, interfaceC7578sA2.a(), interfaceC7578sA2.b(), interfaceC7578sA2.c(), c7192qj2.b, c7192qj2.c, c7192qj2.d, c7192qj2.e, c7192qj2.f, c7192qj2.g, c7192qj2.h, c7192qj2.i, c7192qj2.j, c7192qj2.k, c7192qj2.l, c7192qj2.m, c7192qj2.n, c7192qj2.o, c7192qj2.p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7192qj2)) {
            return false;
        }
        C7192qj2 c7192qj2 = (C7192qj2) obj;
        return a(c7192qj2) && b(c7192qj2);
    }

    public final int hashCode() {
        InterfaceC7578sA2 interfaceC7578sA2 = this.a;
        long jA = interfaceC7578sA2.a();
        int i = C8427vM.i;
        int iHashCode = Long.hashCode(jA) * 31;
        AbstractC8032tt abstractC8032ttB = interfaceC7578sA2.b();
        int iHashCode2 = (Float.hashCode(interfaceC7578sA2.c()) + ((iHashCode + (abstractC8032ttB != null ? abstractC8032ttB.hashCode() : 0)) * 31)) * 31;
        C3566dB2[] c3566dB2Arr = C3298cB2.b;
        int iB = PU1.b(this.b, iHashCode2, 31);
        C1794Rg0 c1794Rg0 = this.c;
        int i2 = (iB + (c1794Rg0 != null ? c1794Rg0.O : 0)) * 31;
        C1378Ng0 c1378Ng0 = this.d;
        int iHashCode3 = (i2 + (c1378Ng0 != null ? Integer.hashCode(c1378Ng0.a) : 0)) * 31;
        C1482Og0 c1482Og0 = this.e;
        int iHashCode4 = (iHashCode3 + (c1482Og0 != null ? Integer.hashCode(c1482Og0.a) : 0)) * 31;
        AbstractC7442rg0 abstractC7442rg0 = this.f;
        int iHashCode5 = (iHashCode4 + (abstractC7442rg0 != null ? abstractC7442rg0.hashCode() : 0)) * 31;
        String str = this.g;
        int iB2 = PU1.b(this.h, (iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31);
        C5873lp c5873lp = this.i;
        int iHashCode6 = (iB2 + (c5873lp != null ? Float.hashCode(c5873lp.a) : 0)) * 31;
        C7846tA2 c7846tA2 = this.j;
        int iHashCode7 = (iHashCode6 + (c7846tA2 != null ? c7846tA2.hashCode() : 0)) * 31;
        C9516zQ0 c9516zQ0 = this.k;
        int iB3 = PU1.b(this.l, (iHashCode7 + (c9516zQ0 != null ? c9516zQ0.O.hashCode() : 0)) * 31, 31);
        C0521Ez2 c0521Ez2 = this.m;
        int i3 = (iB3 + (c0521Ez2 != null ? c0521Ez2.a : 0)) * 31;
        B92 b92 = this.n;
        int iHashCode8 = (i3 + (b92 != null ? b92.hashCode() : 0)) * 31;
        C6794pF1 c6794pF1 = this.o;
        int iHashCode9 = (iHashCode8 + (c6794pF1 != null ? c6794pF1.hashCode() : 0)) * 31;
        AbstractC3525d30 abstractC3525d30 = this.p;
        return iHashCode9 + (abstractC3525d30 != null ? abstractC3525d30.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        InterfaceC7578sA2 interfaceC7578sA2 = this.a;
        sb.append((Object) C8427vM.i(interfaceC7578sA2.a()));
        sb.append(", brush=");
        sb.append(interfaceC7578sA2.b());
        sb.append(", alpha=");
        sb.append(interfaceC7578sA2.c());
        sb.append(", fontSize=");
        sb.append((Object) C3298cB2.d(this.b));
        sb.append(", fontWeight=");
        sb.append(this.c);
        sb.append(", fontStyle=");
        sb.append(this.d);
        sb.append(", fontSynthesis=");
        sb.append(this.e);
        sb.append(", fontFamily=");
        sb.append(this.f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.g);
        sb.append(", letterSpacing=");
        sb.append((Object) C3298cB2.d(this.h));
        sb.append(", baselineShift=");
        sb.append(this.i);
        sb.append(", textGeometricTransform=");
        sb.append(this.j);
        sb.append(", localeList=");
        sb.append(this.k);
        sb.append(", background=");
        AbstractC2951au1.h(this.l, ", textDecoration=", sb);
        sb.append(this.m);
        sb.append(", shadow=");
        sb.append(this.n);
        sb.append(", platformStyle=");
        sb.append(this.o);
        sb.append(", drawStyle=");
        sb.append(this.p);
        sb.append(')');
        return sb.toString();
    }

    public C7192qj2(InterfaceC7578sA2 interfaceC7578sA2, long j, C1794Rg0 c1794Rg0, C1378Ng0 c1378Ng0, C1482Og0 c1482Og0, AbstractC7442rg0 abstractC7442rg0, String str, long j2, C5873lp c5873lp, C7846tA2 c7846tA2, C9516zQ0 c9516zQ0, long j3, C0521Ez2 c0521Ez2, B92 b92, C6794pF1 c6794pF1, AbstractC3525d30 abstractC3525d30) {
        this.a = interfaceC7578sA2;
        this.b = j;
        this.c = c1794Rg0;
        this.d = c1378Ng0;
        this.e = c1482Og0;
        this.f = abstractC7442rg0;
        this.g = str;
        this.h = j2;
        this.i = c5873lp;
        this.j = c7846tA2;
        this.k = c9516zQ0;
        this.l = j3;
        this.m = c0521Ez2;
        this.n = b92;
        this.o = c6794pF1;
        this.p = abstractC3525d30;
    }

    public C7192qj2(long j, long j2, C1794Rg0 c1794Rg0, C1378Ng0 c1378Ng0, C1482Og0 c1482Og0, AbstractC7442rg0 abstractC7442rg0, String str, long j3, C5873lp c5873lp, C7846tA2 c7846tA2, C9516zQ0 c9516zQ0, long j4, C0521Ez2 c0521Ez2, B92 b92, int i) {
        this((i & 1) != 0 ? C8427vM.h : j, (i & 2) != 0 ? C3298cB2.c : j2, (i & 4) != 0 ? null : c1794Rg0, (i & 8) != 0 ? null : c1378Ng0, (i & 16) != 0 ? null : c1482Og0, (i & 32) != 0 ? null : abstractC7442rg0, (i & 64) != 0 ? null : str, (i & 128) != 0 ? C3298cB2.c : j3, (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? null : c5873lp, (i & 512) != 0 ? null : c7846tA2, (i & 1024) != 0 ? null : c9516zQ0, (i & 2048) != 0 ? C8427vM.h : j4, (i & 4096) != 0 ? null : c0521Ez2, (i & 8192) != 0 ? null : b92, (C6794pF1) null, (AbstractC3525d30) null);
    }
}
