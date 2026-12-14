package defpackage;

/* JADX INFO: renamed from: Zk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2641Zk {
    public final EnumC2433Xk a;
    public final String b;

    public C2641Zk(EnumC2433Xk enumC2433Xk, String str) {
        this.a = enumC2433Xk;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2641Zk)) {
            return false;
        }
        C2641Zk c2641Zk = (C2641Zk) obj;
        return this.a == c2641Zk.a && AbstractC2894ag3.b(this.b, c2641Zk.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Who(by=");
        sb.append(this.a);
        sb.append(", model=");
        return NK.h(sb, this.b, ")");
    }
}
