package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: hY1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4728hY1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ List P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ List R;
    public final /* synthetic */ List S;
    public final /* synthetic */ C6405no T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ UU2 W;
    public final /* synthetic */ InterfaceC4802ho2 X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Integer a0;
    public final /* synthetic */ List b0;
    public final /* synthetic */ Integer c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4728hY1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, C6405no c6405no, int i, int i2, UU2 uu2, InterfaceC4802ho2 interfaceC4802ho2, int i3, int i4, Integer num, ArrayList arrayList5, Integer num2) {
        super(1);
        this.P = arrayList;
        this.Q = arrayList2;
        this.R = arrayList3;
        this.S = arrayList4;
        this.T = c6405no;
        this.U = i;
        this.V = i2;
        this.W = uu2;
        this.X = interfaceC4802ho2;
        this.Y = i3;
        this.Z = i4;
        this.a0 = num;
        this.b0 = arrayList5;
        this.c0 = num2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        int i;
        AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
        List list = this.P;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            AbstractC4112fE1.d(abstractC4112fE1, (AbstractC4380gE1) list.get(i2), 0, 0);
        }
        List list2 = this.Q;
        int size2 = list2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            AbstractC4112fE1.d(abstractC4112fE1, (AbstractC4380gE1) list2.get(i3), 0, 0);
        }
        List list3 = this.R;
        int size3 = list3.size();
        int i4 = 0;
        while (true) {
            i = this.Y;
            if (i4 >= size3) {
                break;
            }
            AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) list3.get(i4);
            int i5 = (this.U - this.V) / 2;
            InterfaceC4802ho2 interfaceC4802ho2 = this.X;
            AbstractC4112fE1.d(abstractC4112fE1, abstractC4380gE1, this.W.d(interfaceC4802ho2, interfaceC4802ho2.getLayoutDirection()) + i5, i - this.Z);
            i4++;
        }
        List list4 = this.S;
        int size4 = list4.size();
        for (int i6 = 0; i6 < size4; i6++) {
            AbstractC4380gE1 abstractC4380gE2 = (AbstractC4380gE1) list4.get(i6);
            Integer num = this.a0;
            AbstractC4112fE1.d(abstractC4112fE1, abstractC4380gE2, 0, i - (num != null ? num.intValue() : 0));
        }
        C6405no c6405no = this.T;
        if (c6405no != null) {
            List list5 = this.b0;
            int size5 = list5.size();
            for (int i7 = 0; i7 < size5; i7++) {
                AbstractC4112fE1.d(abstractC4112fE1, (AbstractC4380gE1) list5.get(i7), c6405no.a, i - this.c0.intValue());
            }
        }
        return UG2.a;
    }
}
