package defpackage;

/* JADX INFO: renamed from: fw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4295fw extends Hf3 {
    public final Object d;
    public final String e;
    public final boolean f;
    public final boolean g;

    public C4295fw(Object obj, String str, boolean z, boolean z2) {
        this.d = obj;
        this.e = str;
        this.f = z;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4295fw)) {
            return false;
        }
        C4295fw c4295fw = (C4295fw) obj;
        return AbstractC2894ag3.b(this.d, c4295fw.d) && AbstractC2894ag3.b(this.e, c4295fw.e) && this.f == c4295fw.f && this.g == c4295fw.g;
    }

    public final int hashCode() {
        Object obj = this.d;
        return Boolean.hashCode(this.g) + AbstractC7055qD2.i(AbstractC9355yo2.d((obj == null ? 0 : obj.hashCode()) * 31, this.e, 31), 31, this.f);
    }

    public final String toString() {
        return "HeartbeatIn(from=" + this.d + ", callId=" + this.e + ", muted=" + this.f + ", sameRoom=" + this.g + ")";
    }
}
