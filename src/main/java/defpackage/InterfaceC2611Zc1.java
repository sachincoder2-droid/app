package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Zc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2611Zc1 {
    default int a(JC0 jc0, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = 2;
            arrayList.add(new C7935tX((InterfaceC2299Wc1) list.get(i2), i3, i3, 0));
        }
        return f(new RC0(jc0, jc0.getLayoutDirection()), arrayList, AbstractC5848li3.b(i, 0, 13)).a();
    }

    default int b(JC0 jc0, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new C7935tX((InterfaceC2299Wc1) list.get(i2), 2, 1, 0));
        }
        return f(new RC0(jc0, jc0.getLayoutDirection()), arrayList, AbstractC5848li3.b(0, i, 7)).b();
    }

    InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j);

    default int g(JC0 jc0, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new C7935tX((InterfaceC2299Wc1) list.get(i2), 1, 2, 0));
        }
        return f(new RC0(jc0, jc0.getLayoutDirection()), arrayList, AbstractC5848li3.b(i, 0, 13)).a();
    }

    default int i(JC0 jc0, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = 1;
            arrayList.add(new C7935tX((InterfaceC2299Wc1) list.get(i2), i3, i3, 0));
        }
        return f(new RC0(jc0, jc0.getLayoutDirection()), arrayList, AbstractC5848li3.b(0, i, 7)).b();
    }
}
