package defpackage;

import java.util.List;

/* JADX INFO: renamed from: eO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3883eO0 extends AbstractC4151fO0 {
    @Override // defpackage.AbstractC4151fO0
    public final void a(Object obj, long j) {
        ((AbstractC6186n0) ((InterfaceC6781pC0) YH2.c.i(obj, j))).O = false;
    }

    @Override // defpackage.AbstractC4151fO0
    public final void b(Object obj, Object obj2, long j) {
        XH2 xh2 = YH2.c;
        InterfaceC6781pC0 interfaceC6781pC0MutableCopyWithCapacity = (InterfaceC6781pC0) xh2.i(obj, j);
        InterfaceC6781pC0 interfaceC6781pC0 = (InterfaceC6781pC0) xh2.i(obj2, j);
        int size = interfaceC6781pC0MutableCopyWithCapacity.size();
        int size2 = interfaceC6781pC0.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC6186n0) interfaceC6781pC0MutableCopyWithCapacity).O) {
                interfaceC6781pC0MutableCopyWithCapacity = interfaceC6781pC0MutableCopyWithCapacity.mutableCopyWithCapacity(size2 + size);
            }
            interfaceC6781pC0MutableCopyWithCapacity.addAll(interfaceC6781pC0);
        }
        if (size > 0) {
            interfaceC6781pC0 = interfaceC6781pC0MutableCopyWithCapacity;
        }
        YH2.s(obj, j, interfaceC6781pC0);
    }

    @Override // defpackage.AbstractC4151fO0
    public final List c(Object obj, long j) {
        InterfaceC6781pC0 interfaceC6781pC0 = (InterfaceC6781pC0) YH2.c.i(obj, j);
        if (((AbstractC6186n0) interfaceC6781pC0).O) {
            return interfaceC6781pC0;
        }
        int size = interfaceC6781pC0.size();
        InterfaceC6781pC0 interfaceC6781pC0MutableCopyWithCapacity = interfaceC6781pC0.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        YH2.s(obj, j, interfaceC6781pC0MutableCopyWithCapacity);
        return interfaceC6781pC0MutableCopyWithCapacity;
    }
}
