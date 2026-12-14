package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class VT1 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;
    public final String f;
    public final long g;
    public final Long h;

    public VT1(String str, String str2, String str3, List list, List list2, String str4, long j, Long l) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
        this.f = str4;
        this.g = j;
        this.h = l;
    }

    public static VT1 a(VT1 vt1, String str, List list, ArrayList arrayList, String str2, Long l, int i) {
        return new VT1(vt1.a, vt1.b, (i & 4) != 0 ? vt1.c : str, (i & 8) != 0 ? vt1.d : list, (i & 16) != 0 ? vt1.e : arrayList, (i & 32) != 0 ? vt1.f : str2, vt1.g, (i & 128) != 0 ? vt1.h : l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VT1)) {
            return false;
        }
        VT1 vt1 = (VT1) obj;
        return AbstractC2894ag3.b(this.a, vt1.a) && AbstractC2894ag3.b(this.b, vt1.b) && AbstractC2894ag3.b(this.c, vt1.c) && AbstractC2894ag3.b(this.d, vt1.d) && AbstractC2894ag3.b(this.e, vt1.e) && AbstractC2894ag3.b(this.f, vt1.f) && this.g == vt1.g && AbstractC2894ag3.b(this.h, vt1.h);
    }

    public final int hashCode() {
        int iB = PU1.b(this.g, AbstractC9355yo2.d(AbstractC9355yo2.e(this.e, AbstractC9355yo2.e(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), 31), this.f, 31), 31);
        Long l = this.h;
        return iB + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Research(id=" + this.a + ", topic=" + this.b + ", status=" + this.c + ", questions=" + this.d + ", findings=" + this.e + ", report=" + this.f + ", startedAt=" + this.g + ", endedAt=" + this.h + ")";
    }
}
