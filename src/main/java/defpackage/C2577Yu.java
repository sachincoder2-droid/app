package defpackage;

/* JADX INFO: renamed from: Yu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2577Yu {
    public final FA2 a;

    public C2577Yu(FA2 fa2) {
        this.a = fa2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2577Yu)) {
            return false;
        }
        FA2 fa2 = this.a;
        C2577Yu c2577Yu = (C2577Yu) obj;
        if (!AbstractC2894ag3.b(fa2.a, c2577Yu.a.a)) {
            return false;
        }
        if (!fa2.b.d(c2577Yu.a.b)) {
            return false;
        }
        if (!AbstractC2894ag3.b(fa2.c, c2577Yu.a.c)) {
            return false;
        }
        FA2 fa3 = c2577Yu.a;
        if (fa2.d != fa3.d) {
            return false;
        }
        if (fa2.e != fa3.e) {
            return false;
        }
        if (!Ma3.m(fa2.f, fa3.f)) {
            return false;
        }
        if (!AbstractC2894ag3.b(fa2.g, c2577Yu.a.g)) {
            return false;
        }
        FA2 fa4 = c2577Yu.a;
        if (fa2.h != fa4.h) {
            return false;
        }
        if (fa2.i != fa4.i) {
            return false;
        }
        long j = fa2.j;
        return C5772lS.i(j) == C5772lS.i(c2577Yu.a.j) && C5772lS.h(j) == C5772lS.h(c2577Yu.a.j);
    }

    public final int hashCode() {
        FA2 fa2 = this.a;
        int iHashCode = fa2.a.hashCode() * 31;
        ZA2 za2 = fa2.b;
        C7192qj2 c7192qj2 = za2.a;
        c7192qj2.getClass();
        C3566dB2[] c3566dB2Arr = C3298cB2.b;
        int iHashCode2 = Long.hashCode(c7192qj2.b) * 31;
        C1794Rg0 c1794Rg0 = c7192qj2.c;
        int i = (iHashCode2 + (c1794Rg0 != null ? c1794Rg0.O : 0)) * 31;
        C1378Ng0 c1378Ng0 = c7192qj2.d;
        int iHashCode3 = (i + (c1378Ng0 != null ? Integer.hashCode(c1378Ng0.a) : 0)) * 31;
        C1482Og0 c1482Og0 = c7192qj2.e;
        int iHashCode4 = (iHashCode3 + (c1482Og0 != null ? Integer.hashCode(c1482Og0.a) : 0)) * 31;
        AbstractC7442rg0 abstractC7442rg0 = c7192qj2.f;
        int iHashCode5 = (iHashCode4 + (abstractC7442rg0 != null ? abstractC7442rg0.hashCode() : 0)) * 31;
        String str = c7192qj2.g;
        int iB = PU1.b(c7192qj2.h, (iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31);
        C5873lp c5873lp = c7192qj2.i;
        int iHashCode6 = (iB + (c5873lp != null ? Float.hashCode(c5873lp.a) : 0)) * 31;
        C7846tA2 c7846tA2 = c7192qj2.j;
        int iHashCode7 = (iHashCode6 + (c7846tA2 != null ? c7846tA2.hashCode() : 0)) * 31;
        C9516zQ0 c9516zQ0 = c7192qj2.k;
        int iHashCode8 = (iHashCode7 + (c9516zQ0 != null ? c9516zQ0.O.hashCode() : 0)) * 31;
        int i2 = C8427vM.i;
        int iB2 = PU1.b(c7192qj2.l, iHashCode8, 31);
        C6794pF1 c6794pF1 = c7192qj2.o;
        int iHashCode9 = (za2.b.hashCode() + ((iB2 + (c6794pF1 != null ? c6794pF1.hashCode() : 0)) * 31)) * 31;
        C8669wF1 c8669wF1 = za2.c;
        int iHashCode10 = (fa2.i.hashCode() + ((fa2.h.hashCode() + ((fa2.g.hashCode() + AbstractC0707Gu0.q(fa2.f, AbstractC7055qD2.i((AbstractC9355yo2.e(fa2.c, (iHashCode9 + (c8669wF1 != null ? c8669wF1.hashCode() : 0) + iHashCode) * 31, 31) + fa2.d) * 31, 31, fa2.e), 31)) * 31)) * 31)) * 31;
        long j = fa2.j;
        return Integer.hashCode(C5772lS.h(j)) + ((Integer.hashCode(C5772lS.i(j)) + iHashCode10) * 31);
    }
}
