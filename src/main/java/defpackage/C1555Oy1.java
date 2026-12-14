package defpackage;

/* JADX INFO: renamed from: Oy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1555Oy1 extends AbstractC3506cz1 {
    public final float c;
    public final float d;

    public C1555Oy1(float f, float f2) {
        super(3, false, false);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1555Oy1)) {
            return false;
        }
        C1555Oy1 c1555Oy1 = (C1555Oy1) obj;
        return Float.compare(this.c, c1555Oy1.c) == 0 && Float.compare(this.d, c1555Oy1.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveTo(x=");
        sb.append(this.c);
        sb.append(", y=");
        return AbstractC6494o8.m(sb, this.d, ')');
    }
}
