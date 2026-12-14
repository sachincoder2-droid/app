package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HS extends KS {
    public final FS a;
    public final float b;

    public HS(FS fs, float f) {
        this.a = fs;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HS)) {
            return false;
        }
        HS hs = (HS) obj;
        return AbstractC2894ag3.b(this.a, hs.a) && Float.compare(this.b, hs.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Match(contact=" + this.a + ", score=" + this.b + ")";
    }
}
