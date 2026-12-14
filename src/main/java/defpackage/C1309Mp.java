package defpackage;

/* JADX INFO: renamed from: Mp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1309Mp {
    public final float a;

    public C1309Mp(float f) {
        this.a = f;
    }

    public final int a(int i, int i2) {
        return Math.round((1 + this.a) * ((i2 - i) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1309Mp) && Float.compare(this.a, ((C1309Mp) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC6494o8.m(new StringBuilder("Vertical(bias="), this.a, ')');
    }
}
