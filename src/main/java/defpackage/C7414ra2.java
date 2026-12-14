package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ra2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7414ra2 {
    public final int a;
    public final C6879pa2 b;
    public final List c;
    public final List d;
    public final boolean e;
    public final boolean f;
    public final List g;
    public final int h;
    public final boolean i;
    public final boolean j;
    public final int k;

    public C7414ra2(int i, C6879pa2 c6879pa2, ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2, List list, int i2, boolean z3, boolean z4, int i3) {
        this.a = i;
        this.b = c6879pa2;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = z;
        this.f = z2;
        this.g = list;
        this.h = i2;
        this.i = z3;
        this.j = z4;
        this.k = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7414ra2)) {
            return false;
        }
        C7414ra2 c7414ra2 = (C7414ra2) obj;
        return this.a == c7414ra2.a && AbstractC2894ag3.b(this.b, c7414ra2.b) && AbstractC2894ag3.b(this.c, c7414ra2.c) && AbstractC2894ag3.b(this.d, c7414ra2.d) && this.e == c7414ra2.e && this.f == c7414ra2.f && AbstractC2894ag3.b(this.g, c7414ra2.g) && this.h == c7414ra2.h && this.i == c7414ra2.i && this.j == c7414ra2.j && this.k == c7414ra2.k;
    }

    public final int hashCode() {
        return Integer.hashCode(this.k) + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC0707Gu0.j(this.h, AbstractC9355yo2.e(this.g, AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC9355yo2.e(this.d, AbstractC9355yo2.e(this.c, (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31), 31), 31, this.e), 31, this.f), 31), 31), 31, this.i), 31, this.j);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ShotReport(seat=");
        sb.append(this.a);
        sb.append(", shot=");
        sb.append(this.b);
        sb.append(", own=");
        sb.append(this.c);
        sb.append(", opp=");
        sb.append(this.d);
        sb.append(", queenFell=");
        sb.append(this.e);
        sb.append(", foul=");
        sb.append(this.f);
        sb.append(", returned=");
        sb.append(this.g);
        sb.append(", queen=");
        switch (this.h) {
            case 1:
                str = "NONE";
                break;
            case 2:
                str = "PENDING";
                break;
            case 3:
                str = "COVERED";
                break;
            case 4:
                str = "BACK_TOO_EARLY";
                break;
            case 5:
                str = "BACK_NOT_COVERED";
                break;
            case 6:
                str = "BACK_FOUL";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", lastCoinBack=");
        sb.append(this.i);
        sb.append(", again=");
        sb.append(this.j);
        sb.append(", winner=");
        return AbstractC3708dj.l(sb, this.k, ")");
    }
}
