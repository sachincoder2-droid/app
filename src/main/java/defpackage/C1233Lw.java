package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: Lw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1233Lw extends Jf3 {
    public final String a;
    public final C6437nw b;
    public final KV1 c;
    public final long d;
    public final boolean e;
    public final long f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final long l;
    public final boolean m;
    public final long n;
    public final String o;
    public final long p;
    public final boolean q;

    public C1233Lw(String str, C6437nw c6437nw, KV1 kv1, long j, boolean z, long j2, boolean z2, long j3, boolean z3, boolean z4, boolean z5, long j4, boolean z6, long j5, String str2, long j6, boolean z7) {
        this.a = str;
        this.b = c6437nw;
        this.c = kv1;
        this.d = j;
        this.e = z;
        this.f = j2;
        this.g = z2;
        this.h = j3;
        this.i = z3;
        this.j = z4;
        this.k = z5;
        this.l = j4;
        this.m = z6;
        this.n = j5;
        this.o = str2;
        this.p = j6;
        this.q = z7;
    }

    public static C1233Lw e(C1233Lw c1233Lw, C6437nw c6437nw, KV1 kv1, boolean z, long j, boolean z2, long j2, boolean z3, boolean z4, boolean z5, long j3, boolean z6, long j4, String str, long j5, boolean z7, int i) {
        String str2 = c1233Lw.a;
        C6437nw c6437nw2 = (i & 2) != 0 ? c1233Lw.b : c6437nw;
        KV1 kv2 = (i & 4) != 0 ? c1233Lw.c : kv1;
        long j6 = c1233Lw.d;
        boolean z8 = (i & 16) != 0 ? c1233Lw.e : z;
        long j7 = (i & 32) != 0 ? c1233Lw.f : j;
        boolean z9 = (i & 64) != 0 ? c1233Lw.g : z2;
        long j8 = (i & 128) != 0 ? c1233Lw.h : j2;
        boolean z10 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c1233Lw.i : z3;
        boolean z11 = (i & 512) != 0 ? c1233Lw.j : z4;
        boolean z12 = (i & 1024) != 0 ? c1233Lw.k : z5;
        boolean z13 = z11;
        long j9 = (i & 2048) != 0 ? c1233Lw.l : j3;
        boolean z14 = (i & 4096) != 0 ? c1233Lw.m : z6;
        long j10 = j9;
        long j11 = (i & 8192) != 0 ? c1233Lw.n : j4;
        String str3 = (i & 16384) != 0 ? c1233Lw.o : str;
        long j12 = (32768 & i) != 0 ? c1233Lw.p : j5;
        boolean z15 = (i & 65536) != 0 ? c1233Lw.q : z7;
        c1233Lw.getClass();
        return new C1233Lw(str2, c6437nw2, kv2, j6, z8, j7, z9, j8, z10, z13, z12, j10, z14, j11, str3, j12, z15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1233Lw)) {
            return false;
        }
        C1233Lw c1233Lw = (C1233Lw) obj;
        return AbstractC2894ag3.b(this.a, c1233Lw.a) && AbstractC2894ag3.b(this.b, c1233Lw.b) && AbstractC2894ag3.b(this.c, c1233Lw.c) && this.d == c1233Lw.d && this.e == c1233Lw.e && this.f == c1233Lw.f && this.g == c1233Lw.g && this.h == c1233Lw.h && this.i == c1233Lw.i && this.j == c1233Lw.j && this.k == c1233Lw.k && this.l == c1233Lw.l && this.m == c1233Lw.m && this.n == c1233Lw.n && AbstractC2894ag3.b(this.o, c1233Lw.o) && this.p == c1233Lw.p && this.q == c1233Lw.q;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.q) + PU1.b(this.p, AbstractC9355yo2.d(PU1.b(this.n, AbstractC7055qD2.i(PU1.b(this.l, AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(PU1.b(this.h, AbstractC7055qD2.i(PU1.b(this.f, AbstractC7055qD2.i(PU1.b(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31), 31, this.e), 31), 31, this.g), 31), 31, this.i), 31, this.j), 31, this.k), 31), 31, this.m), 31), this.o, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ringing(callId=");
        sb.append(this.a);
        sb.append(", peer=");
        sb.append(this.b);
        sb.append(", offer=");
        sb.append(this.c);
        sb.append(", since=");
        sb.append(this.d);
        sb.append(", shown=");
        sb.append(this.e);
        sb.append(", shownAt=");
        sb.append(this.f);
        sb.append(", invited=");
        sb.append(this.g);
        sb.append(", invitedAt=");
        sb.append(this.h);
        sb.append(", clockPending=");
        sb.append(this.i);
        sb.append(", ageOpen=");
        sb.append(this.j);
        sb.append(", answering=");
        sb.append(this.k);
        sb.append(", answerAt=");
        sb.append(this.l);
        sb.append(", failed=");
        sb.append(this.m);
        sb.append(", failedAt=");
        sb.append(this.n);
        sb.append(", failedWhy=");
        sb.append(this.o);
        sb.append(", lastPingAt=");
        sb.append(this.p);
        sb.append(", trustAsked=");
        return PU1.e(sb, this.q, ")");
    }

    public /* synthetic */ C1233Lw(String str, C6437nw c6437nw, KV1 kv1, long j, long j2, int i) {
        this(str, c6437nw, kv1, j, false, 0L, (i & 64) != 0, (i & 128) != 0 ? 0L : j2, false, false, false, 0L, false, 0L, "", 0L, false);
    }
}
