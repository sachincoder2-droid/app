package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class JK0 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final NK0 k;
    public final List l;
    public final long m;
    public final long n;
    public final long o;
    public final long p;
    public final int q;

    public JK0(long j, long j2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, NK0 nk0, List list, long j3, long j4, long j5, long j6, int i) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = nk0;
        this.l = list;
        this.m = j3;
        this.n = j4;
        this.o = j5;
        this.p = j6;
        this.q = i;
    }

    public static JK0 a(JK0 jk0, long j, long j2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, NK0 nk0, List list, long j3, long j4, long j5, long j6, int i, int i2) {
        long j7 = (i2 & 1) != 0 ? jk0.a : j;
        long j8 = (i2 & 2) != 0 ? jk0.b : j2;
        String str9 = (i2 & 4) != 0 ? jk0.c : str;
        String str10 = (i2 & 8) != 0 ? jk0.d : str2;
        String str11 = (i2 & 16) != 0 ? jk0.e : str3;
        String str12 = (i2 & 32) != 0 ? jk0.f : str4;
        String str13 = (i2 & 64) != 0 ? jk0.g : str5;
        String str14 = (i2 & 128) != 0 ? jk0.h : str6;
        String str15 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? jk0.i : str7;
        String str16 = (i2 & 512) != 0 ? jk0.j : str8;
        NK0 nk1 = (i2 & 1024) != 0 ? jk0.k : nk0;
        List list2 = (i2 & 2048) != 0 ? jk0.l : list;
        NK0 nk2 = nk1;
        long j9 = (i2 & 4096) != 0 ? jk0.m : j3;
        long j10 = (i2 & 8192) != 0 ? jk0.n : j4;
        long j11 = (i2 & 16384) != 0 ? jk0.o : j5;
        long j12 = (i2 & 32768) != 0 ? jk0.p : j6;
        int i3 = (i2 & 65536) != 0 ? jk0.q : i;
        jk0.getClass();
        return new JK0(j7, j8, str9, str10, str11, str12, str13, str14, str15, str16, nk2, list2, j9, j10, j11, j12, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JK0)) {
            return false;
        }
        JK0 jk0 = (JK0) obj;
        return this.a == jk0.a && this.b == jk0.b && AbstractC2894ag3.b(this.c, jk0.c) && AbstractC2894ag3.b(this.d, jk0.d) && AbstractC2894ag3.b(this.e, jk0.e) && AbstractC2894ag3.b(this.f, jk0.f) && AbstractC2894ag3.b(this.g, jk0.g) && AbstractC2894ag3.b(this.h, jk0.h) && AbstractC2894ag3.b(this.i, jk0.i) && AbstractC2894ag3.b(this.j, jk0.j) && this.k == jk0.k && AbstractC2894ag3.b(this.l, jk0.l) && this.m == jk0.m && this.n == jk0.n && this.o == jk0.o && this.p == jk0.p && this.q == jk0.q;
    }

    public final int hashCode() {
        return Integer.hashCode(this.q) + PU1.b(this.p, PU1.b(this.o, PU1.b(this.n, PU1.b(this.m, AbstractC9355yo2.e(this.l, (this.k.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(PU1.b(this.b, Long.hashCode(this.a) * 31, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31), this.h, 31), this.i, 31), this.j, 31)) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Lead(id=");
        sb.append(this.a);
        sb.append(", businessId=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", phone=");
        sb.append(this.d);
        sb.append(", email=");
        sb.append(this.e);
        sb.append(", source=");
        sb.append(this.f);
        sb.append(", service=");
        sb.append(this.g);
        sb.append(", budget=");
        sb.append(this.h);
        sb.append(", location=");
        sb.append(this.i);
        sb.append(", urgency=");
        sb.append(this.j);
        sb.append(", stage=");
        sb.append(this.k);
        sb.append(", notes=");
        sb.append(this.l);
        sb.append(", createdAt=");
        sb.append(this.m);
        sb.append(", updatedAt=");
        sb.append(this.n);
        sb.append(", lastContactAt=");
        sb.append(this.o);
        sb.append(", nextFollowUpAt=");
        sb.append(this.p);
        sb.append(", dripStep=");
        return AbstractC3708dj.l(sb, this.q, ")");
    }

    public /* synthetic */ JK0(long j, String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this(0L, j, str, (i & 8) != 0 ? "" : str2, "", (i & 32) != 0 ? "" : str3, (i & 64) != 0 ? "" : str4, (i & 128) != 0 ? "" : str5, "", (i & 512) != 0 ? "" : str6, NK0.R, Q50.O, 0L, 0L, 0L, 0L, 0);
    }
}
