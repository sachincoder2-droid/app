package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: pH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6801pH0 {
    public final long a;
    public final long b;
    public final EnumC8408vH0 c;
    public final double d;
    public final String e;
    public final long f;
    public final long g;
    public final String h;
    public final long i;

    public C6801pH0(long j, long j2, EnumC8408vH0 enumC8408vH0, double d, String str, long j3, long j4, String str2, long j5) {
        this.a = j;
        this.b = j2;
        this.c = enumC8408vH0;
        this.d = d;
        this.e = str;
        this.f = j3;
        this.g = j4;
        this.h = str2;
        this.i = j5;
    }

    public static C6801pH0 a(C6801pH0 c6801pH0, long j, long j2, int i) {
        long j3 = c6801pH0.b;
        EnumC8408vH0 enumC8408vH0 = c6801pH0.c;
        double d = c6801pH0.d;
        String str = c6801pH0.e;
        long j4 = c6801pH0.f;
        long j5 = c6801pH0.g;
        String str2 = c6801pH0.h;
        long j6 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c6801pH0.i : j2;
        c6801pH0.getClass();
        return new C6801pH0(j, j3, enumC8408vH0, d, str, j4, j5, str2, j6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6801pH0)) {
            return false;
        }
        C6801pH0 c6801pH0 = (C6801pH0) obj;
        return this.a == c6801pH0.a && this.b == c6801pH0.b && this.c == c6801pH0.c && Double.compare(this.d, c6801pH0.d) == 0 && AbstractC2894ag3.b(this.e, c6801pH0.e) && this.f == c6801pH0.f && this.g == c6801pH0.g && AbstractC2894ag3.b(this.h, c6801pH0.h) && this.i == c6801pH0.i;
    }

    public final int hashCode() {
        return Long.hashCode(this.i) + AbstractC9355yo2.d(PU1.b(this.g, PU1.b(this.f, AbstractC9355yo2.d(AbstractC7055qD2.h(this.d, (this.c.hashCode() + PU1.b(this.b, Long.hashCode(this.a) * 31, 31)) * 31, 31), this.e, 31), 31), 31), this.h, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KpiEntry(id=");
        sb.append(this.a);
        sb.append(", businessId=");
        sb.append(this.b);
        sb.append(", metric=");
        sb.append(this.c);
        sb.append(", value=");
        sb.append(this.d);
        sb.append(", channel=");
        sb.append(this.e);
        sb.append(", periodStart=");
        sb.append(this.f);
        sb.append(", periodEnd=");
        sb.append(this.g);
        sb.append(", source=");
        sb.append(this.h);
        sb.append(", enteredAt=");
        return AbstractC3708dj.i(this.i, ")", sb);
    }

    public /* synthetic */ C6801pH0(long j, EnumC8408vH0 enumC8408vH0, double d, String str, long j2, long j3, String str2) {
        this(0L, j, enumC8408vH0, d, str, j2, j3, str2, 0L);
    }
}
