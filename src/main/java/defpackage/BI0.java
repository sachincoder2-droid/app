package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface BI0 extends InterfaceC4458gY {
    default int b(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return h(new RC0(jc0, jc0.getLayoutDirection()), new C7935tX(interfaceC2299Wc1, 2, 1, 2), AbstractC5848li3.b(0, i, 7)).b();
    }

    default int c(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        int i2 = 1;
        return h(new RC0(jc0, jc0.getLayoutDirection()), new C7935tX(interfaceC2299Wc1, i2, i2, 2), AbstractC5848li3.b(0, i, 7)).b();
    }

    default int g(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return h(new RC0(jc0, jc0.getLayoutDirection()), new C7935tX(interfaceC2299Wc1, 1, 2, 2), AbstractC5848li3.b(i, 0, 13)).a();
    }

    InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j);

    default int i(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        int i2 = 2;
        return h(new RC0(jc0, jc0.getLayoutDirection()), new C7935tX(interfaceC2299Wc1, i2, i2, 2), AbstractC5848li3.b(i, 0, 13)).a();
    }
}
