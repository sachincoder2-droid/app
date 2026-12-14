package defpackage;

/* JADX INFO: renamed from: Zj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2638Zj0 extends AbstractC4248fk0 {
    public final int f;
    public final String g;

    public C2638Zj0(int i, String str) {
        super(EnumC4642hD.b0);
        this.f = i;
        this.g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2638Zj0)) {
            return false;
        }
        C2638Zj0 c2638Zj0 = (C2638Zj0) obj;
        return this.f == c2638Zj0.f && AbstractC2894ag3.b(this.g, c2638Zj0.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + (Integer.hashCode(this.f) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Other(status=");
        sb.append(this.f);
        sb.append(", detail=");
        return NK.h(sb, this.g, ")");
    }
}
