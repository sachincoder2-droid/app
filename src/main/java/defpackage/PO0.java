package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PO0 {
    public final String a;
    public final String b;

    public PO0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PO0)) {
            return false;
        }
        PO0 po0 = (PO0) obj;
        return AbstractC2894ag3.b(this.a, po0.a) && AbstractC2894ag3.b(this.b, po0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileShown(path=");
        sb.append(this.a);
        sb.append(", content=");
        return NK.h(sb, this.b, ")");
    }
}
