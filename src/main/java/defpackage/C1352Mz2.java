package defpackage;

/* JADX INFO: renamed from: Mz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1352Mz2 implements InterfaceC9499zM, InterfaceC1179Li0 {
    public final /* synthetic */ InterfaceC0035Ai0 a;

    public C1352Mz2(C5737lJ0 c5737lJ0) {
        this.a = c5737lJ0;
    }

    @Override // defpackage.InterfaceC9499zM
    public final /* synthetic */ long a() {
        return ((C8427vM) this.a.a()).a;
    }

    @Override // defpackage.InterfaceC1179Li0
    public final InterfaceC0347Di0 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC9499zM) || !(obj instanceof InterfaceC1179Li0)) {
            return false;
        }
        return AbstractC2894ag3.b(this.a, ((InterfaceC1179Li0) obj).b());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
