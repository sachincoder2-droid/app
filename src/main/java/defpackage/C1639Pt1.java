package defpackage;

/* JADX INFO: renamed from: Pt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1639Pt1 {
    public final String a;
    public final String b;

    public C1639Pt1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1639Pt1)) {
            return false;
        }
        C1639Pt1 c1639Pt1 = (C1639Pt1) obj;
        return AbstractC2894ag3.b(this.a, c1639Pt1.a) && AbstractC2894ag3.b(this.b, c1639Pt1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pick(name=");
        sb.append(this.a);
        sb.append(", role=");
        return NK.h(sb, this.b, ")");
    }
}
