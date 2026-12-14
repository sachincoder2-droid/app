package defpackage;

/* JADX INFO: renamed from: Db1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0320Db1 {
    public final String a;
    public final String b;

    public C0320Db1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0320Db1)) {
            return false;
        }
        C0320Db1 c0320Db1 = (C0320Db1) obj;
        return AbstractC2894ag3.b(this.a, c0320Db1.a) && AbstractC2894ag3.b(this.b, c0320Db1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Current(stored=");
        sb.append(this.a);
        sb.append(", shown=");
        return NK.h(sb, this.b, ")");
    }
}
