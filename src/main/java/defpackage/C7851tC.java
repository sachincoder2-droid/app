package defpackage;

import java.util.List;

/* JADX INFO: renamed from: tC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7851tC extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7851tC(List list, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(1);
        this.P = i;
        this.Q = list;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.R.setValue((EnumC4366gB) ((C5911ly1) this.Q.get(((Number) obj).intValue())).O);
                return UG2.a;
            case 1:
                List list = this.Q;
                ((C6009mK0) obj).j(list.size(), new C2393Xa(10, list), new C2393Xa(11, list), new JN(new C1666Qa0(list, this.R, 0), true, -632812321));
                return UG2.a;
            case 2:
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                List list2 = this.Q;
                int size = list2.size();
                for (int i = 0; i < size; i++) {
                    C7612sJ0 c7612sJ0 = (C7612sJ0) list2.get(i);
                    if (c7612sJ0.o == Integer.MIN_VALUE) {
                        throw new IllegalArgumentException("position() should be called first".toString());
                    }
                    List list3 = c7612sJ0.g;
                    int size2 = list3.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) list3.get(i2);
                        boolean z = c7612sJ0.c;
                        if (z) {
                            int i3 = abstractC4380gE1.P;
                        } else {
                            int i4 = abstractC4380gE1.O;
                        }
                        long jA = c7612sJ0.q;
                        c7612sJ0.j.a(i2, c7612sJ0.b);
                        if (c7612sJ0.e) {
                            jA = Kf3.a(z ? (int) (jA >> 32) : (c7612sJ0.o - ((int) (jA >> 32))) - (z ? abstractC4380gE1.P : abstractC4380gE1.O), z ? (c7612sJ0.o - ((int) (jA & 4294967295L))) - (z ? abstractC4380gE1.P : abstractC4380gE1.O) : (int) (jA & 4294967295L));
                        }
                        long jC = WB0.c(jA, c7612sJ0.h);
                        if (z) {
                            AbstractC4112fE1.j(abstractC4112fE1, abstractC4380gE1, jC);
                        } else {
                            AbstractC4112fE1.h(abstractC4112fE1, abstractC4380gE1, jC);
                        }
                    }
                }
                this.R.getValue();
                return UG2.a;
            default:
                this.R.setValue(((ZR0) this.Q.get(((Number) obj).intValue())).P);
                return UG2.a;
        }
    }
}
