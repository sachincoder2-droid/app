package defpackage;

/* JADX INFO: renamed from: jA0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5165jA0 extends AbstractC6905pf3 {
    public final String a;
    public final String b;

    public C5165jA0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5165jA0)) {
            return false;
        }
        C5165jA0 c5165jA0 = (C5165jA0) obj;
        return AbstractC2894ag3.b(this.a, c5165jA0.a) && AbstractC2894ag3.b(this.b, c5165jA0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(error=");
        sb.append(this.a);
        sb.append(", reason=");
        return NK.h(sb, this.b, ")");
    }
}
