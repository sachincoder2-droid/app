package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LE2 implements KE2 {
    public final Object a;
    public final Object b;

    public LE2(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // defpackage.KE2
    public final Object a() {
        return this.a;
    }

    @Override // defpackage.KE2
    public final Object c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof KE2) {
            KE2 ke2 = (KE2) obj;
            if (AbstractC2894ag3.b(this.a, ke2.a())) {
                if (AbstractC2894ag3.b(this.b, ke2.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
