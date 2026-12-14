package defpackage;

/* JADX INFO: renamed from: sO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7632sO0 extends AbstractC8436vO0 {
    public final C4182fW a = C4182fW.b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7632sO0.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((C7632sO0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (C7632sO0.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.a + '}';
    }
}
