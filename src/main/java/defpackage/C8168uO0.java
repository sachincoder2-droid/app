package defpackage;

/* JADX INFO: renamed from: uO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8168uO0 extends AbstractC8436vO0 {
    public final C4182fW a;

    public C8168uO0(C4182fW c4182fW) {
        this.a = c4182fW;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C8168uO0.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((C8168uO0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (C8168uO0.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.a + '}';
    }
}
