package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class MN0 extends NN0 {
    public final String a;
    public final MA2 b;

    public MN0(String str, MA2 ma2) {
        this.a = str;
        this.b = ma2;
    }

    @Override // defpackage.NN0
    public final MA2 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MN0)) {
            return false;
        }
        MN0 mn0 = (MN0) obj;
        if (!AbstractC2894ag3.b(this.a, mn0.a)) {
            return false;
        }
        if (!AbstractC2894ag3.b(this.b, mn0.b)) {
            return false;
        }
        mn0.getClass();
        return AbstractC2894ag3.b(null, null);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        MA2 ma2 = this.b;
        return (iHashCode + (ma2 != null ? ma2.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return AbstractC6079mb1.g(new StringBuilder("LinkAnnotation.Url(url="), this.a, ')');
    }
}
