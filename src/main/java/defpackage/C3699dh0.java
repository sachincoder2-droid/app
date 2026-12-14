package defpackage;

/* JADX INFO: renamed from: dh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3699dh0 {
    public final String a;
    public final String b;

    public C3699dh0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3699dh0)) {
            return false;
        }
        C3699dh0 c3699dh0 = (C3699dh0) obj;
        return AbstractC2894ag3.b(this.a, c3699dh0.a) && AbstractC2894ag3.b(this.b, c3699dh0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ask(label=");
        sb.append(this.a);
        sb.append(", value=");
        return NK.h(sb, this.b, ")");
    }
}
