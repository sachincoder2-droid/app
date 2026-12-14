package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class QO0 {
    public final long a;
    public final String b;
    public final String c;
    public final List d;
    public final String e;
    public final String f;
    public final Integer g;
    public final Long h;
    public final long i;
    public final List j;
    public final List k;
    public final int l;

    public QO0(long j, String str, String str2, List list, String str3, String str4, Integer num, Long l, long j2, List list2, List list3, int i) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = list;
        this.e = str3;
        this.f = str4;
        this.g = num;
        this.h = l;
        this.i = j2;
        this.j = list2;
        this.k = list3;
        this.l = i;
    }

    public static QO0 a(QO0 qo0, long j, List list, int i, int i2) {
        long j2 = (i2 & 1) != 0 ? qo0.a : j;
        String str = qo0.b;
        String str2 = qo0.c;
        List list2 = qo0.d;
        String str3 = qo0.e;
        String str4 = qo0.f;
        Integer num = qo0.g;
        Long l = qo0.h;
        long j3 = qo0.i;
        List list3 = (i2 & 512) != 0 ? qo0.j : list;
        List list4 = qo0.k;
        int i3 = (i2 & 2048) != 0 ? qo0.l : i;
        qo0.getClass();
        return new QO0(j2, str, str2, list2, str3, str4, num, l, j3, list3, list4, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QO0)) {
            return false;
        }
        QO0 qo0 = (QO0) obj;
        return this.a == qo0.a && AbstractC2894ag3.b(this.b, qo0.b) && AbstractC2894ag3.b(this.c, qo0.c) && AbstractC2894ag3.b(this.d, qo0.d) && AbstractC2894ag3.b(this.e, qo0.e) && AbstractC2894ag3.b(this.f, qo0.f) && AbstractC2894ag3.b(this.g, qo0.g) && AbstractC2894ag3.b(this.h, qo0.h) && this.i == qo0.i && AbstractC2894ag3.b(this.j, qo0.j) && AbstractC2894ag3.b(this.k, qo0.k) && this.l == qo0.l;
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.e(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31), this.e, 31), this.f, 31);
        Integer num = this.g;
        int iHashCode = (iD + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.h;
        return Integer.hashCode(this.l) + AbstractC9355yo2.e(this.k, AbstractC9355yo2.e(this.j, PU1.b(this.i, (iHashCode + (l != null ? l.hashCode() : 0)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Record(id=");
        sb.append(this.a);
        sb.append(", place=");
        sb.append(this.b);
        sb.append(", prompt=");
        sb.append(this.c);
        sb.append(", command=");
        sb.append(this.d);
        sb.append(", kind=");
        sb.append(this.e);
        sb.append(", status=");
        sb.append(this.f);
        sb.append(", exitCode=");
        sb.append(this.g);
        sb.append(", tookMs=");
        sb.append(this.h);
        sb.append(", wallStart=");
        sb.append(this.i);
        sb.append(", lines=");
        sb.append(this.j);
        sb.append(", files=");
        sb.append(this.k);
        sb.append(", cut=");
        return AbstractC3708dj.l(sb, this.l, ")");
    }
}
