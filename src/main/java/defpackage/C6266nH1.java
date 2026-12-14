package defpackage;

/* JADX INFO: renamed from: nH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6266nH1 extends AbstractC3944ec3 {
    public final E00 a;

    public C6266nH1(E00 e00) {
        this.a = e00;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6266nH1) && AbstractC2894ag3.b(this.a, ((C6266nH1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DmIn(dm=" + this.a + ")";
    }
}
