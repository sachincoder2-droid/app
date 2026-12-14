package defpackage;

/* JADX INFO: renamed from: Vk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2226Vk0 implements InterfaceC3455cm2 {
    public final C2272Vv2 a;

    public C2226Vk0(C2272Vv2 c2272Vv2) {
        this.a = c2272Vv2;
    }

    @Override // defpackage.InterfaceC3455cm2
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // defpackage.InterfaceC3455cm2
    public final boolean b(C4791hm c4791hm) {
        int i = c4791hm.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.d(c4791hm.a);
        return true;
    }
}
