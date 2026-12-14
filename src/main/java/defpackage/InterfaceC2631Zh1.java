package defpackage;

/* JADX INFO: renamed from: Zh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2631Zh1 extends InterfaceC3170bi1 {
    @Override // defpackage.InterfaceC3170bi1
    default Object a(Object obj, InterfaceC0555Fi0 interfaceC0555Fi0) {
        return interfaceC0555Fi0.j(obj, this);
    }

    @Override // defpackage.InterfaceC3170bi1
    default boolean d(InterfaceC0139Bi0 interfaceC0139Bi0) {
        return ((Boolean) interfaceC0139Bi0.k(this)).booleanValue();
    }
}
