package defpackage;

/* JADX INFO: renamed from: bm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3185bm extends AbstractC4797hn1 {
    public final EnumC4529gn1 a;
    public final EnumC4261fn1 b;

    public C3185bm(EnumC4529gn1 enumC4529gn1, EnumC4261fn1 enumC4261fn1) {
        this.a = enumC4529gn1;
        this.b = enumC4261fn1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC4797hn1)) {
            return false;
        }
        AbstractC4797hn1 abstractC4797hn1 = (AbstractC4797hn1) obj;
        EnumC4529gn1 enumC4529gn1 = this.a;
        if (enumC4529gn1 != null ? enumC4529gn1.equals(((C3185bm) abstractC4797hn1).a) : ((C3185bm) abstractC4797hn1).a == null) {
            EnumC4261fn1 enumC4261fn1 = this.b;
            if (enumC4261fn1 == null) {
                if (((C3185bm) abstractC4797hn1).b == null) {
                    return true;
                }
            } else if (enumC4261fn1.equals(((C3185bm) abstractC4797hn1).b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        EnumC4529gn1 enumC4529gn1 = this.a;
        int iHashCode = ((enumC4529gn1 == null ? 0 : enumC4529gn1.hashCode()) ^ 1000003) * 1000003;
        EnumC4261fn1 enumC4261fn1 = this.b;
        return (enumC4261fn1 != null ? enumC4261fn1.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
