package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: ee1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3952ee1 {
    public final long a;
    public final String b;
    public final String c;
    public final long d;
    public final String e;
    public final String f;
    public final int g;
    public final String h;
    public final long i;
    public final long j;
    public final int k;
    public final String l;
    public final long m;
    public final long n;
    public final String o;
    public final long p;
    public final String q;
    public final boolean r;

    public C3952ee1(long j, String str, String str2, long j2, String str3, String str4, int i, String str5, long j3, long j4, int i2, String str6, long j5, long j6, String str7, long j7, String str8, boolean z) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = str3;
        this.f = str4;
        this.g = i;
        this.h = str5;
        this.i = j3;
        this.j = j4;
        this.k = i2;
        this.l = str6;
        this.m = j5;
        this.n = j6;
        this.o = str7;
        this.p = j7;
        this.q = str8;
        this.r = z;
    }

    public static C3952ee1 a(C3952ee1 c3952ee1, long j, String str, String str2, long j2, String str3, int i, String str4, long j3, long j4, int i2, String str5, long j5, long j6, String str6, long j7, String str7, boolean z, int i3) {
        long j8 = (i3 & 1) != 0 ? c3952ee1.a : j;
        String str8 = (i3 & 2) != 0 ? c3952ee1.b : str;
        String str9 = (i3 & 4) != 0 ? c3952ee1.c : str2;
        long j9 = (i3 & 8) != 0 ? c3952ee1.d : j2;
        String str10 = c3952ee1.e;
        String str11 = (i3 & 32) != 0 ? c3952ee1.f : str3;
        int i4 = (i3 & 64) != 0 ? c3952ee1.g : i;
        String str12 = (i3 & 128) != 0 ? c3952ee1.h : str4;
        long j10 = (i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c3952ee1.i : j3;
        long j11 = (i3 & 512) != 0 ? c3952ee1.j : j4;
        int i5 = (i3 & 1024) != 0 ? c3952ee1.k : i2;
        String str13 = (i3 & 2048) != 0 ? c3952ee1.l : str5;
        int i6 = i5;
        long j12 = (i3 & 4096) != 0 ? c3952ee1.m : j5;
        long j13 = (i3 & 8192) != 0 ? c3952ee1.n : j6;
        String str14 = (i3 & 16384) != 0 ? c3952ee1.o : str6;
        long j14 = (32768 & i3) != 0 ? c3952ee1.p : j7;
        String str15 = (i3 & 65536) != 0 ? c3952ee1.q : str7;
        boolean z2 = (i3 & 131072) != 0 ? c3952ee1.r : z;
        c3952ee1.getClass();
        return new C3952ee1(j8, str8, str9, j9, str10, str11, i4, str12, j10, j11, i6, str13, j12, j13, str14, j14, str15, z2);
    }

    public final boolean b() {
        return this.n != 0 || this.o.length() > 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3952ee1)) {
            return false;
        }
        C3952ee1 c3952ee1 = (C3952ee1) obj;
        return this.a == c3952ee1.a && AbstractC2894ag3.b(this.b, c3952ee1.b) && AbstractC2894ag3.b(this.c, c3952ee1.c) && this.d == c3952ee1.d && AbstractC2894ag3.b(this.e, c3952ee1.e) && AbstractC2894ag3.b(this.f, c3952ee1.f) && this.g == c3952ee1.g && AbstractC2894ag3.b(this.h, c3952ee1.h) && this.i == c3952ee1.i && this.j == c3952ee1.j && this.k == c3952ee1.k && AbstractC2894ag3.b(this.l, c3952ee1.l) && this.m == c3952ee1.m && this.n == c3952ee1.n && AbstractC2894ag3.b(this.o, c3952ee1.o) && this.p == c3952ee1.p && AbstractC2894ag3.b(this.q, c3952ee1.q) && this.r == c3952ee1.r;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.r) + AbstractC9355yo2.d(PU1.b(this.p, AbstractC9355yo2.d(PU1.b(this.n, PU1.b(this.m, AbstractC9355yo2.d(AbstractC0707Gu0.q(this.k, PU1.b(this.j, PU1.b(this.i, AbstractC9355yo2.d(AbstractC0707Gu0.q(this.g, AbstractC9355yo2.d(AbstractC9355yo2.d(PU1.b(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31), this.e, 31), this.f, 31), 31), this.h, 31), 31), 31), 31), this.l, 31), 31), 31), this.o, 31), 31), this.q, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MemoryEntry(id=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", category=");
        sb.append(this.c);
        sb.append(", createdAt=");
        sb.append(this.d);
        sb.append(", source=");
        sb.append(this.e);
        sb.append(", type=");
        sb.append(this.f);
        sb.append(", importance=");
        sb.append(this.g);
        sb.append(", origin=");
        sb.append(this.h);
        sb.append(", updatedAt=");
        sb.append(this.i);
        sb.append(", lastUsedAt=");
        sb.append(this.j);
        sb.append(", useCount=");
        sb.append(this.k);
        sb.append(", provenance=");
        sb.append(this.l);
        sb.append(", docId=");
        sb.append(this.m);
        sb.append(", hiddenBy=");
        sb.append(this.n);
        sb.append(", hiddenWhy=");
        sb.append(this.o);
        sb.append(", eventAt=");
        sb.append(this.p);
        sb.append(", attr=");
        sb.append(this.q);
        sb.append(", restored=");
        return PU1.e(sb, this.r, ")");
    }

    public /* synthetic */ C3952ee1(long j, String str, String str2, long j2, String str3, String str4, int i, String str5, long j3, long j4, int i2, String str6, long j5, String str7, int i3) {
        this(j, str, str2, j2, str3, (i3 & 32) != 0 ? "other" : str4, (i3 & 64) != 0 ? 2 : i, (i3 & 128) != 0 ? "explicit" : str5, (i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? j2 : j3, (i3 & 512) != 0 ? j2 : j4, (i3 & 1024) != 0 ? 0 : i2, (i3 & 2048) != 0 ? "" : str6, 0L, 0L, "", (32768 & i3) != 0 ? 0L : j5, (i3 & 65536) != 0 ? "" : str7, false);
    }
}
