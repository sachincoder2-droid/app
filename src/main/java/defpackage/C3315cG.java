package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: cG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3315cG {
    public final String a;
    public final GW1 b;
    public final String c;
    public final int d;
    public final C8201uW1 e;
    public final C8201uW1 f;
    public final int[] g;
    public final int h;
    public final boolean i;
    public final List j;
    public final List k;
    public final boolean l;
    public final int m;
    public final boolean n;
    public final C3048bG o;
    public final boolean p;
    public final long q;
    public final int r;
    public final boolean s;
    public final boolean t;
    public final String u;
    public final boolean v;

    public C3315cG(String str, GW1 gw1, String str2, int i, C8201uW1 c8201uW1, C8201uW1 c8201uW2, int[] iArr, int i2, boolean z, ArrayList arrayList, List list, boolean z2, int i3, boolean z3, C3048bG c3048bG, boolean z4, long j, int i4, boolean z5, boolean z6, String str3, boolean z7) {
        this.a = str;
        this.b = gw1;
        this.c = str2;
        this.d = i;
        this.e = c8201uW1;
        this.f = c8201uW2;
        this.g = iArr;
        this.h = i2;
        this.i = z;
        this.j = arrayList;
        this.k = list;
        this.l = z2;
        this.m = i3;
        this.n = z3;
        this.o = c3048bG;
        this.p = z4;
        this.q = j;
        this.r = i4;
        this.s = z5;
        this.t = z6;
        this.u = str3;
        this.v = z7;
    }

    public final boolean a() {
        return this.b == GW1.PLAYING;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3315cG) {
            C3315cG c3315cG = (C3315cG) obj;
            if (AbstractC2894ag3.b(c3315cG.a, this.a) && c3315cG.b == this.b && c3315cG.j.size() == this.j.size() && AbstractC2894ag3.b(c3315cG.o, this.o) && c3315cG.p == this.p && c3315cG.r == this.r && c3315cG.s == this.s && c3315cG.t == this.t && AbstractC2894ag3.b(c3315cG.u, this.u) && AbstractC2894ag3.b(c3315cG.c, this.c) && c3315cG.q == this.q && c3315cG.l == this.l && AbstractC2894ag3.b(c3315cG.f, this.f) && AbstractC2894ag3.b(c3315cG.e, this.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.j.size() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        String string = Arrays.toString(this.g);
        StringBuilder sb = new StringBuilder("ChessRoomView(roomId=");
        sb.append(this.a);
        sb.append(", status=");
        sb.append(this.b);
        sb.append(", mySeat=");
        sb.append(this.c);
        sb.append(", myColour=");
        sb.append(this.d);
        sb.append(", me=");
        sb.append(this.e);
        sb.append(", opponent=");
        sb.append(this.f);
        sb.append(", board=");
        sb.append(string);
        sb.append(", sideToMove=");
        sb.append(this.h);
        sb.append(", inCheck=");
        sb.append(this.i);
        sb.append(", moves=");
        sb.append(this.j);
        sb.append(", legal=");
        sb.append(this.k);
        sb.append(", myTurn=");
        sb.append(this.l);
        sb.append(", rules=");
        sb.append(AbstractC1258Mc0.q(this.m));
        sb.append(", historyOk=");
        sb.append(this.n);
        sb.append(", result=");
        sb.append(this.o);
        sb.append(", opponentAway=");
        sb.append(this.p);
        sb.append(", claimableAtMs=");
        sb.append(this.q);
        sb.append(", drawOffer=");
        int i = this.r;
        if (i == 1) {
            str = "NONE";
        } else if (i != 2) {
            str = i != 3 ? "null" : "THEIRS";
        } else {
            str = "MINE";
        }
        sb.append(str);
        sb.append(", rematchMine=");
        sb.append(this.s);
        sb.append(", rematchTheirs=");
        sb.append(this.t);
        sb.append(", nextRoom=");
        sb.append(this.u);
        sb.append(", rated=");
        return PU1.e(sb, this.v, ")");
    }
}
