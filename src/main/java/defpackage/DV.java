package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DV {
    public final long a;
    public final EnumC8377v92 b;
    public final float c;

    public /* synthetic */ DV(long j, EnumC8377v92 enumC8377v92) {
        this(j, enumC8377v92, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DV)) {
            return false;
        }
        DV dv = (DV) obj;
        return this.a == dv.a && this.b == dv.b && Float.compare(this.c, dv.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "Cue(atMs=" + this.a + ", sfx=" + this.b + ", volume=" + this.c + ")";
    }

    public DV(long j, EnumC8377v92 enumC8377v92, float f) {
        this.a = j;
        this.b = enumC8377v92;
        this.c = f;
    }
}
