package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XL extends YL {
    public final C3064bK a;
    public final boolean b;

    public XL(C3064bK c3064bK, boolean z) {
        this.a = c3064bK;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XL)) {
            return false;
        }
        XL xl = (XL) obj;
        return AbstractC2894ag3.b(this.a, xl.a) && this.b == xl.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("One(project=");
        sb.append(this.a);
        sb.append(", exact=");
        return PU1.e(sb, this.b, ")");
    }
}
