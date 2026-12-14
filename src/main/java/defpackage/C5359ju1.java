package defpackage;

/* JADX INFO: renamed from: ju1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5359ju1 {
    public final String a;
    public final String b;

    public C5359ju1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5359ju1)) {
            return false;
        }
        C5359ju1 c5359ju1 = (C5359ju1) obj;
        return AbstractC2894ag3.b(this.a, c5359ju1.a) && AbstractC2894ag3.b(this.b, c5359ju1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FullText(label=");
        sb.append(this.a);
        sb.append(", asset=");
        return NK.h(sb, this.b, ")");
    }
}
