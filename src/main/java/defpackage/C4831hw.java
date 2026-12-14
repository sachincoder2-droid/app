package defpackage;

/* JADX INFO: renamed from: hw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4831hw extends Hf3 {
    public final Object d;
    public final String e;

    public C4831hw(Object obj, String str) {
        this.d = obj;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4831hw)) {
            return false;
        }
        C4831hw c4831hw = (C4831hw) obj;
        return AbstractC2894ag3.b(this.d, c4831hw.d) && AbstractC2894ag3.b(this.e, c4831hw.e);
    }

    public final int hashCode() {
        Object obj = this.d;
        return this.e.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "PeerAlive(from=" + this.d + ", callId=" + this.e + ")";
    }
}
