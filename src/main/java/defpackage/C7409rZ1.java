package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: rZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7409rZ1 {
    public final long a;
    public final EnumC7142qZ1 b;
    public final String c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final String i;
    public final long j;
    public final long k;
    public final long l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final int p;
    public final int q;

    public C7409rZ1(long j, EnumC7142qZ1 enumC7142qZ1, String str, long j2, long j3, long j4, long j5, int i, String str2, long j6, long j7, long j8, boolean z, boolean z2, boolean z3, int i2, int i3) {
        this.a = j;
        this.b = enumC7142qZ1;
        this.c = str;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = j5;
        this.h = i;
        this.i = str2;
        this.j = j6;
        this.k = j7;
        this.l = j8;
        this.m = z;
        this.n = z2;
        this.o = z3;
        this.p = i2;
        this.q = i3;
    }

    public static C7409rZ1 a(C7409rZ1 c7409rZ1, long j, long j2, long j3, int i, String str, long j4, long j5, long j6, boolean z, boolean z2, int i2, int i3, int i4) {
        long j7 = (i4 & 1) != 0 ? c7409rZ1.a : j;
        EnumC7142qZ1 enumC7142qZ1 = c7409rZ1.b;
        String str2 = c7409rZ1.c;
        long j8 = (i4 & 8) != 0 ? c7409rZ1.d : j2;
        long j9 = c7409rZ1.e;
        long j10 = c7409rZ1.f;
        long j11 = (i4 & 64) != 0 ? c7409rZ1.g : j3;
        int i5 = (i4 & 128) != 0 ? c7409rZ1.h : i;
        String str3 = (i4 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c7409rZ1.i : str;
        long j12 = (i4 & 512) != 0 ? c7409rZ1.j : j4;
        long j13 = (i4 & 1024) != 0 ? c7409rZ1.k : j5;
        long j14 = (i4 & 2048) != 0 ? c7409rZ1.l : j6;
        boolean z3 = (i4 & 4096) != 0 ? c7409rZ1.m : z;
        boolean z4 = c7409rZ1.n;
        boolean z5 = (i4 & 16384) != 0 ? c7409rZ1.o : z2;
        int i6 = (32768 & i4) != 0 ? c7409rZ1.p : i2;
        int i7 = (i4 & 65536) != 0 ? c7409rZ1.q : i3;
        c7409rZ1.getClass();
        return new C7409rZ1(j7, enumC7142qZ1, str2, j8, j9, j10, j11, i5, str3, j12, j13, j14, z3, z4, z5, i6, i7);
    }

    public final boolean b() {
        return this.e > 0;
    }

    public final C6606oZ1 c() {
        if (d()) {
            return new C6606oZ1(this.p, this.q);
        }
        return null;
    }

    public final boolean d() {
        int i;
        int i2 = this.p;
        return i2 >= 0 && i2 < 1440 && (i = this.q) >= 0 && i < 1440;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7409rZ1)) {
            return false;
        }
        C7409rZ1 c7409rZ1 = (C7409rZ1) obj;
        return this.a == c7409rZ1.a && this.b == c7409rZ1.b && AbstractC2894ag3.b(this.c, c7409rZ1.c) && this.d == c7409rZ1.d && this.e == c7409rZ1.e && this.f == c7409rZ1.f && this.g == c7409rZ1.g && this.h == c7409rZ1.h && AbstractC2894ag3.b(this.i, c7409rZ1.i) && this.j == c7409rZ1.j && this.k == c7409rZ1.k && this.l == c7409rZ1.l && this.m == c7409rZ1.m && this.n == c7409rZ1.n && this.o == c7409rZ1.o && this.p == c7409rZ1.p && this.q == c7409rZ1.q;
    }

    public final int hashCode() {
        return Integer.hashCode(this.q) + AbstractC0707Gu0.q(this.p, AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(PU1.b(this.l, PU1.b(this.k, PU1.b(this.j, AbstractC9355yo2.d(AbstractC0707Gu0.q(this.h, PU1.b(this.g, PU1.b(this.f, PU1.b(this.e, PU1.b(this.d, AbstractC9355yo2.d((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, this.c, 31), 31), 31), 31), 31), 31), this.i, 31), 31), 31), 31), 31, this.m), 31, this.n), 31, this.o), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScheduledTask(id=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", text=");
        sb.append(this.c);
        sb.append(", dueAt=");
        sb.append(this.d);
        sb.append(", repeatMinutes=");
        sb.append(this.e);
        sb.append(", createdAt=");
        sb.append(this.f);
        sb.append(", lastRunAt=");
        sb.append(this.g);
        sb.append(", runs=");
        sb.append(this.h);
        sb.append(", lastOutcome=");
        sb.append(this.i);
        sb.append(", owedAt=");
        sb.append(this.j);
        sb.append(", startedAt=");
        sb.append(this.k);
        sb.append(", deferredAt=");
        sb.append(this.l);
        sb.append(", active=");
        sb.append(this.m);
        sb.append(", ownerProof=");
        sb.append(this.n);
        sb.append(", unlockConsent=");
        sb.append(this.o);
        sb.append(", windowFromMin=");
        sb.append(this.p);
        sb.append(", windowToMin=");
        return AbstractC3708dj.l(sb, this.q, ")");
    }

    public /* synthetic */ C7409rZ1(long j, EnumC7142qZ1 enumC7142qZ1, String str, long j2, long j3, long j4, boolean z, int i, int i2, int i3) {
        this(j, enumC7142qZ1, str, j2, (i3 & 16) != 0 ? 0L : j3, j4, 0L, 0, "", 0L, 0L, 0L, true, (i3 & 8192) != 0 ? false : z, false, (32768 & i3) != 0 ? -1 : i, (i3 & 65536) != 0 ? -1 : i2);
    }
}
