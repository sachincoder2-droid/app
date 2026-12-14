package defpackage;

/* JADX INFO: renamed from: Hk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0770Hk {
    public final String a;
    public final String b;

    public C0770Hk(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0770Hk)) {
            return false;
        }
        C0770Hk c0770Hk = (C0770Hk) obj;
        return AbstractC2894ag3.b(this.a, c0770Hk.a) && AbstractC2894ag3.b(this.b, c0770Hk.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Fact(text=");
        sb.append(this.a);
        sb.append(", type=");
        return NK.h(sb, this.b, ")");
    }
}
