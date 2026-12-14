package defpackage;

/* JADX INFO: renamed from: xt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9104xt {
    public final int a;
    public final String b;

    public C9104xt(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9104xt)) {
            return false;
        }
        C9104xt c9104xt = (C9104xt) obj;
        return this.a == c9104xt.a && AbstractC2894ag3.b(this.b, c9104xt.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Device(type=");
        sb.append(this.a);
        sb.append(", key=");
        return NK.h(sb, this.b, ")");
    }
}
