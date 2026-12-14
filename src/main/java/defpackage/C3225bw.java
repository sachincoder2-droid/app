package defpackage;

/* JADX INFO: renamed from: bw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3225bw extends Hf3 {
    public final Object d;
    public final String e;
    public final String f;
    public final C6437nw g;

    public C3225bw(Object obj, String str, String str2, C6437nw c6437nw) {
        this.d = obj;
        this.e = str;
        this.f = str2;
        this.g = c6437nw;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3225bw)) {
            return false;
        }
        C3225bw c3225bw = (C3225bw) obj;
        return AbstractC2894ag3.b(this.d, c3225bw.d) && AbstractC2894ag3.b(this.e, c3225bw.e) && AbstractC2894ag3.b(this.f, c3225bw.f) && AbstractC2894ag3.b(this.g, c3225bw.g);
    }

    public final int hashCode() {
        Object obj = this.d;
        return this.g.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d((obj == null ? 0 : obj.hashCode()) * 31, this.e, 31), this.f, 31);
    }

    public final String toString() {
        return "AcceptIn(from=" + this.d + ", callId=" + this.e + ", mode=" + this.f + ", peer=" + this.g + ")";
    }
}
