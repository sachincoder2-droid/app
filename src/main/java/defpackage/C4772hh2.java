package defpackage;

/* JADX INFO: renamed from: hh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4772hh2 extends V03 {
    public final String d;
    public final String e;

    public C4772hh2(String str, String str2) {
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4772hh2)) {
            return false;
        }
        C4772hh2 c4772hh2 = (C4772hh2) obj;
        return AbstractC2894ag3.b(this.d, c4772hh2.d) && AbstractC2894ag3.b(this.e, c4772hh2.e);
    }

    public final int hashCode() {
        int iHashCode = this.d.hashCode() * 31;
        String str = this.e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Reels(action=");
        sb.append(this.d);
        sb.append(", inferred=");
        return NK.h(sb, this.e, ")");
    }
}
