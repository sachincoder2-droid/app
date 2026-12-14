package defpackage;

/* JADX INFO: renamed from: gj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4513gj1 {
    public final String a;
    public final String b;

    public C4513gj1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4513gj1)) {
            return false;
        }
        C4513gj1 c4513gj1 = (C4513gj1) obj;
        return AbstractC2894ag3.b(this.a, c4513gj1.a) && AbstractC2894ag3.b(this.b, c4513gj1.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveEnd(winner=");
        sb.append(this.a);
        sb.append(", reason=");
        return NK.h(sb, this.b, ")");
    }
}
