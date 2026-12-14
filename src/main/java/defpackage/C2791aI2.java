package defpackage;

/* JADX INFO: renamed from: aI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2791aI2 extends UnsupportedOperationException {
    public final C7958tc0 O;

    public C2791aI2(C7958tc0 c7958tc0) {
        this.O = c7958tc0;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.O));
    }
}
