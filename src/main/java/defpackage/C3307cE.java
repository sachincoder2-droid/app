package defpackage;

/* JADX INFO: renamed from: cE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3307cE {
    public final boolean a;
    public final String b;
    public final boolean c;

    public C3307cE(String str, boolean z, boolean z2) {
        this.a = z;
        this.b = str;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3307cE)) {
            return false;
        }
        C3307cE c3307cE = (C3307cE) obj;
        return this.a == c3307cE.a && AbstractC2894ag3.b(this.b, c3307cE.b) && this.c == c3307cE.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatMessage(fromMaya=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", partial=");
        return PU1.e(sb, this.c, ")");
    }

    public /* synthetic */ C3307cE(boolean z, String str) {
        this(str, z, false);
    }
}
