package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: g9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4357g9 {
    public final String a;
    public final EnumC5159j9 b;
    public final String c;
    public final String d;
    public final String e;
    public final List f;
    public final List g;
    public final String h;
    public final long i;
    public final Long j;

    public C4357g9(String str, EnumC5159j9 enumC5159j9, String str2, String str3, String str4, List list, List list2, String str5, long j, Long l) {
        this.a = str;
        this.b = enumC5159j9;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = list;
        this.g = list2;
        this.h = str5;
        this.i = j;
        this.j = l;
    }

    public static C4357g9 a(C4357g9 c4357g9, String str, ArrayList arrayList, ArrayList arrayList2, String str2, Long l, int i) {
        return new C4357g9(c4357g9.a, c4357g9.b, c4357g9.c, c4357g9.d, (i & 16) != 0 ? c4357g9.e : str, (i & 32) != 0 ? c4357g9.f : arrayList, (i & 64) != 0 ? c4357g9.g : arrayList2, (i & 128) != 0 ? c4357g9.h : str2, c4357g9.i, (i & 512) != 0 ? c4357g9.j : l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4357g9)) {
            return false;
        }
        C4357g9 c4357g9 = (C4357g9) obj;
        return AbstractC2894ag3.b(this.a, c4357g9.a) && this.b == c4357g9.b && AbstractC2894ag3.b(this.c, c4357g9.c) && AbstractC2894ag3.b(this.d, c4357g9.d) && AbstractC2894ag3.b(this.e, c4357g9.e) && AbstractC2894ag3.b(this.f, c4357g9.f) && AbstractC2894ag3.b(this.g, c4357g9.g) && AbstractC2894ag3.b(this.h, c4357g9.h) && this.i == c4357g9.i && AbstractC2894ag3.b(this.j, c4357g9.j);
    }

    public final int hashCode() {
        int iB = PU1.b(this.i, AbstractC9355yo2.d(AbstractC9355yo2.e(this.g, AbstractC9355yo2.e(this.f, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31), this.d, 31), this.e, 31), 31), 31), this.h, 31), 31);
        Long l = this.j;
        return iB + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Analysis(id=" + this.a + ", kind=" + this.b + ", symbol=" + this.c + ", title=" + this.d + ", status=" + this.e + ", angles=" + this.f + ", findings=" + this.g + ", report=" + this.h + ", startedAt=" + this.i + ", endedAt=" + this.j + ")";
    }
}
