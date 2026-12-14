package defpackage;

/* JADX INFO: renamed from: pK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6812pK {
    public final String a;
    public final String b;

    public C6812pK(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6812pK)) {
            return false;
        }
        C6812pK c6812pK = (C6812pK) obj;
        return AbstractC2894ag3.b(this.a, c6812pK.a) && AbstractC2894ag3.b(this.b, c6812pK.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Identity(name=");
        sb.append(this.a);
        sb.append(", email=");
        return NK.h(sb, this.b, ")");
    }
}
