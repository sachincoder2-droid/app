package defpackage;

/* JADX INFO: renamed from: Bn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0159Bn0 {
    public final String a;
    public final String b;

    public C0159Bn0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0159Bn0)) {
            return false;
        }
        C0159Bn0 c0159Bn0 = (C0159Bn0) obj;
        return AbstractC2894ag3.b(this.a, c0159Bn0.a) && AbstractC2894ag3.b(this.b, c0159Bn0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Take(phrase=");
        sb.append(this.a);
        sb.append(", how=");
        return NK.h(sb, this.b, ")");
    }
}
