package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.List;

/* JADX INFO: renamed from: yA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9185yA1 {
    public final String a;
    public final String b;
    public final IA1 c;
    public final int d;
    public final List e;
    public final long f;
    public final long g;
    public final long h;
    public final String i;
    public final double j;
    public final boolean k;
    public final List l;
    public final boolean m;
    public final String n;
    public final String o;

    public C9185yA1(String str, String str2, IA1 ia1, int i, List list, long j, long j2, long j3, String str3, double d, boolean z, List list2, boolean z2, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = ia1;
        this.d = i;
        this.e = list;
        this.f = j;
        this.g = j2;
        this.h = j3;
        this.i = str3;
        this.j = d;
        this.k = z;
        this.l = list2;
        this.m = z2;
        this.n = str4;
        this.o = str5;
    }

    public static C9185yA1 a(C9185yA1 c9185yA1, String str, IA1 ia1, int i, List list, long j, long j2, String str2, double d, boolean z, List list2, boolean z2, String str3, String str4, int i2) {
        return new C9185yA1(c9185yA1.a, (i2 & 2) != 0 ? c9185yA1.b : str, (i2 & 4) != 0 ? c9185yA1.c : ia1, (i2 & 8) != 0 ? c9185yA1.d : i, (i2 & 16) != 0 ? c9185yA1.e : list, c9185yA1.f, (i2 & 64) != 0 ? c9185yA1.g : j, (i2 & 128) != 0 ? c9185yA1.h : j2, (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c9185yA1.i : str2, (i2 & 512) != 0 ? c9185yA1.j : d, (i2 & 1024) != 0 ? c9185yA1.k : z, (i2 & 2048) != 0 ? c9185yA1.l : list2, (i2 & 4096) != 0 ? c9185yA1.m : z2, (i2 & 8192) != 0 ? c9185yA1.n : str3, (i2 & 16384) != 0 ? c9185yA1.o : str4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9185yA1)) {
            return false;
        }
        C9185yA1 c9185yA1 = (C9185yA1) obj;
        return AbstractC2894ag3.b(this.a, c9185yA1.a) && AbstractC2894ag3.b(this.b, c9185yA1.b) && this.c == c9185yA1.c && this.d == c9185yA1.d && AbstractC2894ag3.b(this.e, c9185yA1.e) && this.f == c9185yA1.f && this.g == c9185yA1.g && this.h == c9185yA1.h && AbstractC2894ag3.b(this.i, c9185yA1.i) && Double.compare(this.j, c9185yA1.j) == 0 && this.k == c9185yA1.k && AbstractC2894ag3.b(this.l, c9185yA1.l) && this.m == c9185yA1.m && AbstractC2894ag3.b(this.n, c9185yA1.n) && AbstractC2894ag3.b(this.o, c9185yA1.o);
    }

    public final int hashCode() {
        return this.o.hashCode() + AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC9355yo2.e(this.l, AbstractC7055qD2.i(AbstractC7055qD2.h(this.j, AbstractC9355yo2.d(PU1.b(this.h, PU1.b(this.g, PU1.b(this.f, AbstractC9355yo2.e(this.e, AbstractC0707Gu0.q(this.d, (this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31)) * 31, 31), 31), 31), 31), 31), this.i, 31), 31), 31, this.k), 31), 31, this.m), this.n, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PcJob(id=");
        sb.append(this.a);
        sb.append(", task=");
        sb.append(this.b);
        sb.append(", state=");
        sb.append(this.c);
        sb.append(", steps=");
        sb.append(this.d);
        sb.append(", last=");
        sb.append(this.e);
        sb.append(", startedAt=");
        sb.append(this.f);
        sb.append(", newsAt=");
        sb.append(this.g);
        sb.append(", endedAt=");
        sb.append(this.h);
        sb.append(", text=");
        sb.append(this.i);
        sb.append(", tookSec=");
        sb.append(this.j);
        sb.append(", told=");
        sb.append(this.k);
        sb.append(", seqs=");
        sb.append(this.l);
        sb.append(", hidden=");
        sb.append(this.m);
        sb.append(", asked=");
        sb.append(this.n);
        sb.append(", pendingReq=");
        return NK.h(sb, this.o, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C9185yA1(String str, String str2, IA1 ia1, int i, List list, long j, long j2, String str3, List list2, String str4, int i2) {
        int i3 = (i2 & 8) != 0 ? 0 : i;
        int i4 = i2 & 16;
        Q50 q50 = Q50.O;
        this(str, str2, ia1, i3, i4 != 0 ? q50 : list, j, j2, 0L, (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? "" : str3, 0.0d, false, (i2 & 2048) != 0 ? q50 : list2, false, (i2 & 8192) != 0 ? "" : str4, "");
    }
}
