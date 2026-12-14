package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class JW0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final String f;
    public final long g;
    public final Long h;

    public JW0(String str, String str2, String str3, String str4, List list, String str5, long j, Long l) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = list;
        this.f = str5;
        this.g = j;
        this.h = l;
    }

    public static JW0 a(JW0 jw0, String str, List list, String str2, Long l, int i) {
        if ((i & 8) != 0) {
            str = jw0.d;
        }
        String str3 = str;
        if ((i & 16) != 0) {
            list = jw0.e;
        }
        List list2 = list;
        if ((i & 32) != 0) {
            str2 = jw0.f;
        }
        String str4 = str2;
        if ((i & 128) != 0) {
            l = jw0.h;
        }
        return new JW0(jw0.a, jw0.b, jw0.c, str3, list2, str4, jw0.g, l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JW0)) {
            return false;
        }
        JW0 jw0 = (JW0) obj;
        return AbstractC2894ag3.b(this.a, jw0.a) && AbstractC2894ag3.b(this.b, jw0.b) && AbstractC2894ag3.b(this.c, jw0.c) && AbstractC2894ag3.b(this.d, jw0.d) && AbstractC2894ag3.b(this.e, jw0.e) && AbstractC2894ag3.b(this.f, jw0.f) && this.g == jw0.g && AbstractC2894ag3.b(this.h, jw0.h);
    }

    public final int hashCode() {
        int iB = PU1.b(this.g, AbstractC9355yo2.d(AbstractC9355yo2.e(this.e, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31), this.f, 31), 31);
        Long l = this.h;
        return iB + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "MarketingRun(id=" + this.a + ", kind=" + this.b + ", title=" + this.c + ", status=" + this.d + ", progress=" + this.e + ", report=" + this.f + ", startedAt=" + this.g + ", endedAt=" + this.h + ")";
    }
}
