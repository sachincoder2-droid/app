package defpackage;

/* JADX INFO: renamed from: qs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7225qs {
    public final String a;
    public final String b;

    public C7225qs(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7225qs)) {
            return false;
        }
        C7225qs c7225qs = (C7225qs) obj;
        return AbstractC2894ag3.b(this.a, c7225qs.a) && AbstractC2894ag3.b(this.b, c7225qs.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Stored(blob=");
        sb.append(this.a);
        sb.append(", hint=");
        return NK.h(sb, this.b, ")");
    }
}
