package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: eC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3834eC {
    public final String a;
    public final GW1 b;
    public final Integer c;
    public final C8201uW1 d;
    public final C8201uW1 e;
    public final C8387vC f;
    public final List g;
    public final boolean h;
    public final boolean i;
    public final C3567dC j;
    public final boolean k;
    public final long l;
    public final boolean m;
    public final boolean n;
    public final String o;
    public final boolean p;
    public final int q;

    public C3834eC(String str, GW1 gw1, Integer num, C8201uW1 c8201uW1, C8201uW1 c8201uW2, C8387vC c8387vC, ArrayList arrayList, boolean z, boolean z2, C3567dC c3567dC, boolean z3, long j, boolean z4, boolean z5, String str2, boolean z6, int i) {
        this.a = str;
        this.b = gw1;
        this.c = num;
        this.d = c8201uW1;
        this.e = c8201uW2;
        this.f = c8387vC;
        this.g = arrayList;
        this.h = z;
        this.i = z2;
        this.j = c3567dC;
        this.k = z3;
        this.l = j;
        this.m = z4;
        this.n = z5;
        this.o = str2;
        this.p = z6;
        this.q = i;
    }

    public final boolean a() {
        return this.b == GW1.PLAYING;
    }

    public final int b() {
        Integer num = this.c;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3834eC)) {
            return false;
        }
        C3834eC c3834eC = (C3834eC) obj;
        return AbstractC2894ag3.b(this.a, c3834eC.a) && this.b == c3834eC.b && AbstractC2894ag3.b(this.c, c3834eC.c) && AbstractC2894ag3.b(this.d, c3834eC.d) && AbstractC2894ag3.b(this.e, c3834eC.e) && AbstractC2894ag3.b(this.f, c3834eC.f) && AbstractC2894ag3.b(this.g, c3834eC.g) && this.h == c3834eC.h && this.i == c3834eC.i && AbstractC2894ag3.b(this.j, c3834eC.j) && this.k == c3834eC.k && this.l == c3834eC.l && this.m == c3834eC.m && this.n == c3834eC.n && AbstractC2894ag3.b(this.o, c3834eC.o) && this.p == c3834eC.p && this.q == c3834eC.q;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Integer num = this.c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        C8201uW1 c8201uW1 = this.d;
        int iHashCode3 = (iHashCode2 + (c8201uW1 == null ? 0 : c8201uW1.hashCode())) * 31;
        C8201uW1 c8201uW2 = this.e;
        int i = AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC9355yo2.e(this.g, (this.f.hashCode() + ((iHashCode3 + (c8201uW2 == null ? 0 : c8201uW2.hashCode())) * 31)) * 31, 31), 31, this.h), 31, this.i);
        C3567dC c3567dC = this.j;
        int i2 = AbstractC7055qD2.i(AbstractC7055qD2.i(PU1.b(this.l, AbstractC7055qD2.i((i + (c3567dC == null ? 0 : c3567dC.hashCode())) * 31, 31, this.k), 31), 31, this.m), 31, this.n);
        String str = this.o;
        int i3 = AbstractC7055qD2.i((i2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.p);
        int i4 = this.q;
        return i3 + (i4 != 0 ? AbstractC0094Ax.C(i4) : 0);
    }

    public final String toString() {
        return "CarromRoomView(roomId=" + this.a + ", status=" + this.b + ", mySeat=" + this.c + ", me=" + this.d + ", opponent=" + this.e + ", state=" + this.f + ", shots=" + this.g + ", myTurn=" + this.h + ", historyOk=" + this.i + ", result=" + this.j + ", opponentAway=" + this.k + ", claimableAtMs=" + this.l + ", rematchMine=" + this.m + ", rematchTheirs=" + this.n + ", nextRoom=" + this.o + ", rated=" + this.p + ", physics=" + AbstractC1329Mu.t(this.q) + ")";
    }
}
