package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZX2 {
    public final String a;
    public final String b;

    public ZX2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZX2)) {
            return false;
        }
        ZX2 zx2 = (ZX2) obj;
        return AbstractC2894ag3.b(this.a, zx2.a) && AbstractC2894ag3.b(this.b, zx2.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Video(id=");
        sb.append(this.a);
        sb.append(", title=");
        return NK.h(sb, this.b, ")");
    }
}
