package defpackage;

/* JADX INFO: renamed from: Jl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0982Jl {
    public final Object a;
    public final EnumC3337cL1 b;
    public final C5593km c;

    public C0982Jl(Object obj, EnumC3337cL1 enumC3337cL1, C5593km c5593km) {
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.a = obj;
        this.b = enumC3337cL1;
        this.c = c5593km;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0982Jl)) {
            return false;
        }
        C0982Jl c0982Jl = (C0982Jl) obj;
        c0982Jl.getClass();
        if (this.a.equals(c0982Jl.a) && this.b.equals(c0982Jl.b)) {
            C5593km c5593km = c0982Jl.c;
            C5593km c5593km2 = this.c;
            if (c5593km2 == null) {
                if (c5593km == null) {
                    return true;
                }
            } else if (c5593km2.equals(c5593km)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((1000003 * 1000003) ^ this.a.hashCode()) * 1000003) ^ this.b.hashCode()) * 1000003;
        C5593km c5593km = this.c;
        return (c5593km == null ? 0 : c5593km.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.a + ", priority=" + this.b + ", productData=" + this.c + "}";
    }
}
