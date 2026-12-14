package defpackage;

import java.util.List;

/* JADX INFO: renamed from: nb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6347nb1 {
    public final String a;
    public final List b;

    public C6347nb1(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6347nb1)) {
            return false;
        }
        C6347nb1 c6347nb1 = (C6347nb1) obj;
        return AbstractC2894ag3.b(this.a, c6347nb1.a) && AbstractC2894ag3.b(this.b, c6347nb1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Option(key=" + this.a + ", names=" + this.b + ")";
    }
}
