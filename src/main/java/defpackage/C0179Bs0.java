package defpackage;

/* JADX INFO: renamed from: Bs0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0179Bs0 {
    public final String a;
    public final String b;

    public C0179Bs0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0179Bs0)) {
            return false;
        }
        C0179Bs0 c0179Bs0 = (C0179Bs0) obj;
        return AbstractC2894ag3.b(this.a, c0179Bs0.a) && AbstractC2894ag3.b(this.b, c0179Bs0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finding(code=");
        sb.append(this.a);
        sb.append(", detail=");
        return NK.h(sb, this.b, ")");
    }
}
