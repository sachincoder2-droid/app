package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: ag2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2893ag2 {
    public final String a;
    public final GW1 b;
    public final int c;
    public final Integer d;
    public final List e;
    public final C4499gg2 f;
    public final List g;
    public final List h;
    public final boolean i;
    public final boolean j;
    public final C2624Zf2 k;
    public final Set l;
    public final long m;
    public final boolean n;
    public final boolean o;
    public final String p;
    public final boolean q;
    public final Set r;
    public final int s;
    public final Set t;

    public C2893ag2(String str, GW1 gw1, int i, Integer num, ArrayList arrayList, C4499gg2 c4499gg2, ArrayList arrayList2, ArrayList arrayList3, boolean z, boolean z2, C2624Zf2 c2624Zf2, Set set, long j, boolean z3, boolean z4, String str2, boolean z5, Set set2, int i2, Set set3) {
        this.a = str;
        this.b = gw1;
        this.c = i;
        this.d = num;
        this.e = arrayList;
        this.f = c4499gg2;
        this.g = arrayList2;
        this.h = arrayList3;
        this.i = z;
        this.j = z2;
        this.k = c2624Zf2;
        this.l = set;
        this.m = j;
        this.n = z3;
        this.o = z4;
        this.p = str2;
        this.q = z5;
        this.r = set2;
        this.s = i2;
        this.t = set3;
    }

    public final boolean a() {
        Integer num = this.d;
        return num != null && this.r.contains(num);
    }

    public final boolean b() {
        return this.b == GW1.PLAYING;
    }

    public final String c(int i) {
        String str = (String) AbstractC6552oM.L(i, this.e);
        return str == null ? "" : str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2893ag2)) {
            return false;
        }
        C2893ag2 c2893ag2 = (C2893ag2) obj;
        return AbstractC2894ag3.b(this.a, c2893ag2.a) && this.b == c2893ag2.b && this.c == c2893ag2.c && AbstractC2894ag3.b(this.d, c2893ag2.d) && AbstractC2894ag3.b(this.e, c2893ag2.e) && AbstractC2894ag3.b(this.f, c2893ag2.f) && AbstractC2894ag3.b(this.g, c2893ag2.g) && AbstractC2894ag3.b(this.h, c2893ag2.h) && this.i == c2893ag2.i && this.j == c2893ag2.j && AbstractC2894ag3.b(this.k, c2893ag2.k) && AbstractC2894ag3.b(this.l, c2893ag2.l) && this.m == c2893ag2.m && this.n == c2893ag2.n && this.o == c2893ag2.o && AbstractC2894ag3.b(this.p, c2893ag2.p) && this.q == c2893ag2.q && AbstractC2894ag3.b(this.r, c2893ag2.r) && this.s == c2893ag2.s && AbstractC2894ag3.b(this.t, c2893ag2.t);
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
        Integer num = this.d;
        int i = AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC9355yo2.e(this.h, AbstractC9355yo2.e(this.g, (this.f.hashCode() + AbstractC9355yo2.e(this.e, (iQ + (num == null ? 0 : num.hashCode())) * 31, 31)) * 31, 31), 31), 31, this.i), 31, this.j);
        C2624Zf2 c2624Zf2 = this.k;
        int i2 = AbstractC7055qD2.i(AbstractC7055qD2.i(PU1.b(this.m, (this.l.hashCode() + ((i + (c2624Zf2 == null ? 0 : c2624Zf2.hashCode())) * 31)) * 31, 31), 31, this.n), 31, this.o);
        String str = this.p;
        return this.t.hashCode() + AbstractC0707Gu0.q(this.s, (this.r.hashCode() + AbstractC7055qD2.i((i2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.q)) * 31, 31);
    }

    public final String toString() {
        return "SnakesRoomView(roomId=" + this.a + ", status=" + this.b + ", players=" + this.c + ", mySeat=" + this.d + ", names=" + this.e + ", state=" + this.f + ", steps=" + this.g + ", byMaya=" + this.h + ", myTurn=" + this.i + ", historyOk=" + this.j + ", result=" + this.k + ", awaySeats=" + this.l + ", claimableAtMs=" + this.m + ", rematchMine=" + this.n + ", rematchTheirs=" + this.o + ", nextRoom=" + this.p + ", rated=" + this.q + ", left=" + this.r + ", pendingMine=" + this.s + ", rematchSeats=" + this.t + ")";
    }
}
