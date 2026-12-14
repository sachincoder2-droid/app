package defpackage;

/* JADX INFO: renamed from: bQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3088bQ extends IllegalStateException {
    public final String O;

    public C3088bQ(String str) {
        this.O = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.O;
    }
}
