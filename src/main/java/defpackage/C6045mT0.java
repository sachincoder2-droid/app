package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: mT0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6045mT0 {
    public final String a;
    public final GW1 b;
    public final String c;
    public final int d;
    public final C8201uW1 e;
    public final C8201uW1 f;
    public final List g;
    public final FT0 h;
    public final List i;
    public final boolean j;
    public final boolean k;
    public final C5777lT0 l;
    public final boolean m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final String q;
    public final boolean r;
    public final Integer s;
    public final int t;
    public final Set u;
    public final Set v;
    public final Integer w;
    public final int x;
    public final Set y;

    public C6045mT0(String str, GW1 gw1, String str2, int i, C8201uW1 c8201uW1, C8201uW1 c8201uW2, ArrayList arrayList, FT0 ft0, ArrayList arrayList2, boolean z, boolean z2, C5777lT0 c5777lT0, boolean z3, long j, boolean z4, boolean z5, String str3, boolean z6, Integer num, int i2, Set set, Set set2, Integer num2, int i3, Set set3) {
        this.a = str;
        this.b = gw1;
        this.c = str2;
        this.d = i;
        this.e = c8201uW1;
        this.f = c8201uW2;
        this.g = arrayList;
        this.h = ft0;
        this.i = arrayList2;
        this.j = z;
        this.k = z2;
        this.l = c5777lT0;
        this.m = z3;
        this.n = j;
        this.o = z4;
        this.p = z5;
        this.q = str3;
        this.r = z6;
        this.s = num;
        this.t = i2;
        this.u = set;
        this.v = set2;
        this.w = num2;
        this.x = i3;
        this.y = set3;
    }

    public final boolean a() {
        return this.h.a > 2;
    }

    public final boolean b() {
        int i = this.d;
        if (i >= 0) {
            if (this.u.contains(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean c() {
        return this.b == GW1.PLAYING;
    }

    public final YT0 d() {
        XT0 xt0;
        List list = this.g;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            C8201uW1 c8201uW1 = (C8201uW1) obj;
            if (i == this.d) {
                xt0 = new XT0(1);
            } else {
                String str = c8201uW1 != null ? c8201uW1.b : null;
                if (str == null) {
                    str = "";
                }
                xt0 = new XT0(3, str);
            }
            arrayList.add(xt0);
            i = i2;
        }
        return new YT0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6045mT0)) {
            return false;
        }
        C6045mT0 c6045mT0 = (C6045mT0) obj;
        return AbstractC2894ag3.b(this.a, c6045mT0.a) && this.b == c6045mT0.b && AbstractC2894ag3.b(this.c, c6045mT0.c) && this.d == c6045mT0.d && AbstractC2894ag3.b(this.e, c6045mT0.e) && AbstractC2894ag3.b(this.f, c6045mT0.f) && AbstractC2894ag3.b(this.g, c6045mT0.g) && AbstractC2894ag3.b(this.h, c6045mT0.h) && AbstractC2894ag3.b(this.i, c6045mT0.i) && this.j == c6045mT0.j && this.k == c6045mT0.k && AbstractC2894ag3.b(this.l, c6045mT0.l) && this.m == c6045mT0.m && this.n == c6045mT0.n && this.o == c6045mT0.o && this.p == c6045mT0.p && AbstractC2894ag3.b(this.q, c6045mT0.q) && this.r == c6045mT0.r && AbstractC2894ag3.b(this.s, c6045mT0.s) && this.t == c6045mT0.t && AbstractC2894ag3.b(this.u, c6045mT0.u) && AbstractC2894ag3.b(this.v, c6045mT0.v) && AbstractC2894ag3.b(this.w, c6045mT0.w) && this.x == c6045mT0.x && AbstractC2894ag3.b(this.y, c6045mT0.y);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        int iQ = AbstractC0707Gu0.q(this.d, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        C8201uW1 c8201uW1 = this.e;
        int iHashCode2 = (iQ + (c8201uW1 == null ? 0 : c8201uW1.hashCode())) * 31;
        C8201uW1 c8201uW2 = this.f;
        int i = AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC9355yo2.e(this.i, (this.h.hashCode() + AbstractC9355yo2.e(this.g, (iHashCode2 + (c8201uW2 == null ? 0 : c8201uW2.hashCode())) * 31, 31)) * 31, 31), 31, this.j), 31, this.k);
        C5777lT0 c5777lT0 = this.l;
        int i2 = AbstractC7055qD2.i(AbstractC7055qD2.i(PU1.b(this.n, AbstractC7055qD2.i((i + (c5777lT0 == null ? 0 : c5777lT0.hashCode())) * 31, 31, this.m), 31), 31, this.o), 31, this.p);
        String str2 = this.q;
        int i3 = AbstractC7055qD2.i((i2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.r);
        Integer num = this.s;
        int iHashCode3 = (this.v.hashCode() + ((this.u.hashCode() + AbstractC0707Gu0.q(this.t, (i3 + (num == null ? 0 : num.hashCode())) * 31, 31)) * 31)) * 31;
        Integer num2 = this.w;
        return this.y.hashCode() + AbstractC0707Gu0.q(this.x, (iHashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        return "LudoRoomView(roomId=" + this.a + ", status=" + this.b + ", mySeat=" + this.c + ", myIndex=" + this.d + ", me=" + this.e + ", opponent=" + this.f + ", bySeat=" + this.g + ", state=" + this.h + ", moves=" + this.i + ", myTurn=" + this.j + ", historyOk=" + this.k + ", result=" + this.l + ", opponentAway=" + this.m + ", claimableAtMs=" + this.n + ", rematchMine=" + this.o + ", rematchTheirs=" + this.p + ", nextRoom=" + this.q + ", rated=" + this.r + ", lastRoll=" + this.s + ", seq=" + this.t + ", left=" + this.u + ", awaySeats=" + this.v + ", winnerIndex=" + this.w + ", pendingMine=" + this.x + ", rematchSeats=" + this.y + ")";
    }
}
