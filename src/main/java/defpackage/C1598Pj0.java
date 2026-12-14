package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: Pj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1598Pj0 {
    public final Set a;
    public final String b;

    public C1598Pj0(String str, Set set) {
        this.a = set;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1598Pj0)) {
            return false;
        }
        C1598Pj0 c1598Pj0 = (C1598Pj0) obj;
        return AbstractC2894ag3.b(this.a, c1598Pj0.a) && AbstractC2894ag3.b(this.b, c1598Pj0.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ListPage(models=" + this.a + ", nextPageToken=" + this.b + ")";
    }
}
