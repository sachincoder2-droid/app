package defpackage;

/* JADX INFO: renamed from: lB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5706lB1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public C5706lB1(String str, String str2, String str3, String str4, String str5) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = jCurrentTimeMillis;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5706lB1)) {
            return false;
        }
        C5706lB1 c5706lB1 = (C5706lB1) obj;
        return AbstractC2894ag3.b(this.a, c5706lB1.a) && AbstractC2894ag3.b(this.b, c5706lB1.b) && AbstractC2894ag3.b(this.c, c5706lB1.c) && AbstractC2894ag3.b(this.d, c5706lB1.d) && AbstractC2894ag3.b(this.e, c5706lB1.e) && this.f == c5706lB1.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PendingVoiceReply(chat=");
        sb.append(this.a);
        sb.append(", language=");
        sb.append(this.b);
        sb.append(", original=");
        sb.append(this.c);
        sb.append(", reply=");
        sb.append(this.d);
        sb.append(", back=");
        sb.append(this.e);
        sb.append(", at=");
        return AbstractC3708dj.i(this.f, ")", sb);
    }
}
