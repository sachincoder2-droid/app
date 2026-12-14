package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class UE1 extends Qb3 {
    public final Bb3 d;
    public final long e;

    public UE1(Bb3 bb3, long j) {
        this.d = bb3;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UE1)) {
            return false;
        }
        UE1 ue1 = (UE1) obj;
        return AbstractC2894ag3.b(this.d, ue1.d) && this.e == ue1.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + (this.d.hashCode() * 31);
    }

    public final String toString() {
        return "Refused(outcome=" + this.d + ", serverTimeMs=" + this.e + ")";
    }

    public /* synthetic */ UE1(Bb3 bb3) {
        this(bb3, 0L);
    }
}
