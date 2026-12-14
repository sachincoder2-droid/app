package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ON0 {
    public final String a;
    public final int b;

    public ON0(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ON0)) {
            return false;
        }
        ON0 on0 = (ON0) obj;
        return AbstractC2894ag3.b(this.a, on0.a) && this.b == on0.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LinkCheck(url=");
        sb.append(this.a);
        sb.append(", status=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
