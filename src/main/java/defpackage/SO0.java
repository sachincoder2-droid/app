package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SO0 {
    public final int a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final String k;
    public final long l;

    public SO0(int i, long j, long j2, long j3, long j4, long j5, long j6, int i2, long j7, long j8, String str, long j9) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = i2;
        this.i = j7;
        this.j = j8;
        this.k = str;
        this.l = j9;
    }

    public final String a() {
        String string;
        String strA = AbstractC7896tN0.a(this.a);
        String str = this.k;
        if (str.length() > 0) {
            StringBuilder sbB = AbstractC2868ab2.b(" evidence=", str, " ping_age_ms=");
            sbB.append(this.l);
            string = sbB.toString();
        } else {
            string = "";
        }
        return "kind=" + strA + string + " since_frame_ms=" + this.b + " since_pong_ms=" + this.c + " queued=" + this.d + " stuck_ms=" + this.e + " head=" + this.f + " voiced_ms=" + this.g + " runs=" + this.h + " first_voice_ms=" + this.i + " silent_need_ms=" + this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SO0)) {
            return false;
        }
        SO0 so0 = (SO0) obj;
        return this.a == so0.a && this.b == so0.b && this.c == so0.c && this.d == so0.d && this.e == so0.e && this.f == so0.f && this.g == so0.g && this.h == so0.h && this.i == so0.i && this.j == so0.j && AbstractC2894ag3.b(this.k, so0.k) && this.l == so0.l;
    }

    public final int hashCode() {
        return Long.hashCode(this.l) + AbstractC9355yo2.d(PU1.b(this.j, PU1.b(this.i, AbstractC0707Gu0.q(this.h, PU1.b(this.g, PU1.b(this.f, PU1.b(this.e, PU1.b(this.d, PU1.b(this.c, PU1.b(this.b, AbstractC0094Ax.C(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), this.k, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dead(kind=");
        int i = this.a;
        if (i == 1) {
            str = "SPOKE_NO_PATH";
        } else if (i != 2) {
            str = i != 3 ? "null" : "SETUP_UNANSWERED";
        } else {
            str = "STUCK_UPLINK";
        }
        sb.append(str);
        sb.append(", sinceFrameMs=");
        sb.append(this.b);
        sb.append(", sincePongMs=");
        sb.append(this.c);
        sb.append(", queuedBytes=");
        sb.append(this.d);
        sb.append(", stuckMs=");
        sb.append(this.e);
        sb.append(", headBytes=");
        sb.append(this.f);
        sb.append(", voicedMs=");
        sb.append(this.g);
        sb.append(", runs=");
        sb.append(this.h);
        sb.append(", firstVoiceAgoMs=");
        sb.append(this.i);
        sb.append(", silentNeedMs=");
        sb.append(this.j);
        sb.append(", evidence=");
        sb.append(this.k);
        sb.append(", pingAgeMs=");
        return AbstractC3708dj.i(this.l, ")", sb);
    }
}
