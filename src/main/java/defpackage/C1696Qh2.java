package defpackage;

/* JADX INFO: renamed from: Qh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1696Qh2 {
    public final String a;
    public final String b;

    public C1696Qh2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1696Qh2)) {
            return false;
        }
        C1696Qh2 c1696Qh2 = (C1696Qh2) obj;
        return AbstractC2894ag3.b(this.a, c1696Qh2.a) && AbstractC2894ag3.b(this.b, c1696Qh2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Theme(key=");
        sb.append(this.a);
        sb.append(", angle=");
        return NK.h(sb, this.b, ")");
    }
}
