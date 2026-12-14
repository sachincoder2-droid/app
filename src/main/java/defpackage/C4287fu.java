package defpackage;

/* JADX INFO: renamed from: fu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4287fu extends AbstractC6101mf3 {
    public final EnumC3751du a;

    public C4287fu(EnumC3751du enumC3751du) {
        this.a = enumC3751du;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4287fu) && this.a == ((C4287fu) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "EmptyValue(field=" + this.a + ")";
    }
}
