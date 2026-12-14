package defpackage;

/* JADX INFO: renamed from: xv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9113xv0 {
    public final String a;
    public final String b;

    public C9113xv0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9113xv0)) {
            return false;
        }
        C9113xv0 c9113xv0 = (C9113xv0) obj;
        return AbstractC2894ag3.b(this.a, c9113xv0.a) && AbstractC2894ag3.b(this.b, c9113xv0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QueryKey(tag=");
        sb.append(this.a);
        sb.append(", text=");
        return NK.h(sb, this.b, ")");
    }
}
