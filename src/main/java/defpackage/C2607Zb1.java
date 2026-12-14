package defpackage;

/* JADX INFO: renamed from: Zb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2607Zb1 implements InterfaceC6084mc1 {
    public final String a;
    public final String b;

    public C2607Zb1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2607Zb1)) {
            return false;
        }
        C2607Zb1 c2607Zb1 = (C2607Zb1) obj;
        return AbstractC2894ag3.b(this.a, c2607Zb1.a) && AbstractC2894ag3.b(this.b, c2607Zb1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BadUpload(kind=");
        sb.append(this.a);
        sb.append(", detail=");
        return NK.h(sb, this.b, ")");
    }
}
