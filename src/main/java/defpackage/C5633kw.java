package defpackage;

/* JADX INFO: renamed from: kw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5633kw extends Hf3 {
    public final String d;
    public final String e;

    public C5633kw(String str, String str2) {
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5633kw)) {
            return false;
        }
        C5633kw c5633kw = (C5633kw) obj;
        return AbstractC2894ag3.b(this.d, c5633kw.d) && AbstractC2894ag3.b(this.e, c5633kw.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + (this.d.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Start(mode=");
        sb.append(this.d);
        sb.append(", platform=");
        return NK.h(sb, this.e, ")");
    }
}
