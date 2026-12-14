package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GH1 extends AbstractC4480gc3 {
    public final AbstractC3944ec3 b;

    public GH1(AbstractC3944ec3 abstractC3944ec3) {
        this.b = abstractC3944ec3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GH1) && AbstractC2894ag3.b(this.b, ((GH1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Event(event=" + this.b + ")";
    }
}
