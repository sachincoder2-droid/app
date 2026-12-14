package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DK2 extends GK2 {
    public final String a;
    public final String b;

    public DK2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DK2)) {
            return false;
        }
        DK2 dk2 = (DK2) obj;
        return AbstractC2894ag3.b(this.a, dk2.a) && AbstractC2894ag3.b(this.b, dk2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Invalid(error=");
        sb.append(this.a);
        sb.append(", message=");
        return NK.h(sb, this.b, ")");
    }
}
