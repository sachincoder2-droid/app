package defpackage;

/* JADX INFO: renamed from: Ny1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1451Ny1 extends AbstractC3506cz1 {
    public final float c;
    public final float d;

    public C1451Ny1(float f, float f2) {
        super(3, false, false);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1451Ny1)) {
            return false;
        }
        C1451Ny1 c1451Ny1 = (C1451Ny1) obj;
        return Float.compare(this.c, c1451Ny1.c) == 0 && Float.compare(this.d, c1451Ny1.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineTo(x=");
        sb.append(this.c);
        sb.append(", y=");
        return AbstractC6494o8.m(sb, this.d, ')');
    }
}
