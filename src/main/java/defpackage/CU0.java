package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CU0 implements InterfaceC0752Hf1 {
    public InterfaceC0752Hf1[] a;

    @Override // defpackage.InterfaceC0752Hf1
    public final boolean isSupported(Class cls) {
        for (InterfaceC0752Hf1 interfaceC0752Hf1 : this.a) {
            if (interfaceC0752Hf1.isSupported(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC0752Hf1
    public final TN1 messageInfoFor(Class cls) {
        for (InterfaceC0752Hf1 interfaceC0752Hf1 : this.a) {
            if (interfaceC0752Hf1.isSupported(cls)) {
                return interfaceC0752Hf1.messageInfoFor(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
