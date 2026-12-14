package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PX1 {
    public final String a;
    public final List b;
    public final int c;
    public final int d;
    public final int e;
    public final long f;
    public final int g;

    public PX1(String str, List list, int i, int i2, int i3, long j, int i4) {
        this.a = str;
        this.b = list;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = j;
        this.g = i4;
    }

    public static PX1 a(PX1 px1, ArrayList arrayList, int i, int i2, int i3) {
        String str = px1.a;
        List list = arrayList;
        if ((i3 & 2) != 0) {
            list = px1.b;
        }
        List list2 = list;
        int i4 = px1.c;
        if ((i3 & 8) != 0) {
            i = px1.d;
        }
        int i5 = i;
        int i6 = px1.e;
        long j = px1.f;
        if ((i3 & 64) != 0) {
            i2 = px1.g;
        }
        px1.getClass();
        return new PX1(str, list2, i4, i5, i6, j, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PX1)) {
            return false;
        }
        PX1 px1 = (PX1) obj;
        return AbstractC2894ag3.b(this.a, px1.a) && AbstractC2894ag3.b(this.b, px1.b) && this.c == px1.c && this.d == px1.d && this.e == px1.e && this.f == px1.f && this.g == px1.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + PU1.b(this.f, AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedGame(startFen=");
        sb.append(this.a);
        sb.append(", moves=");
        sb.append(this.b);
        sb.append(", userColour=");
        sb.append(this.c);
        sb.append(", herElo=");
        sb.append(this.d);
        sb.append(", resignedBy=");
        sb.append(this.e);
        sb.append(", startedAt=");
        sb.append(this.f);
        sb.append(", sinceComment=");
        return AbstractC3708dj.l(sb, this.g, ")");
    }
}
