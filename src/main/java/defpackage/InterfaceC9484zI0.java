package defpackage;

/* JADX INFO: renamed from: zI0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9484zI0 extends InterfaceC2631Zh1 {
    default int b(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return h(new RC0(jc0, jc0.getLayoutDirection()), new C7935tX(interfaceC2299Wc1, 2, 1, 1), AbstractC5848li3.b(0, i, 7)).b();
    }

    default int c(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return h(new RC0(jc0, jc0.getLayoutDirection()), new C7935tX(interfaceC2299Wc1, 1, 1, 1), AbstractC5848li3.b(0, i, 7)).b();
    }

    default int g(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return h(new RC0(jc0, jc0.getLayoutDirection()), new C7935tX(interfaceC2299Wc1, 1, 2, 1), AbstractC5848li3.b(i, 0, 13)).a();
    }

    InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j);

    default int i(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return h(new RC0(jc0, jc0.getLayoutDirection()), new C7935tX(interfaceC2299Wc1, 2, 2, 1), AbstractC5848li3.b(i, 0, 13)).a();
    }
}
