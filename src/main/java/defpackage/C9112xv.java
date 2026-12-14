package defpackage;

/* JADX INFO: renamed from: xv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9112xv {
    public final String a;
    public final String b;

    public C9112xv(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9112xv)) {
            return false;
        }
        C9112xv c9112xv = (C9112xv) obj;
        return AbstractC2894ag3.b(this.a, c9112xv.a) && AbstractC2894ag3.b(this.b, c9112xv.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Seen(state=");
        sb.append(this.a);
        sb.append(", number=");
        return NK.h(sb, this.b, ")");
    }
}
