package defpackage;

/* JADX INFO: renamed from: ku1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5627ku1 {
    public final String a;
    public final String b;

    public C5627ku1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5627ku1)) {
            return false;
        }
        C5627ku1 c5627ku1 = (C5627ku1) obj;
        return AbstractC2894ag3.b(this.a, c5627ku1.a) && AbstractC2894ag3.b(this.b, c5627ku1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Link(label=");
        sb.append(this.a);
        sb.append(", url=");
        return NK.h(sb, this.b, ")");
    }
}
