package defpackage;

/* JADX INFO: renamed from: gH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4391gH0 extends AbstractC4927iH0 {
    public final EnumC8408vH0 a;

    public C4391gH0(EnumC8408vH0 enumC8408vH0) {
        this.a = enumC8408vH0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4391gH0) && this.a == ((C4391gH0) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Metric(metric=" + this.a + ")";
    }
}
