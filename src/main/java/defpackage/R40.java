package defpackage;

import java.time.format.DateTimeFormatter;

/* JADX INFO: loaded from: classes.dex */
public final class R40 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;

    public R40(int i, String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = str5;
    }

    public final String a() {
        String str = this.c;
        if (!AbstractC8011tn2.o(str)) {
            return str;
        }
        String str2 = this.a;
        return AbstractC5868ln2.s0(AbstractC5868ln2.l0(str2, '@', str2).replace('.', ' ')).toString();
    }

    public final boolean b() {
        DateTimeFormatter dateTimeFormatter = C8515vg1.a;
        return C8515vg1.d(this.a) && (AbstractC8011tn2.o(this.b) ^ true) && (AbstractC8011tn2.o(c()) ^ true);
    }

    public final String c() {
        String str = this.d;
        if (!AbstractC8011tn2.o(str)) {
            return str;
        }
        Q40 q40D = AbstractC4346g63.d(this.a);
        String str2 = q40D != null ? q40D.a : null;
        return str2 == null ? "" : str2;
    }

    public final int d() {
        int i = this.e;
        if (i > 0) {
            return i;
        }
        Q40 q40D = AbstractC4346g63.d(this.a);
        if (q40D != null) {
            return q40D.b;
        }
        return 465;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R40)) {
            return false;
        }
        R40 r40 = (R40) obj;
        return AbstractC2894ag3.b(this.a, r40.a) && AbstractC2894ag3.b(this.b, r40.b) && AbstractC2894ag3.b(this.c, r40.c) && AbstractC2894ag3.b(this.d, r40.d) && this.e == r40.e && AbstractC2894ag3.b(this.f, r40.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC0707Gu0.q(this.e, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EmailAccount(address=");
        sb.append(this.a);
        sb.append(", password=");
        sb.append(this.b);
        sb.append(", senderName=");
        sb.append(this.c);
        sb.append(", host=");
        sb.append(this.d);
        sb.append(", port=");
        sb.append(this.e);
        sb.append(", signature=");
        return NK.h(sb, this.f, ")");
    }
}
