package defpackage;

/* JADX INFO: renamed from: Dl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0358Dl {
    public final String a;
    public final Class b;
    public final Object c;

    public C0358Dl(Object obj, String str, Class cls) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.a = str;
        if (cls == null) {
            throw new NullPointerException("Null valueClass");
        }
        this.b = cls;
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0358Dl)) {
            return false;
        }
        C0358Dl c0358Dl = (C0358Dl) obj;
        if (this.a.equals(c0358Dl.a) && this.b.equals(c0358Dl.b)) {
            Object obj2 = c0358Dl.c;
            Object obj3 = this.c;
            if (obj3 == null) {
                if (obj2 == null) {
                    return true;
                }
            } else if (obj3.equals(obj2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        Object obj = this.c;
        return iHashCode ^ (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "Option{id=" + this.a + ", valueClass=" + this.b + ", token=" + this.c + "}";
    }
}
