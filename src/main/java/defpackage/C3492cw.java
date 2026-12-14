package defpackage;

/* JADX INFO: renamed from: cw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3492cw extends Hf3 {
    public final Object d;
    public final String e;
    public final String f;

    public C3492cw(Object obj, String str, String str2) {
        this.d = obj;
        this.e = str;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3492cw)) {
            return false;
        }
        C3492cw c3492cw = (C3492cw) obj;
        return AbstractC2894ag3.b(this.d, c3492cw.d) && AbstractC2894ag3.b(this.e, c3492cw.e) && AbstractC2894ag3.b(this.f, c3492cw.f);
    }

    public final int hashCode() {
        Object obj = this.d;
        return this.f.hashCode() + AbstractC9355yo2.d((obj == null ? 0 : obj.hashCode()) * 31, this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EndIn(from=");
        sb.append(this.d);
        sb.append(", callId=");
        sb.append(this.e);
        sb.append(", reason=");
        return NK.h(sb, this.f, ")");
    }
}
