package defpackage;

/* JADX INFO: renamed from: gl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4520gl0 extends AbstractC4788hl0 {
    public final String a;
    public final String b;

    public C4520gl0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4520gl0)) {
            return false;
        }
        C4520gl0 c4520gl0 = (C4520gl0) obj;
        return AbstractC2894ag3.b(this.a, c4520gl0.a) && AbstractC2894ag3.b(this.b, c4520gl0.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(body=");
        sb.append(this.a);
        sb.append(", link=");
        return NK.h(sb, this.b, ")");
    }
}
