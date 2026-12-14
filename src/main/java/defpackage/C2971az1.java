package defpackage;

/* JADX INFO: renamed from: az1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2971az1 extends AbstractC3506cz1 {
    public final float c;

    public C2971az1(float f) {
        super(3, false, false);
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2971az1) && Float.compare(this.c, ((C2971az1) obj).c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c);
    }

    public final String toString() {
        return AbstractC6494o8.m(new StringBuilder("RelativeVerticalTo(dy="), this.c, ')');
    }
}
