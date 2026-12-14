package defpackage;

/* JADX INFO: renamed from: vS2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8454vS2 extends AbstractC9258yS2 {
    public final String a;
    public final C8226uc0 b;

    public C8454vS2(String str, C8226uc0 c8226uc0) {
        this.a = str;
        this.b = c8226uc0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8454vS2)) {
            return false;
        }
        C8454vS2 c8454vS2 = (C8454vS2) obj;
        return AbstractC2894ag3.b(this.a, c8454vS2.a) && AbstractC2894ag3.b(this.b, c8454vS2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ok(html=" + this.a + ", fetch=" + this.b + ")";
    }
}
