package defpackage;

/* JADX INFO: renamed from: Uy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2179Uy1 extends AbstractC3506cz1 {
    public final float c;

    public C2179Uy1(float f) {
        super(3, false, false);
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2179Uy1) && Float.compare(this.c, ((C2179Uy1) obj).c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c);
    }

    public final String toString() {
        return AbstractC6494o8.m(new StringBuilder("RelativeHorizontalTo(dx="), this.c, ')');
    }
}
