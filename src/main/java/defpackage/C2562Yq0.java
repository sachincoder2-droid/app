package defpackage;

/* JADX INFO: renamed from: Yq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2562Yq0 {
    public final String a;
    public final String b;
    public final String c;

    public C2562Yq0(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2562Yq0)) {
            return false;
        }
        C2562Yq0 c2562Yq0 = (C2562Yq0) obj;
        return AbstractC2894ag3.b(this.a, c2562Yq0.a) && AbstractC2894ag3.b(this.b, c2562Yq0.b) && AbstractC2894ag3.b(this.c, c2562Yq0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chan(key=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", words=");
        return NK.h(sb, this.c, ")");
    }
}
