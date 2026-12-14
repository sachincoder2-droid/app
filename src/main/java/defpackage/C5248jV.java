package defpackage;

/* JADX INFO: renamed from: jV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5248jV {
    public final String a;
    public final String b;

    public C5248jV(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.b + " of " + this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5248jV)) {
            return false;
        }
        C5248jV c5248jV = (C5248jV) obj;
        return AbstractC2894ag3.b(this.a, c5248jV.a) && AbstractC2894ag3.b(this.b, c5248jV.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(reference=");
        sb.append(this.a);
        sb.append(", online=");
        return NK.h(sb, this.b, ")");
    }
}
