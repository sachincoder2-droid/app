package defpackage;

/* JADX INFO: renamed from: Ew, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0506Ew {
    public final boolean a;
    public final String b;

    public C0506Ew(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0506Ew)) {
            return false;
        }
        C0506Ew c0506Ew = (C0506Ew) obj;
        return this.a == c0506Ew.a && AbstractC2894ag3.b(this.b, c0506Ew.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Plan(speaker=");
        sb.append(this.a);
        sb.append(", why=");
        return NK.h(sb, this.b, ")");
    }
}
