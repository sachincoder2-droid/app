package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Sr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1944Sr2 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public C1944Sr2(String str, String str2, String str3, List list, List list2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1944Sr2)) {
            return false;
        }
        C1944Sr2 c1944Sr2 = (C1944Sr2) obj;
        if (AbstractC2894ag3.b(this.a, c1944Sr2.a) && AbstractC2894ag3.b(this.b, c1944Sr2.b) && AbstractC2894ag3.b(this.c, c1944Sr2.c) && AbstractC2894ag3.b(this.d, c1944Sr2.d)) {
            return AbstractC2894ag3.b(this.e, c1944Sr2.e);
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC9355yo2.e(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31);
    }

    public final String toString() {
        return "ForeignKey{referenceTable='" + this.a + "', onDelete='" + this.b + " +', onUpdate='" + this.c + "', columnNames=" + this.d + ", referenceColumnNames=" + this.e + '}';
    }
}
