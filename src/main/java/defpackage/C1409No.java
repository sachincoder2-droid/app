package defpackage;

/* JADX INFO: renamed from: No, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1409No extends V53 {
    public InterfaceC4240fi1 b;

    @Override // defpackage.V53
    public final boolean a(HM1 hm1) {
        return hm1 == this.b.getKey();
    }

    @Override // defpackage.V53
    public final Object b(HM1 hm1) {
        if (hm1 == this.b.getKey()) {
            return this.b.getValue();
        }
        Cf3.d("Check failed.");
        throw null;
    }
}
