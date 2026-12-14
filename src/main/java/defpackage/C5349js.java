package defpackage;

/* JADX INFO: renamed from: js, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5349js extends AbstractC5617ks {
    public final AH2 a;

    public C5349js(AH2 ah2) {
        this.a = ah2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5349js) && AbstractC2894ag3.b(this.a, ((C5349js) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NotUnlocked(state=" + this.a + ")";
    }
}
