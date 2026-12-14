package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: Ni, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1385Ni {
    public final int a;
    public final long b;
    public final long c;
    public final int d;
    public final int e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;

    public C1385Ni(int i, long j, long j2, int i2, int i3, long j3, long j4, long j5, long j6) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = i2;
        this.e = i3;
        this.f = j3;
        this.g = j4;
        this.h = j5;
        this.i = j6;
    }

    public static C1385Ni a(C1385Ni c1385Ni, int i, long j, long j2, int i2, int i3, long j3, long j4, long j5, long j6, int i4) {
        return new C1385Ni((i4 & 1) != 0 ? c1385Ni.a : i, (i4 & 2) != 0 ? c1385Ni.b : j, (i4 & 4) != 0 ? c1385Ni.c : j2, (i4 & 8) != 0 ? c1385Ni.d : i2, (i4 & 16) != 0 ? c1385Ni.e : i3, (i4 & 32) != 0 ? c1385Ni.f : j3, (i4 & 64) != 0 ? c1385Ni.g : j4, (i4 & 128) != 0 ? c1385Ni.h : j5, (i4 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c1385Ni.i : j6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1385Ni)) {
            return false;
        }
        C1385Ni c1385Ni = (C1385Ni) obj;
        return this.a == c1385Ni.a && this.b == c1385Ni.b && this.c == c1385Ni.c && this.d == c1385Ni.d && this.e == c1385Ni.e && this.f == c1385Ni.f && this.g == c1385Ni.g && this.h == c1385Ni.h && this.i == c1385Ni.i;
    }

    public final int hashCode() {
        return Long.hashCode(this.i) + PU1.b(this.h, PU1.b(this.g, PU1.b(this.f, AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, PU1.b(this.c, PU1.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(blocked=");
        sb.append(this.a);
        sb.append(", lastBlockedAt=");
        sb.append(this.b);
        sb.append(", noticeAt=");
        sb.append(this.c);
        sb.append(", notices=");
        sb.append(this.d);
        sb.append(", dismissals=");
        sb.append(this.e);
        sb.append(", tappedAt=");
        sb.append(this.f);
        sb.append(", cardTracedAt=");
        sb.append(this.g);
        sb.append(", becameDefaultAt=");
        sb.append(this.h);
        sb.append(", declinedAt=");
        return AbstractC3708dj.i(this.i, ")", sb);
    }
}
