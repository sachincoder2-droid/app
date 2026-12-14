package defpackage;

/* JADX INFO: renamed from: Qv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1749Qv extends AbstractC2957aw {
    public final String a;
    public final String b;

    public C1749Qv(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1749Qv)) {
            return false;
        }
        C1749Qv c1749Qv = (C1749Qv) obj;
        return AbstractC2894ag3.b(this.a, c1749Qv.a) && AbstractC2894ag3.b(this.b, c1749Qv.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Changed(what=");
        sb.append(this.a);
        sb.append(", reason=");
        return NK.h(sb, this.b, ")");
    }

    public /* synthetic */ C1749Qv(String str) {
        this(str, "");
    }
}
