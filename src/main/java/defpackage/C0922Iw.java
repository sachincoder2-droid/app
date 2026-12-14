package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: Iw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0922Iw extends Jf3 {
    public final String a;
    public final String b;
    public final boolean c;
    public final C6437nw d;
    public final long e;
    public final long f;
    public final boolean g;
    public final boolean h;
    public final int i;
    public final long j;
    public final String k;
    public final boolean l;
    public final long m;

    public C0922Iw(String str, String str2, boolean z, C6437nw c6437nw, long j, long j2, boolean z2, boolean z3, int i, long j3, String str3, boolean z4, long j4) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = c6437nw;
        this.e = j;
        this.f = j2;
        this.g = z2;
        this.h = z3;
        this.i = i;
        this.j = j3;
        this.k = str3;
        this.l = z4;
        this.m = j4;
    }

    public static C0922Iw e(C0922Iw c0922Iw, String str, boolean z, C6437nw c6437nw, long j, boolean z2, boolean z3, int i, long j2, String str2, long j3, int i2) {
        String str3 = c0922Iw.a;
        String str4 = (i2 & 2) != 0 ? c0922Iw.b : str;
        boolean z4 = (i2 & 4) != 0 ? c0922Iw.c : z;
        C6437nw c6437nw2 = (i2 & 8) != 0 ? c0922Iw.d : c6437nw;
        long j4 = c0922Iw.e;
        long j5 = (i2 & 32) != 0 ? c0922Iw.f : j;
        boolean z5 = (i2 & 64) != 0 ? c0922Iw.g : z2;
        boolean z6 = (i2 & 128) != 0 ? c0922Iw.h : z3;
        int i3 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c0922Iw.i : i;
        long j6 = (i2 & 512) != 0 ? c0922Iw.j : j2;
        String str5 = (i2 & 1024) != 0 ? c0922Iw.k : str2;
        boolean z7 = c0922Iw.l;
        long j7 = j6;
        long j8 = (i2 & 4096) != 0 ? c0922Iw.m : j3;
        c0922Iw.getClass();
        return new C0922Iw(str3, str4, z4, c6437nw2, j4, j5, z5, z6, i3, j7, str5, z7, j8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0922Iw)) {
            return false;
        }
        C0922Iw c0922Iw = (C0922Iw) obj;
        return AbstractC2894ag3.b(this.a, c0922Iw.a) && AbstractC2894ag3.b(this.b, c0922Iw.b) && this.c == c0922Iw.c && AbstractC2894ag3.b(this.d, c0922Iw.d) && this.e == c0922Iw.e && this.f == c0922Iw.f && this.g == c0922Iw.g && this.h == c0922Iw.h && this.i == c0922Iw.i && this.j == c0922Iw.j && AbstractC2894ag3.b(this.k, c0922Iw.k) && this.l == c0922Iw.l && this.m == c0922Iw.m;
    }

    public final String f() {
        String str = this.b;
        if (AbstractC2894ag3.b(str, "duet")) {
            return "duet";
        }
        if (AbstractC2894ag3.b(str, "ring")) {
            return "handset";
        }
        return this.c ? "caller" : "callee";
    }

    public final int hashCode() {
        int iB = PU1.b(this.j, AbstractC0707Gu0.q(this.i, AbstractC7055qD2.i(AbstractC7055qD2.i(PU1.b(this.f, PU1.b(this.e, (this.d.hashCode() + AbstractC7055qD2.i(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31, this.c)) * 31, 31), 31), 31, this.g), 31, this.h), 31), 31);
        String str = this.k;
        return Long.hashCode(this.m) + AbstractC7055qD2.i((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.l);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connected(callId=");
        sb.append(this.a);
        sb.append(", mode=");
        sb.append(this.b);
        sb.append(", initiator=");
        sb.append(this.c);
        sb.append(", peer=");
        sb.append(this.d);
        sb.append(", since=");
        sb.append(this.e);
        sb.append(", lastPeerAt=");
        sb.append(this.f);
        sb.append(", peerMuted=");
        sb.append(this.g);
        sb.append(", peerSameRoom=");
        sb.append(this.h);
        sb.append(", hbSeq=");
        sb.append(this.i);
        sb.append(", lastHbAt=");
        sb.append(this.j);
        sb.append(", pendingMode=");
        sb.append(this.k);
        sb.append(", local=");
        sb.append(this.l);
        sb.append(", relayDownSince=");
        return AbstractC3708dj.i(this.m, ")", sb);
    }

    public /* synthetic */ C0922Iw(String str, String str2, boolean z, C6437nw c6437nw, long j, long j2, boolean z2, int i) {
        this(str, str2, z, c6437nw, j, j2, false, false, 0, 0L, null, (i & 2048) != 0 ? false : z2, 0L);
    }
}
